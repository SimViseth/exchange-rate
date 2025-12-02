package com.example.calculateexchangerate.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.security.Timestamp;

@Getter
@Setter
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "TBL_XRT_EXG_RATES")
public class ExchangeRate {
    @Id
    @Column(name = "REC_ID")
    String recId;

    @Column(name = "CCY")
    String ccy;

    @Column(name = "EFF_DATE")
    Timestamp effectiveDate;

    @Column(name = "BUY_RATE")
    Double buyRate;

    @Column(name = "SELL_RATE")
    Double sellRate;

    @Column(name = "MID_RATE")
    Double midRate;

    @Column(name = "CNTRY_CODE")
    String countryCode;

    @Column(name = "BASE_CCY")
    String baseCcy;
}
