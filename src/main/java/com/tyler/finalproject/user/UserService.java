package com.tyler.finalproject.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
	private final AppUserRepository appUserRepository;
	private final PasswordEncoder passwordEncoder;

	public UserService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
		this.appUserRepository = appUserRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public boolean emailExists(String email) {
		return appUserRepository.existsByEmailIgnoreCase(email.trim());
	}

	@Transactional
	public AppUser registerStudent(SignupForm form) {
		String normalizedEmail = form.getEmail().trim().toLowerCase();
		String hash = passwordEncoder.encode(form.getPassword());
		AppUser user = new AppUser(form.getFullName().trim(), normalizedEmail, hash, Role.STUDENT);
		return appUserRepository.save(user);
	}
}