package com.iyzipay.model.crossborder;

import com.iyzipay.request.crossborder.CreateExchangeRateLockRequest;
import com.iyzipay.request.crossborder.RetrieveExchangeRateRequest;
import org.junit.Test;

import java.math.BigDecimal;

import static org.junit.Assert.*;

public class CrossBorderModelTest {

    @Test
    public void should_set_and_get_exchange_rate_fields() {
        ExchangeRate rate = new ExchangeRate();
        rate.setExchangeRateId("ER-001");
        rate.setFromCurrency("USD");
        rate.setToCurrency("CNY");
        rate.setRate(new BigDecimal("7.2500"));
        rate.setInverseRate(new BigDecimal("0.1379"));
        rate.setSource(ExchangeRateSource.MARKET_RATE);
        rate.setRateDate("2026-06-14");
        rate.setValidFrom(1718323200000L);
        rate.setValidTo(1718409599000L);
        rate.setSpread(new BigDecimal("0.0015"));

        assertEquals("ER-001", rate.getExchangeRateId());
        assertEquals("USD", rate.getFromCurrency());
        assertEquals("CNY", rate.getToCurrency());
        assertEquals(new BigDecimal("7.2500"), rate.getRate());
        assertEquals(new BigDecimal("0.1379"), rate.getInverseRate());
        assertEquals(ExchangeRateSource.MARKET_RATE, rate.getSource());
        assertEquals("2026-06-14", rate.getRateDate());
        assertEquals(1718323200000L, rate.getValidFrom());
        assertEquals(1718409599000L, rate.getValidTo());
        assertEquals(new BigDecimal("0.0015"), rate.getSpread());
    }

    @Test
    public void should_set_and_get_exchange_rate_lock_fields() {
        ExchangeRateLock lock = new ExchangeRateLock();
        lock.setLockId("LOCK-001");
        lock.setFromCurrency("USD");
        lock.setToCurrency("EUR");
        lock.setLockedRate(new BigDecimal("0.9200"));
        lock.setLockedAmount(new BigDecimal("10000.00"));
        lock.setAmountCurrency("USD");
        lock.setStatus(ExchangeRateLockStatus.ACTIVE);
        lock.setLockedAt(1718323200000L);
        lock.setExpiresAt(1718409600000L);
        lock.setGuaranteedAmount(new BigDecimal("9200.00"));

        assertEquals("LOCK-001", lock.getLockId());
        assertEquals("USD", lock.getFromCurrency());
        assertEquals("EUR", lock.getToCurrency());
        assertEquals(new BigDecimal("0.9200"), lock.getLockedRate());
        assertEquals(new BigDecimal("10000.00"), lock.getLockedAmount());
        assertEquals("USD", lock.getAmountCurrency());
        assertEquals(ExchangeRateLockStatus.ACTIVE, lock.getStatus());
    }

    @Test
    public void should_set_and_get_currency_conversion_fields() {
        CurrencyConversion conversion = new CurrencyConversion();
        conversion.setConversionId("CONV-001");
        conversion.setFromCurrency("USD");
        conversion.setToCurrency("CNY");
        conversion.setSourceAmount(new BigDecimal("1000.00"));
        conversion.setTargetAmount(new BigDecimal("7250.00"));
        conversion.setAppliedRate(new BigDecimal("7.2500"));
        conversion.setRateSource(ExchangeRateSource.LOCKED_RATE);
        conversion.setRateLockId("LOCK-001");
        conversion.setFeeAmount(new BigDecimal("7.25"));
        conversion.setFeeCurrency("CNY");
        conversion.setConversionTime(1718323200000L);
        conversion.setReferenceId("REF-001");

        assertEquals("CONV-001", conversion.getConversionId());
        assertEquals(new BigDecimal("1000.00"), conversion.getSourceAmount());
        assertEquals(new BigDecimal("7250.00"), conversion.getTargetAmount());
        assertEquals(new BigDecimal("7.2500"), conversion.getAppliedRate());
        assertEquals(ExchangeRateSource.LOCKED_RATE, conversion.getRateSource());
    }

    @Test
    public void should_set_and_get_channel_fee_split_fields() {
        ChannelFeeSplit split = new ChannelFeeSplit();
        split.setSplitId("SPLIT-001");
        split.setSettlementBatchId("BATCH-001");
        split.setTransactionId("TX-001");
        split.setChannelType(ChannelType.SWIFT);
        split.setChannelCode("SWIFT-BANK-001");
        split.setTotalAmount(new BigDecimal("10000.00"));
        split.setAmountCurrency("USD");
        split.setChannelFeeAmount(new BigDecimal("50.00"));
        split.setChannelFeeRate(new BigDecimal("0.005"));
        split.setPlatformFeeAmount(new BigDecimal("20.00"));
        split.setPlatformFeeRate(new BigDecimal("0.002"));
        split.setMerchantNetAmount(new BigDecimal("9930.00"));

        assertEquals("SPLIT-001", split.getSplitId());
        assertEquals(ChannelType.SWIFT, split.getChannelType());
        assertEquals(new BigDecimal("10000.00"), split.getTotalAmount());
        assertEquals(new BigDecimal("50.00"), split.getChannelFeeAmount());
        assertEquals(new BigDecimal("9930.00"), split.getMerchantNetAmount());
    }

