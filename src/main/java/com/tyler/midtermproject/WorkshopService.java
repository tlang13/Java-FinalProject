package com.tyler.midtermproject;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class WorkshopService {
	private final WorkshopRepository workshopRepository;

	public WorkshopService(WorkshopRepository workshopRepository) {
		this.workshopRepository = workshopRepository;
	}


}
