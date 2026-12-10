package com.tyler.finalproject.workshops;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class WorkshopPageController {
	private final StudentWorkshopService studentWorkshopService;

	public WorkshopPageController(StudentWorkshopService studentworkshopService) {
		this.studentWorkshopService = studentworkshopService;
	}

	@GetMapping("/workshops")
	public String listWorkshops( Model model) {
		model.addAttribute("workshops", studentWorkshopService.findUpcoming());
		return "workshops/list";
	}

	@GetMapping("/workshops/{id}")
	public String workshopDetail(@PathVariable Long id,
								 Authentication authentication,
								 Model model) {
		model.addAttribute("workshop",
				studentWorkshopService.findDetail(authentication.getName(), id));
		return "workshops/detail";
	}
}

