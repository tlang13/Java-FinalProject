package com.tyler.finalproject.workshops;

import com.tyler.finalproject.error.WorkshopNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/bookings")
public class AdminBookingController {

	private final AdminWorkshopService adminWorkshopService;

	public AdminBookingController(AdminWorkshopService adminWorkshopService) {
		this.adminWorkshopService = adminWorkshopService;
	}

	@PostMapping("/{id}/remove")
	public String removeRegistration(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		Long workshopId = adminWorkshopService.removeBooking(id);
		redirectAttributes.addFlashAttribute("successMessage", "Registration removed.");
		return "redirect:/admin/workshops/" + workshopId + "/registrations";
	}

	@ExceptionHandler(WorkshopNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String handleNotFound() {
		return "error/404";
	}
}