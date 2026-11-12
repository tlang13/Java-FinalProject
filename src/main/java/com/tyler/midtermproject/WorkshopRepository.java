package com.tyler.midtermproject;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {
	List<Workshop> filterByCategory(String category);
	List<Workshop> findByTitle(String title);
	List<Workshop> filterByPresenter(String presenter);
}
