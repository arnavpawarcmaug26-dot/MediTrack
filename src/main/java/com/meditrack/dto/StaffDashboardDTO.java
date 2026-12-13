package com.meditrack.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StaffDashboardDTO {
	private long totalMedicines;
	private long totalCategories;
	private long totalAvailableStock;
	private long lowStockMedicines;
	private long expiredMedicines;
	private long medicinesNearingExpiry;
}