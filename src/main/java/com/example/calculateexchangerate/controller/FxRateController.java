package com.example.calculateexchangerate.controller;

import com.example.calculateexchangerate.dto.request.FxRateRequest;
import com.example.calculateexchangerate.dto.response.FxRateResponse;
import com.example.calculateexchangerate.service.FxRateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class FxRateController {

    private final FxRateService fxRateService;

    @PostMapping("/calculate-rate")
    public FxRateResponse calculateRate(@RequestBody FxRateRequest fxRateRequest) {
        return fxRateService.calculateRate(fxRateRequest);
    }
}
