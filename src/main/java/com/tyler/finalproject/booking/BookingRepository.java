package com.tyler.finalproject.booking;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {
	long countByWorkshopId(Long workshopId);
	long countByWorkshop_Id(Long workshopId);
	boolean existsByStudent_IdAndWorkshop_Id(Long studentId, Long workshopId);
	List<Booking> findByWorkshopIdOrderByBookedAtAsc(Long workshopId);
	List<Booking> findByStudent_IdOrderByWorkshop_StartTimeAsc(Long studentId);
	Optional<Booking> findByIdAndStudent_Id(Long id, Long studentId);
}