    @Test
    public void should_set_and_get_fee_detail_fields() {
        ChannelFeeSplit.FeeDetail detail = new ChannelFeeSplit.FeeDetail();
        detail.setFeeCode("FX_FEE");
        detail.setFeeName("Foreign Exchange Fee");
        detail.setFeeAmount(new BigDecimal("15.00"));
        detail.setFeeCurrency("USD");
        detail.setFeeRate(new BigDecimal("0.0015"));
        detail.setFeeBearer("MERCHANT");

        assertEquals("FX_FEE", detail.getFeeCode());
        assertEquals("Foreign Exchange Fee", detail.getFeeName());
        assertEquals(new BigDecimal("15.00"), detail.getFeeAmount());
    }

    @Test
    public void should_set_and_get_settlement_batch_fields() {
        SettlementBatch batch = new SettlementBatch();
        batch.setBatchId("BATCH-001");
        batch.setBatchName("Daily Settlement 2026-06-14");
        batch.setStatus(BatchStatus.CREATED);
        batch.setSettlementCurrency("CNY");
        batch.setSourceCurrency("USD");
        batch.setChannelType(ChannelType.SWIFT);
        batch.setTotalTransactionCount(100);
        batch.setSuccessTransactionCount(0);
        batch.setFailedTransactionCount(0);
        batch.setTotalAmount(new BigDecimal("500000.00"));
        batch.setTotalFeeAmount(new BigDecimal("2500.00"));
        batch.setNetSettlementAmount(new BigDecimal("497500.00"));
        batch.setSettlementDate("2026-06-14");

        assertEquals("BATCH-001", batch.getBatchId());
        assertEquals(BatchStatus.CREATED, batch.getStatus());
        assertEquals(Integer.valueOf(100), batch.getTotalTransactionCount());
        assertEquals(new BigDecimal("500000.00"), batch.getTotalAmount());
    }

    @Test
    public void should_set_and_get_settlement_transaction_fields() {
        SettlementTransaction tx = new SettlementTransaction();
        tx.setTransactionId("TX-001");
        tx.setBatchId("BATCH-001");
        tx.setMerchantId("MCH-001");
        tx.setChannelType(ChannelType.SWIFT);
        tx.setSourceCurrency("USD");
        tx.setSourceAmount(new BigDecimal("1000.00"));
        tx.setSettlementCurrency("CNY");
        tx.setSettlementAmount(new BigDecimal("7250.00"));
        tx.setExchangeRateApplied(new BigDecimal("7.2500"));
        tx.setChannelFeeAmount(new BigDecimal("15.00"));
        tx.setPlatformFeeAmount(new BigDecimal("5.00"));
        tx.setNetMerchantAmount(new BigDecimal("7230.00"));
        tx.setStatus(SettlementStatus.PENDING);

        assertEquals("TX-001", tx.getTransactionId());
        assertEquals(new BigDecimal("1000.00"), tx.getSourceAmount());
        assertEquals(new BigDecimal("7250.00"), tx.getSettlementAmount());
        assertEquals(SettlementStatus.PENDING, tx.getStatus());
    }

    @Test
    public void should_set_and_get_adjustment_fields() {
        Adjustment adjustment = new Adjustment();
        adjustment.setAdjustmentId("ADJ-001");
        adjustment.setBatchId("BATCH-001");
        adjustment.setTransactionId("TX-001");
        adjustment.setAdjustmentType(AdjustmentType.EXCHANGE_RATE_DIFF);
        adjustment.setStatus(AdjustmentStatus.PENDING);
        adjustment.setCurrency("CNY");
        adjustment.setOriginalAmount(new BigDecimal("7250.00"));
        adjustment.setAdjustedAmount(new BigDecimal("7255.00"));
        adjustment.setDifferenceAmount(new BigDecimal("5.00"));
        adjustment.setFromCurrency("USD");
        adjustment.setToCurrency("CNY");
        adjustment.setOriginalExchangeRate(new BigDecimal("7.2500"));
        adjustment.setCorrectedExchangeRate(new BigDecimal("7.2550"));
        adjustment.setReasonCode("FX_RATE_UPDATE");
        adjustment.setReasonDescription("Exchange rate updated after settlement");

        assertEquals("ADJ-001", adjustment.getAdjustmentId());
        assertEquals(AdjustmentType.EXCHANGE_RATE_DIFF, adjustment.getAdjustmentType());
        assertEquals(new BigDecimal("5.00"), adjustment.getDifferenceAmount());
    }

    @Test
    public void should_build_retrieve_exchange_rate_request() {
        RetrieveExchangeRateRequest request = new RetrieveExchangeRateRequest();
        request.setLocale("en");
        request.setConversationId("conv-001");
        request.setFromCurrency("USD");
        request.setToCurrency("CNY");
        request.setSource(ExchangeRateSource.MARKET_RATE);
        request.setRateDate("2026-06-14");

        assertEquals("USD", request.getFromCurrency());
        assertEquals("CNY", request.getToCurrency());
        assertEquals(ExchangeRateSource.MARKET_RATE, request.getSource());
        assertNotNull(request.toString());
    }

    @Test
    public void should_build_create_exchange_rate_lock_request() {
        CreateExchangeRateLockRequest request = new CreateExchangeRateLockRequest();
        request.setLocale("en");
        request.setConversationId("conv-001");
        request.setFromCurrency("USD");
        request.setToCurrency("EUR");
        request.setAmount(new BigDecimal("10000.00"));
        request.setAmountCurrency("USD");
        request.setLockDurationSeconds(86400L);
        request.setReferenceId("REF-001");

        assertEquals("USD", request.getFromCurrency());
        assertEquals("EUR", request.getToCurrency());
        assertEquals(new BigDecimal("10000.00"), request.getAmount());
        assertEquals(Long.valueOf(86400L), request.getLockDurationSeconds());
        assertNotNull(request.toString());
    }
}
