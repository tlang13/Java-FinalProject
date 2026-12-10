package com.tyler.finalproject.workshops;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WorkshopPageController {
	private final WorkshopService workshopService;

	public WorkshopPageController(WorkshopService workshopService) {
		this.workshopService = workshopService;
	}

	@GetMapping("/workshops")
	public String listWorkshops(Model model) {
		model.addAttribute("workshops", workshopService.findAll());
		return "workshops/list";
	}
}