package com.meditrack.dto;

import java.time.LocalDate;

public class ExpiryAlertDTO {

    private Long id;
    private String medicineName;
    private String manufacturer;
    private LocalDate expiryDate;
    private Integer stock;
    private String status;
    private long daysRemaining;

    public ExpiryAlertDTO(Long id, String medicineName,
            String manufacturer, LocalDate expiryDate,
            Integer stock, String status, long daysRemaining) {
        this.id = id;
        this.medicineName = medicineName;
        this.manufacturer = manufacturer;
        this.expiryDate = expiryDate;
        this.stock = stock;
        this.status = status;
        this.daysRemaining = daysRemaining;
    }



	public Long getId() { return id; }
    public String getMedicineName() { return medicineName; }
    public String getManufacturer() { return manufacturer; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public Integer getStock() { return stock; }
    public String getStatus() { return status; }
    public long getDaysRemaining() { return daysRemaining; }
}
