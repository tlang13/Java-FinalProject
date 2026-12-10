package com.tyler.finalproject.workshops;

import com.tyler.finalproject.booking.BookingRepository;
import com.tyler.finalproject.error.WorkshopNotFoundException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AdminWorkshopService {

	private final WorkshopRepository workshopRepository;
	private final BookingRepository bookingRepository;

	public AdminWorkshopService(WorkshopRepository workshopRepository, BookingRepository bookingRepository) {
		this.workshopRepository = workshopRepository;
		this.bookingRepository = bookingRepository;
	}

	public List<AdminWorkshopRow> findAllForAdmin() {
		return workshopRepository.findAll(Sort.by("startTime")).stream()
				.map(w -> {
					long booked = bookingRepository.countByWorkshopId(w.getId());
					return new AdminWorkshopRow(
							w.getId(),
							w.getTitle(),
							w.getStartTime(),
							w.getCapacity(),
							booked,
							w.getCapacity() - booked
					);
				})
				.toList();
	}

	public Workshop findWorkshopOrThrow(Long id) {
		return workshopRepository.findById(id)
				.orElseThrow(() -> new WorkshopNotFoundException(id));
	}

	public long getBookingCount(Long workshopId) {
		return bookingRepository.countByWorkshopId(workshopId);
	}

	public WorkshopForm getEditForm(Long id) {
		Workshop w = findWorkshopOrThrow(id);
		WorkshopForm form = new WorkshopForm();
		form.setTitle(w.getTitle());
		form.setCategory(w.getCategory());
		form.setPresenter(w.getPresenter());
		form.setDurationMinutes(w.getDurationMinutes());
		form.setCapacity(w.getCapacity());
		form.setStartTime(w.getStartTime());
		return form;
	}

	@Transactional
	public void createWorkshop(WorkshopForm form) {
		Workshop workshop = new Workshop(
				form.getTitle().trim(),
				form.getCategory().trim(),
				form.getPresenter().trim(),
				form.getDurationMinutes(),
				form.getCapacity(),
				form.getStartTime()
		);
		workshopRepository.save(workshop);
	}

	@Transactional
	public void updateWorkshop(Long id, WorkshopForm form) {
		Workshop workshop = findWorkshopOrThrow(id);
		workshop.updateWorkshop(
				form.getTitle().trim(),
				form.getCategory().trim(),
				form.getPresenter().trim(),
				form.getDurationMinutes(),
				form.getCapacity(),
				form.getStartTime()
		);
	}

	@Transactional
	public boolean deleteIfNoBookings(Long id) {
		findWorkshopOrThrow(id);
		if (bookingRepository.countByWorkshopId(id) > 0) {
			return false;
		}
		workshopRepository.deleteById(id);
		return true;
	}

	public List<RegistrationRow> getRegistrations(Long workshopId) {
		findWorkshopOrThrow(workshopId);
		return bookingRepository.findByWorkshopIdOrderByBookedAtAsc(workshopId).stream()
				.map(b -> new RegistrationRow(
						b.getId(),
						b.getStudent().getFullName(),
						b.getStudent().getEmail(),
						b.getBookedAt()
				))
				.toList();
	}

	@Transactional
	public Long removeBooking(Long bookingId) {
		var booking = bookingRepository.findById(bookingId)
				.orElseThrow(() -> new WorkshopNotFoundException(bookingId));
		Long workshopId = booking.getWorkshop().getId();
		bookingRepository.delete(booking);
		return workshopId;
	}
}