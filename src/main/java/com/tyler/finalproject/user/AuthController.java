package com.tyler.finalproject.user;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {
	private final UserService userService;

	public AuthController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/")
	public String home() {
		return "index";
	}

	@GetMapping("/login")
	public String showLoginPage() {
		return "auth/login";
	}

	@GetMapping("/signup")
	public String showSignupForm(Model model) {
		model.addAttribute("signupForm", new SignupForm());
		return "auth/signup";
	}

	@PostMapping("/signup")
	public String processSignup(
			@Valid @ModelAttribute("signupForm") SignupForm form,
			BindingResult bindingResult,
			RedirectAttributes redirectAttributes) {

		if (form.getEmail() != null && !form.getEmail().isBlank() && userService.emailExists(form.getEmail())) {
			bindingResult.rejectValue("email", "duplicate", "This email is already registered.");
		}

		if (form.getPassword() != null && form.getConfirmPassword() != null
				&& !form.getPassword().equals(form.getConfirmPassword())) {
			bindingResult.rejectValue("confirmPassword", "mismatch", "Passwords do not match.");
		}

		if (bindingResult.hasErrors()) {
			form.setPassword("");
			form.setConfirmPassword("");
			return "auth/signup";
		}

		userService.registerStudent(form);
		redirectAttributes.addFlashAttribute("signupSuccess", "Account created! You can now log in.");
		return "redirect:/signup";
	}

	@GetMapping("/403")
	public String accessDenied() {
		return "error/403";
	}
}