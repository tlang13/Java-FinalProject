package com.tyler.finalproject.workshops;

import com.tyler.finalproject.booking.BookingRepository;
import com.tyler.finalproject.error.WorkshopNotFoundException;
import com.tyler.finalproject.user.AppUser;
import com.tyler.finalproject.user.AppUserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class StudentWorkshopService {
    private final WorkshopRepository workshopRepository;
    private final BookingRepository bookingRepository;
    private final AppUserRepository appUserRepository;

    public StudentWorkshopService(WorkshopRepository workshopRepository,
                                  BookingRepository bookingRepository,
                                  AppUserRepository appUserRepository) {
        this.workshopRepository = workshopRepository;
        this.bookingRepository = bookingRepository;
        this.appUserRepository = appUserRepository;
    }

    public List<WorkshopRow> findUpcomingWorkshops(String category, String title, String presenter) {
        String cat = normalize(category);
        String ttl = normalize(title);
        String pres = normalize(presenter);

        return workshopRepository.findUpcomingFiltered(LocalDateTime.now(), cat, ttl, pres)
                .stream()
                .map(this::toRow)
                .toList();
    }

    public WorkshopDetail findDetail(String email, Long workshopId) {
        AppUser student = appUserRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new WorkshopNotFoundException(workshopId));

        int seatsLeft = seatsLeft(workshop);

        String status;
        if (!workshop.getStartTime().isAfter(LocalDateTime.now())) {
            status = "STARTED";
        } else if (bookingRepository.existsByStudent_IdAndWorkshop_Id(student.getId(), workshopId)) {
            status = "BOOKED";
        } else if (seatsLeft <= 0) {
            status = "FULL";
        } else {
            status = "OPEN";
        }

        return new WorkshopDetail(workshop.getId(), workshop.getTitle(), workshop.getCategory(),
                workshop.getPresenter(), workshop.getStartTime(), workshop.getDurationMinutes(),
                workshop.getCapacity(), seatsLeft, status);
    }

    private WorkshopRow toRow(Workshop workshop) {
        int seatsLeft = seatsLeft(workshop);
        return new WorkshopRow(
                workshop.getId(),
                workshop.getTitle(),
                workshop.getCategory(),
                workshop.getPresenter(),
                workshop.getStartTime(),
                workshop.getDurationMinutes(),
                workshop.getCapacity(),
                seatsLeft,
                seatsLeft <= 0
        );
    }

    private int seatsLeft(Workshop workshop) {
        return workshop.getCapacity() - (int) bookingRepository.countByWorkshop_Id(workshop.getId());
    }

    private String normalize(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }
}