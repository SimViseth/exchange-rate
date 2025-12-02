package com.example.calculateexchangerate.service.serviceImpl;

import com.example.calculateexchangerate.dto.request.FxRateRequest;
import com.example.calculateexchangerate.dto.response.FxRateResponse;
import com.example.calculateexchangerate.entity.ExchangeRate;
import com.example.calculateexchangerate.repository.ExchangeRateRepository;
import com.example.calculateexchangerate.service.FxRateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FxRateServiceImpl implements FxRateService {

    private final ExchangeRateRepository exchangeRateRepository;

    @Override
    public FxRateResponse calculateRate(FxRateRequest req) {

        // If debit account is USD -> no FX conversion needed
//        if ("USD".equalsIgnoreCase(req.getDebitAccountCcy())) {
//            return FxRateResponse.builder()
//                    .inputAmount(req.getInputAmount())
//                    .rate(1.0)
//                    .convertedAmount(req.getInputAmount())
//                    .fromCcy(req.getFromCcy())
//                    .toCcy(req.getToCcy())
//                    .build();
//        }

        ExchangeRate rate = exchangeRateRepository
                .findTopByBaseCcyAndCcyOrderByEffectiveDateDesc(req.getFromCcy(), req.getToCcy())
                .orElseThrow(() -> new RuntimeException("Fx rate not found"));

        double converted = Math.ceil(req.getInputAmount() * rate.getSellRate());

        return FxRateResponse.builder()
                .inputAmount(req.getInputAmount())
                .rate(rate.getSellRate())
                .convertedAmount(converted)
                .fromCcy(req.getFromCcy())
                .toCcy(req.getToCcy())
                .build();
    }

}
