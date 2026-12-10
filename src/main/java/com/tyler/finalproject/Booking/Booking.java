package com.tyler.finalproject.Booking;

import com.tyler.finalproject.user.AppUser;
import com.tyler.finalproject.workshops.Workshop;
import jakarta.persistence.*;
import org.hibernate.annotations.Audited;

import java.time.LocalDateTime;

@Entity
@Audited.Table(name="booking")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    private AppUser student;

    @ManyToOne(optional = false)
    @JoinColumn(name="workshop_id")
    private Workshop workshop;

    @Column(name = "booked_at", nullable = false)
    private LocalDateTime bookedAt;

    protected  Booking() {
    }

    public Booking(AppUser student, Workshop workshop, LocalDateTime bookedAt) {
        this.student = student;
        this.workshop = workshop;
        this.bookedAt = bookedAt;
    }

    public Long getId() { return id; }
    public AppUser getStudent() {return student;}
    public Workshop getWorkshop() {return workshop;}
    public LocalDateTime getBookedAt() {return bookedAt;}
}
