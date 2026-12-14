package com.meditrack.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name= "medicines")
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
public class Medicine extends BaseEntity {
	@Column(name="medicine_name", length = 100, nullable=false)
	private String medicineName;
	
	@Column(name="manufacturer", length = 100, nullable = false)
	private String manufacturer;
	
	@Enumerated(EnumType.STRING)
	@Column(name="category", nullable = false)
	private MedicineCategory category;
	
	@Column(name="expiry_date", nullable= false)
	private LocalDate expiryDate;
	
	@Column(name="stock", nullable=false)
	private int stock;
	
	@Column(name="stock_threshold", nullable = false)
	private int stockThreshold;
	
	@OneToMany(mappedBy = "medicine")
	@ToString.Exclude
	private List<StockTransaction> stockTransactions = new ArrayList<>();

}
