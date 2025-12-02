package com.example.calculateexchangerate.dto.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FxRateResponse {
    private Double inputAmount;
    private Double rate;
    private Double convertedAmount;
    private String fromCcy;
    private String toCcy;
    //private String debitAccountCcy;
}
