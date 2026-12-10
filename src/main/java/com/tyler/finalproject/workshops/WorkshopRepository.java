package com.tyler.finalproject.workshops;

import org.springframework.data.jpa.repository.JpaRepository;


import java.time.LocalDateTime;
import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {
	List<Workshop> findAllByOrderByIdAsc();
	List<Workshop> findByCategoryIgnoreCaseOrderByIdAsc(String category);
	List<Workshop> findByTitleContainingIgnoreCaseOrderByIdAsc(String title);
	List<Workshop> findByPresenterIgnoreCaseOrderByIdAsc(String presenter);
	List<Workshop> findByStartTimeAfterOrderByStartTimeAsc(LocalDateTime now);

	boolean existsByTitleIgnoreCaseAndPresenterIgnoreCase(String title, String presenter);
	boolean existsByTitleIgnoreCaseAndPresenterIgnoreCaseAndIdNot(String title, String presenter, Long id);
}