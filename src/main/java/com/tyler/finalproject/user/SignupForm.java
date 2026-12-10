package com.tyler.finalproject.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SignupForm {
	@NotBlank(message = "Full name is required.")
	@Size(max = 100, message = "Full name must be at most 100 characters.")
	private String fullName;

	@NotBlank(message = "Email is required.")
	@Email(message = "Please enter a valid email address.")
	@Size(max = 120, message = "Email must be at most 120 characters.")
	private String email;

	@NotBlank(message = "Password is required.")
	@Size(min = 8, message = "Password must be at least 8 characters.")
	private String password;

	@NotBlank(message = "Please confirm your password.")
	private String confirmPassword;

	public String getFullName() { return fullName; }
	public void setFullName(String fullName) { this.fullName = fullName; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }
	public String getConfirmPassword() { return confirmPassword; }
	public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
}