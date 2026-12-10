package com.tyler.finalproject.Booking;

import com.tyler.finalproject.error.WorkshopNotFoundException;
import com.tyler.finalproject.user.AppUser;
import com.tyler.finalproject.user.AppUserRepository;
import com.tyler.finalproject.workshops.Workshop;
import com.tyler.finalproject.workshops.WorkshopRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingService {
    private final BookingRepository bookingRepository;
    private final WorkshopRepository workshopRepository;
    private final AppUserRepository appUserRepository;

    public BookingService(BookingRepository bookingRepository,
                          WorkshopRepository workshopRepository,
                          AppUserRepository appUserRepository) {
        this.bookingRepository = bookingRepository;
        this.workshopRepository = workshopRepository;
        this.appUserRepository = appUserRepository;
    }

    public List<BookingListItem> findMyBookings(String email) {
        AppUser student = findStudent(email);
        LocalDateTime now = LocalDateTime.now();

        return bookingRepository.findByStudent_IdOrderByWorkshop_StartTimeAsc(student.getId())
                .stream()
                .map(booking -> new BookingListItem(
                        booking.getId(),
                        booking.getWorkshop().getTitle(),
                        booking.getWorkshop().getPresenter(),
                        booking.getWorkshop().getStartTime(),
                        booking.getBookedAt(),
                        !booking.getWorkshop().getStartTime().isAfter(now)))
                .toList();
    }

    @Transactional
    public String book(String email, Long workshopId) {
        AppUser student = findStudent(email);
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new WorkshopNotFoundException(workshopId));

        LocalDateTime now = LocalDateTime.now();

        if (!workshop.getStartTime().isAfter(now)) {
            throw new BookingRuleException("Registration is closed. This workshop has already started.");
        }
        if (bookingRepository.existsByStudent_IdAndWorkshop_Id(student.getId(), workshopId)) {
            throw new BookingRuleException("You have already booked this workshop.");
        }
        if (bookingRepository.countByWorkshop_Id(workshopId) >= workshop.getCapacity()) {
            throw new BookingRuleException("This workshop is full.");
        }

        bookingRepository.save(new Booking(student, workshop, now));
        return workshop.getTitle();
    }

    @Transactional
    public void cancel(String email, Long bookingId) {
        AppUser student = findStudent(email);

        Booking booking = bookingRepository.findByIdAndStudent_Id(bookingId, student.getId())
                .orElseThrow(() -> new BookingRuleException("Booking not found."));

        if (!booking.getWorkshop().getStartTime().isAfter(LocalDateTime.now())) {
            throw new BookingRuleException(
                    "This workshop has already started, so the booking cannot be cancelled.");
        }

        bookingRepository.delete(booking);
    }

    private AppUser findStudent(String email) {
        return appUserRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new BookingRuleException("Student account not found."));
    }
}