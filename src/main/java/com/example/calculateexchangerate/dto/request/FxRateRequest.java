package com.example.calculateexchangerate.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FxRateRequest {
    private Double inputAmount;
    private String fromCcy;
    private String toCcy;
    //private String debitAccountCcy;
}
