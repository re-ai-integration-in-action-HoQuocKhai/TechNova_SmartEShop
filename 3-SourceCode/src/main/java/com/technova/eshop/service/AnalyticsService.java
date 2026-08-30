package com.technova.eshop.service;

import com.technova.eshop.dto.RevenueSummaryDTO;
import com.technova.eshop.dto.TopProductDTO;

import java.util.List;

public interface AnalyticsService {
    RevenueSummaryDTO getRevenueSummary();
    List<TopProductDTO> getTopSellingProducts();
}
