package com.example.calculateexchangerate.service;

import com.example.calculateexchangerate.dto.request.FxRateRequest;
import com.example.calculateexchangerate.dto.response.FxRateResponse;

public interface FxRateService {
    FxRateResponse calculateRate(FxRateRequest fxRateRequest);
}
