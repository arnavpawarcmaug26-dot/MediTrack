package com.meditrack.service;

import java.util.List;
import com.meditrack.dto.ExpiryAlertDTO;

public interface ExpiryAlertService {

    List<ExpiryAlertDTO> getAllExpiryAlerts();

    List<ExpiryAlertDTO> getExpiredMedicines();

    List<ExpiryAlertDTO> getExpiringSoonMedicines();

    long getExpiredCount();

    long getExpiringSoonCount();
}