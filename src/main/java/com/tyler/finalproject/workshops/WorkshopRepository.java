package com.tyler.finalproject.workshops;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {
	List<Workshop> findAllByOrderByIdAsc();
	List<Workshop> findByCategoryIgnoreCaseOrderByIdAsc(String category);
	List<Workshop> findByTitleContainingIgnoreCaseOrderByIdAsc(String title);
	List<Workshop> findByPresenterIgnoreCaseOrderByIdAsc(String presenter);

	boolean existsByTitleIgnoreCaseAndPresenterIgnoreCase(String title, String presenter);
	boolean existsByTitleIgnoreCaseAndPresenterIgnoreCaseAndIdNot(String title, String presenter, Long id);

	@Query("""
	    SELECT w FROM Workshop w
	    WHERE w.startTime > :now
		    AND (:category IS NULL OR LOWER(w.category) = LOWER(:category))
	      	AND (:title IS NULL OR LOWER(w.title) LIKE LOWER(CONCAT('%', :title, '%')))
	      	AND (:presenter IS NULL OR LOWER(w.presenter) = LOWER(:presenter))
	    ORDER BY w.startTime ASC
	""")
	List<Workshop> findUpcomingFiltered(
			@Param("now") LocalDateTime now,
			@Param("category") String category,
			@Param("title") String title,
			@Param("presenter") String presenter
	);
}