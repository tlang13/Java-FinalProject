package com.tyler.finalproject.workshops;

import com.tyler.finalproject.error.WorkshopNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

@Controller
public class WorkshopPageController {
	private final StudentWorkshopService studentWorkshopService;

	public WorkshopPageController(StudentWorkshopService studentWorkshopService) {
		this.studentWorkshopService = studentWorkshopService;
	}

	@GetMapping("/workshops")
	public String listWorkshops(@RequestParam(required = false) String category,
	                            @RequestParam(required = false) String title,
	                            @RequestParam(required = false) String presenter,
	                            Model model) {
		boolean hasFilters = (category != null && !category.isBlank())
				|| (title != null && !title.isBlank())
				|| (presenter != null && !presenter.isBlank());

		model.addAttribute("workshops", studentWorkshopService.findUpcomingWorkshops(category, title, presenter));
		model.addAttribute("category", category);
		model.addAttribute("title", title);
		model.addAttribute("presenter", presenter);
		model.addAttribute("hasFilters", hasFilters);
		return "workshops/list";
	}

	@GetMapping("/workshops/{id}")
	public String workshopDetail(@PathVariable Long id, Authentication authentication, Model model) {
		model.addAttribute("workshop", studentWorkshopService.findDetail(authentication.getName(), id));
		return "workshops/detail";
	}

	@ExceptionHandler(WorkshopNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String handleNotFound() {
		return "error/404";
	}
}