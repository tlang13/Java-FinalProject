package com.tyler.finalproject.workshops;

import com.tyler.finalproject.error.DuplicateWorkshopException;
import com.tyler.finalproject.error.WorkshopNotFoundException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class WorkshopService {
	private final WorkshopRepository workshopRepository;

	public WorkshopService(WorkshopRepository workshopRepository) {
		this.workshopRepository = workshopRepository;
	}

	@Transactional
	public WorkshopResponse add(WorkshopRequest request) {
		if (workshopRepository.existsByTitleIgnoreCaseAndPresenterIgnoreCase(request.title(),  request.presenter())) {
			throw new DuplicateWorkshopException(request.title(), request.presenter());
		}

		Workshop workshop = new Workshop(request.title(), request.category(), request.presenter(), request.durationMinutes(), request.capacity());

		return WorkshopResponse.from(workshopRepository.save(workshop));
	}

	public List<WorkshopResponse> findAll() {
		return workshopRepository.findAll(Sort.by("id")).stream()
				.map(WorkshopResponse::from)
				.toList();
	}

	public WorkshopResponse findById(long id) {
		return workshopRepository.findById(id).map(WorkshopResponse::from).orElseThrow(() -> new WorkshopNotFoundException(id));
	}

	public List<WorkshopResponse> findByCategory(String category) {
		return workshopRepository.findByCategoryIgnoreCaseOrderByIdAsc(category).stream().map(WorkshopResponse::from).toList();
	}

	public List<WorkshopResponse> findByTitle(String title) {
		return workshopRepository.findByTitleContainingIgnoreCaseOrderByIdAsc(title).stream().map(WorkshopResponse::from).toList();
	}

	public List<WorkshopResponse> findByPresenter(String presenter) {
		return workshopRepository.findByPresenterIgnoreCaseOrderByIdAsc(presenter).stream().map(WorkshopResponse::from).toList();
	}

	@Transactional
	public WorkshopResponse update(long id, WorkshopRequest request) {
		Workshop workshop = workshopRepository.findById(id).orElseThrow(() -> new WorkshopNotFoundException(id));

		if (workshopRepository.existsByTitleIgnoreCaseAndPresenterIgnoreCaseAndIdNot(request.title(), request.presenter(), id)) {
			throw new DuplicateWorkshopException(request.title(), request.presenter());
		}

		workshop.updateWorkshop(request.title(), request.category(), request.presenter(), request.durationMinutes(), request.capacity());

		return WorkshopResponse.from(workshop);
	}

	@Transactional
	public boolean delete(long id) {
		if (!workshopRepository.existsById(id)) {
			throw new WorkshopNotFoundException(id);
		}

		workshopRepository.deleteById(id);

		return true;
	}
}
