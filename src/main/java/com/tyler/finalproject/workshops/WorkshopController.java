package com.tyler.finalproject.workshops;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workshops")
public class WorkshopController {
	private final WorkshopService workshopService;

	public WorkshopController(WorkshopService workshopService) {
		this.workshopService = workshopService;
	}

	@GetMapping
	public List<WorkshopResponse> getWorkshops(@RequestParam(required = false) String category) {
		if (category == null) {
			return workshopService.findAll();
		}

		return workshopService.findByCategory(category);
	}

	@GetMapping("/{id}")
	public WorkshopResponse getWorkshop(@PathVariable long id) {
		return workshopService.findById(id);
	}

	@GetMapping("/search")
	public List<WorkshopResponse> searchByTitle(@RequestParam String title) {
		return workshopService.findByTitle(title);
	}

	@GetMapping("/bypresenter")
	public List<WorkshopResponse> findByPresenter(@RequestParam String presenter) {
		return workshopService.findByPresenter(presenter);
	}

	@PostMapping
	public ResponseEntity<WorkshopResponse> createWorkshop(@RequestBody WorkshopRequest request) {
		WorkshopResponse response = workshopService.add(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PutMapping("/{id}")
	public WorkshopResponse updateWorkshop(@PathVariable long id, @RequestBody WorkshopRequest request) {
		return workshopService.update(id, request);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteWorkshop(@PathVariable long id) {
		workshopService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
