package com.tyler.finalproject;

import com.tyler.finalproject.booking.Booking;
import com.tyler.finalproject.booking.BookingRepository;
import com.tyler.finalproject.booking.BookingRuleException;
import com.tyler.finalproject.booking.BookingService;
import com.tyler.finalproject.user.AppUser;
import com.tyler.finalproject.user.AppUserRepository;
import com.tyler.finalproject.user.Role;
import com.tyler.finalproject.workshops.WorkshopRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
    @Transactional
    class BookingServiceTest {
        private static final String EMMA = "emma.clarke@college.ca";
        private static final String LIAM = "liam.chen@college.ca";

        @Autowired
        private BookingService bookingService;
        @Autowired
        private BookingRepository bookingRepository;
        @Autowired
        private WorkshopRepository workshopRepository;
        @Autowired
        private AppUserRepository appUserRepository;

        // C7: workshop already started
        @Test
        void bookingIsRefusedWhenWorkshopHasStarted() {
            Long workshopId = workshopId("Master Java Techniques");
            long before = bookingRepository.countByWorkshop_Id(workshopId);

            BookingRuleException ex = assertThrows(BookingRuleException.class,
                    () -> bookingService.book(LIAM, workshopId));

            assertEquals("Registration is closed. This workshop has already started.", ex.getMessage());
            assertEquals(before, bookingRepository.countByWorkshop_Id(workshopId));
        }

        // C7: duplicate booking
        @Test
        void bookingIsRefusedWhenStudentAlreadyBooked() {
            Long workshopId = workshopId("Using Discord for Communication");
            long before = bookingRepository.countByWorkshop_Id(workshopId);

            BookingRuleException ex = assertThrows(BookingRuleException.class,
                    () -> bookingService.book(EMMA, workshopId));

            assertEquals("You have already booked this workshop.", ex.getMessage());
            assertEquals(before, bookingRepository.countByWorkshop_Id(workshopId));
        }

        // C7: full workshop (a new student, because both seeded students are already booked)
        @Test
        void bookingIsRefusedWhenWorkshopIsFull() {
            appUserRepository.save(new AppUser("Test Student", "test.student@college.ca", "hash", Role.STUDENT));
            Long workshopId = workshopId("Resume Writing Essentials");
            long before = bookingRepository.countByWorkshop_Id(workshopId);

            BookingRuleException ex = assertThrows(BookingRuleException.class,
                    () -> bookingService.book("test.student@college.ca", workshopId));

            assertEquals("This workshop is full.", ex.getMessage());
            assertEquals(before, bookingRepository.countByWorkshop_Id(workshopId));
        }

        // C15: one student cannot cancel another student's booking
        @Test
        void studentCannotCancelAnotherStudentsBooking() {
            Long emmaBookingId = bookingOf(EMMA, "Using Discord for Communication").getId();

            BookingRuleException ex = assertThrows(BookingRuleException.class,
                    () -> bookingService.cancel(LIAM, emmaBookingId));

            assertEquals("Booking not found.", ex.getMessage());
            assertTrue(bookingRepository.existsById(emmaBookingId));
        }

        // C16: owner cannot cancel once the workshop has started
        @Test
        void ownerCannotCancelAfterWorkshopStarted() {
            Long bookingId = bookingOf(EMMA, "Master Java Techniques").getId();

            BookingRuleException ex = assertThrows(BookingRuleException.class,
                    () -> bookingService.cancel(EMMA, bookingId));

            assertEquals("This workshop has already started, so the booking cannot be cancelled.",
                    ex.getMessage());
            assertTrue(bookingRepository.existsById(bookingId));
        }

        private Long workshopId(String title) {
            return workshopRepository.findByTitleContainingIgnoreCaseOrderByIdAsc(title).get(0).getId();
        }

        private Booking bookingOf(String email, String title) {
            Long studentId = appUserRepository.findByEmailIgnoreCase(email).orElseThrow().getId();
            return bookingRepository.findByStudent_IdOrderByWorkshop_StartTimeAsc(studentId)
                    .stream()
                    .filter(booking -> booking.getWorkshop().getTitle().equals(title))
                    .findFirst()
                    .orElseThrow();
        }
    }


