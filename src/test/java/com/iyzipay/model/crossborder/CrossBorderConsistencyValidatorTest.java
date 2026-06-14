package com.iyzipay.model.crossborder;

import org.junit.Test;

import java.math.BigDecimal;

import static org.junit.Assert.*;

public class CrossBorderConsistencyValidatorTest {

    @Test
    public void should_validate_amount_equality_within_tolerance() {
        assertTrue(CrossBorderConsistencyService.ConsistencyValidator.validateAmountEquality(
                new BigDecimal("100.00"),
                new BigDecimal("100.00"),
                new BigDecimal("0.01")
        ));
    }

    @Test
    public void should_validate_amount_equality_at_tolerance_boundary() {
        assertTrue(CrossBorderConsistencyService.ConsistencyValidator.validateAmountEquality(
                new BigDecimal("100.00"),
                new BigDecimal("99.99"),
                new BigDecimal("0.01")
        ));
    }

    @Test
    public void should_fail_amount_equality_outside_tolerance() {
        assertFalse(CrossBorderConsistencyService.ConsistencyValidator.validateAmountEquality(
                new BigDecimal("100.00"),
                new BigDecimal("99.98"),
                new BigDecimal("0.01")
        ));
    }

    @Test
    public void should_handle_null_values_in_amount_equality() {
        assertTrue(CrossBorderConsistencyService.ConsistencyValidator.validateAmountEquality(
                null,
                null,
                new BigDecimal("0.01")
        ));
        assertFalse(CrossBorderConsistencyService.ConsistencyValidator.validateAmountEquality(
                new BigDecimal("100.00"),
                null,
                new BigDecimal("0.01")
        ));
        assertFalse(CrossBorderConsistencyService.ConsistencyValidator.validateAmountEquality(
                null,
                new BigDecimal("100.00"),
                new BigDecimal("0.01")
        ));
    }

    @Test
    public void should_validate_exchange_rate_within_tolerance_percent() {
        assertTrue(CrossBorderConsistencyService.ConsistencyValidator.validateExchangeRateAccuracy(
                new BigDecimal("7.2500"),
                new BigDecimal("7.2500"),
                new BigDecimal("0.1")
        ));
    }

    @Test
    public void should_validate_exchange_rate_within_one_percent() {
        assertTrue(CrossBorderConsistencyService.ConsistencyValidator.validateExchangeRateAccuracy(
                new BigDecimal("7.2500"),
                new BigDecimal("7.2862"),
                new BigDecimal("0.5")
        ));
    }

    @Test
    public void should_fail_exchange_rate_outside_tolerance_percent() {
        assertFalse(CrossBorderConsistencyService.ConsistencyValidator.validateExchangeRateAccuracy(
                new BigDecimal("7.2500"),
                new BigDecimal("7.5000"),
                new BigDecimal("0.5")
        ));
    }

    @Test
    public void should_handle_null_values_in_exchange_rate() {
        assertFalse(CrossBorderConsistencyService.ConsistencyValidator.validateExchangeRateAccuracy(
                null,
                new BigDecimal("7.2500"),
                new BigDecimal("0.1")
        ));
        assertFalse(CrossBorderConsistencyService.ConsistencyValidator.validateExchangeRateAccuracy(
                new BigDecimal("7.2500"),
                null,
                new BigDecimal("0.1")
        ));
    }

    @Test
    public void should_validate_fee_sum_consistency() {
        assertTrue(CrossBorderConsistencyService.ConsistencyValidator.validateFeeSumConsistency(
                new BigDecimal("100.00"),
                new BigDecimal("3.50"),
                new BigDecimal("96.50")
        ));
    }

    @Test
    public void should_validate_fee_sum_with_minor_diff() {
        assertTrue(CrossBorderConsistencyService.ConsistencyValidator.validateFeeSumConsistency(
                new BigDecimal("100.00"),
                new BigDecimal("3.50"),
                new BigDecimal("96.499")
        ));
    }

    @Test
    public void should_fail_fee_sum_with_significant_diff() {
        assertFalse(CrossBorderConsistencyService.ConsistencyValidator.validateFeeSumConsistency(
                new BigDecimal("100.00"),
                new BigDecimal("3.50"),
                new BigDecimal("95.00")
        ));
    }

    @Test
    public void should_handle_null_values_in_fee_sum() {
        assertFalse(CrossBorderConsistencyService.ConsistencyValidator.validateFeeSumConsistency(
                null,
                new BigDecimal("3.50"),
                new BigDecimal("96.50")
        ));
        assertFalse(CrossBorderConsistencyService.ConsistencyValidator.validateFeeSumConsistency(
                new BigDecimal("100.00"),
                null,
                new BigDecimal("96.50")
        ));
        assertFalse(CrossBorderConsistencyService.ConsistencyValidator.validateFeeSumConsistency(
                new BigDecimal("100.00"),
                new BigDecimal("3.50"),
                null
        ));
    }
}
