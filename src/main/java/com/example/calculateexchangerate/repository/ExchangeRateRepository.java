package com.example.calculateexchangerate.repository;

import com.example.calculateexchangerate.entity.ExchangeRate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ExchangeRateRepository extends JpaRepository<ExchangeRate, String> {
    Optional<ExchangeRate> findTopByBaseCcyAndCcyOrderByEffectiveDateDesc(String baseCcy, String ccy);
}
