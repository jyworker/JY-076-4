package com.iyzipay.model.crossborder;

import com.iyzipay.ResponseSignatureGenerator;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class CrossBorderEnumTest {

    @Test
    public void should_have_all_settlement_statuses() {
        SettlementStatus[] values = SettlementStatus.values();
        assertTrue(Arrays.asList(values).contains(SettlementStatus.PENDING));
        assertTrue(Arrays.asList(values).contains(SettlementStatus.PROCESSING));
        assertTrue(Arrays.asList(values).contains(SettlementStatus.COMPLETED));
        assertTrue(Arrays.asList(values).contains(SettlementStatus.FAILED));
        assertTrue(Arrays.asList(values).contains(SettlementStatus.PARTIAL));
        assertTrue(Arrays.asList(values).contains(SettlementStatus.CANCELLED));
        assertTrue(Arrays.asList(values).contains(SettlementStatus.ROLLBACKED));
        assertEquals(7, values.length);
    }

    @Test
    public void should_have_all_adjustment_types() {
        AdjustmentType[] values = AdjustmentType.values();
        assertTrue(Arrays.asList(values).contains(AdjustmentType.EXCHANGE_RATE_DIFF));
        assertTrue(Arrays.asList(values).contains(AdjustmentType.FEE_MISMATCH));
        assertTrue(Arrays.asList(values).contains(AdjustmentType.AMOUNT_MISMATCH));
        assertTrue(Arrays.asList(values).contains(AdjustmentType.CHANNEL_ERROR));
        assertTrue(Arrays.asList(values).contains(AdjustmentType.MANUAL_ADJUSTMENT));
        assertTrue(Arrays.asList(values).contains(AdjustmentType.SYSTEM_ERROR));
        assertTrue(Arrays.asList(values).contains(AdjustmentType.RECONCILIATION_DIFF));
        assertEquals(7, values.length);
    }

    @Test
    public void should_have_all_channel_types() {
        ChannelType[] values = ChannelType.values();
        assertTrue(Arrays.asList(values).contains(ChannelType.SWIFT));
        assertTrue(Arrays.asList(values).contains(ChannelType.SEPA));
        assertTrue(Arrays.asList(values).contains(ChannelType.ACH));
        assertTrue(Arrays.asList(values).contains(ChannelType.WIRED));
        assertTrue(Arrays.asList(values).contains(ChannelType.LOCAL_BANK));
        assertTrue(Arrays.asList(values).contains(ChannelType.VISA_NET));
        assertTrue(Arrays.asList(values).contains(ChannelType.MASTERCARD_NET));
        assertTrue(Arrays.asList(values).contains(ChannelType.UNIONPAY));
        assertTrue(Arrays.asList(values).contains(ChannelType.ALIPAY));
        assertTrue(Arrays.asList(values).contains(ChannelType.WECHATPAY));
        assertTrue(Arrays.asList(values).contains(ChannelType.THIRD_PARTY));
        assertEquals(11, values.length);
    }

    @Test
    public void should_have_all_exchange_rate_sources() {
        ExchangeRateSource[] values = ExchangeRateSource.values();
        assertTrue(Arrays.asList(values).contains(ExchangeRateSource.CENTRAL_BANK));
        assertTrue(Arrays.asList(values).contains(ExchangeRateSource.MARKET_RATE));
        assertTrue(Arrays.asList(values).contains(ExchangeRateSource.LOCKED_RATE));
        assertTrue(Arrays.asList(values).contains(ExchangeRateSource.NEGOTIATED_RATE));
        assertTrue(Arrays.asList(values).contains(ExchangeRateSource.INTERNAL_RATE));
        assertEquals(5, values.length);
    }

    @Test
    public void should_have_all_migration_statuses() {
        MigrationStatus[] values = MigrationStatus.values();
        assertTrue(Arrays.asList(values).contains(MigrationStatus.INIT));
        assertTrue(Arrays.asList(values).contains(MigrationStatus.VALIDATING));
        assertTrue(Arrays.asList(values).contains(MigrationStatus.MIGRATING));
        assertTrue(Arrays.asList(values).contains(MigrationStatus.COMPLETED));
        assertTrue(Arrays.asList(values).contains(MigrationStatus.FAILED));
        assertTrue(Arrays.asList(values).contains(MigrationStatus.ROLLBACKING));
        assertTrue(Arrays.asList(values).contains(MigrationStatus.ROLLBACKED));
        assertTrue(Arrays.asList(values).contains(MigrationStatus.PARTIAL_ROLLBACK));
        assertEquals(8, values.length);
    }

    @Test
    public void should_have_all_exchange_rate_lock_statuses() {
        ExchangeRateLockStatus[] values = ExchangeRateLockStatus.values();
        assertTrue(Arrays.asList(values).contains(ExchangeRateLockStatus.ACTIVE));
        assertTrue(Arrays.asList(values).contains(ExchangeRateLockStatus.EXPIRED));
        assertTrue(Arrays.asList(values).contains(ExchangeRateLockStatus.CONSUMED));
        assertTrue(Arrays.asList(values).contains(ExchangeRateLockStatus.CANCELLED));
        assertTrue(Arrays.asList(values).contains(ExchangeRateLockStatus.RELEASED));
        assertEquals(5, values.length);
    }

    @Test
    public void should_have_all_batch_statuses() {
        BatchStatus[] values = BatchStatus.values();
        assertTrue(Arrays.asList(values).contains(BatchStatus.CREATED));
        assertTrue(Arrays.asList(values).contains(BatchStatus.VALIDATING));
        assertTrue(Arrays.asList(values).contains(BatchStatus.PROCESSING));
        assertTrue(Arrays.asList(values).contains(BatchStatus.EXECUTING));
        assertTrue(Arrays.asList(values).contains(BatchStatus.COMPLETED));
        assertTrue(Arrays.asList(values).contains(BatchStatus.PARTIAL_COMPLETED));
        assertTrue(Arrays.asList(values).contains(BatchStatus.FAILED));
        assertTrue(Arrays.asList(values).contains(BatchStatus.CANCELLED));
        assertTrue(Arrays.asList(values).contains(BatchStatus.RECONCILING));
        assertEquals(9, values.length);
    }

    @Test
    public void should_have_all_adjustment_statuses() {
        AdjustmentStatus[] values = AdjustmentStatus.values();
        assertTrue(Arrays.asList(values).contains(AdjustmentStatus.PENDING));
        assertTrue(Arrays.asList(values).contains(AdjustmentStatus.APPROVED));
        assertTrue(Arrays.asList(values).contains(AdjustmentStatus.REJECTED));
        assertTrue(Arrays.asList(values).contains(AdjustmentStatus.EXECUTING));
        assertTrue(Arrays.asList(values).contains(AdjustmentStatus.COMPLETED));
        assertTrue(Arrays.asList(values).contains(AdjustmentStatus.FAILED));
        assertTrue(Arrays.asList(values).contains(AdjustmentStatus.CANCELLED));
        assertEquals(7, values.length);
    }
}
