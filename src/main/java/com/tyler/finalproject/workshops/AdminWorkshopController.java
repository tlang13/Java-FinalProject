package com.tyler.finalproject.workshops;

import com.tyler.finalproject.error.WorkshopNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/admin/workshops")
public class AdminWorkshopController {

	private final AdminWorkshopService adminWorkshopService;

	public AdminWorkshopController(AdminWorkshopService adminWorkshopService) {
		this.adminWorkshopService = adminWorkshopService;
	}

	@GetMapping
	public String listWorkshops(Model model) {
		model.addAttribute("workshops", adminWorkshopService.findAllForAdmin());
		return "admin/workshops/list";
	}

	@GetMapping("/new")
	public String showCreateForm(Model model) {
		model.addAttribute("workshopForm", new WorkshopForm());
		setFormMode(model, false, null);
		return "admin/workshops/form";
	}

	@PostMapping
	public String createWorkshop(
			@Valid @ModelAttribute("workshopForm") WorkshopForm form,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {

		if (form.getStartTime() != null && !form.getStartTime().isAfter(LocalDateTime.now())) {
			bindingResult.rejectValue("startTime", "future", "A new workshop must start in the future.");
		}

		if (bindingResult.hasErrors()) {
			setFormMode(model, false, null);
			return "admin/workshops/form";
		}

		adminWorkshopService.createWorkshop(form);
		redirectAttributes.addFlashAttribute("successMessage", "Workshop created.");
		return "redirect:/admin/workshops";
	}

	@GetMapping("/{id}/edit")
	public String showEditForm(@PathVariable Long id, Model model) {
		model.addAttribute("workshopForm", adminWorkshopService.getEditForm(id));
		setFormMode(model, true, id);
		return "admin/workshops/form";
	}

	@PostMapping("/{id}")
	public String updateWorkshop(
			@PathVariable Long id,
			@Valid @ModelAttribute("workshopForm") WorkshopForm form,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {

		long bookingCount = adminWorkshopService.getBookingCount(id);
		if (form.getCapacity() != null && form.getCapacity() < bookingCount) {
			bindingResult.rejectValue("capacity", "capacityTooLow",
					"Capacity cannot be lower than the " + bookingCount + " seats already booked.");
		}

		if (bindingResult.hasErrors()) {
			setFormMode(model, true, id);
			return "admin/workshops/form";
		}

		adminWorkshopService.updateWorkshop(id, form);
		redirectAttributes.addFlashAttribute("successMessage", "Workshop updated.");
		return "redirect:/admin/workshops";
	}

	@PostMapping("/{id}/delete")
	public String deleteWorkshop(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		Workshop workshop = adminWorkshopService.findWorkshopOrThrow(id);
		boolean deleted = adminWorkshopService.deleteIfNoBookings(id);
		if (!deleted) {
			redirectAttributes.addFlashAttribute("errorMessage",
					workshop.getTitle() + " has bookings and cannot be deleted.");
		} else {
			redirectAttributes.addFlashAttribute("successMessage",
					workshop.getTitle() + " was deleted.");
		}
		return "redirect:/admin/workshops";
	}

	@GetMapping("/{id}/registrations")
	public String viewRegistrations(@PathVariable Long id, Model model) {
		Workshop workshop = adminWorkshopService.findWorkshopOrThrow(id);
		List<RegistrationRow> registrations = adminWorkshopService.getRegistrations(id);
		long totalBooked = registrations.size();
		long seatsLeft = workshop.getCapacity() - totalBooked;

		model.addAttribute("workshop", workshop);
		model.addAttribute("registrations", registrations);
		model.addAttribute("totalBooked", totalBooked);
		model.addAttribute("seatsLeft", seatsLeft);
		return "admin/workshops/registrations";
	}

	@ExceptionHandler(WorkshopNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String handleNotFound() {
		return "error/404";
	}

	private void setFormMode(Model model, boolean isEdit, Long id) {
		model.addAttribute("pageTitle", isEdit ? "Edit workshop" : "New workshop");
		model.addAttribute("submitLabel", isEdit ? "Save changes" : "Create workshop");
		model.addAttribute("formAction", isEdit ? "/admin/workshops/" + id : "/admin/workshops");
	}
}