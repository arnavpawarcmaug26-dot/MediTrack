package com.meditrack.dto;
import java.util.List;

import com.meditrack.dto.StaffDetailsDTO;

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
public class AdminDashboardDTO {
private long totalMedicines;
private long totalCategories;
private long totalAvailableStock;
private long lowStockMedicines;
private long expiredMedicines;
private long medicinesNearingExpiry;
private List<StaffDetailsDTO> staffDetails;
}

