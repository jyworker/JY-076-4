package com.iyzipay.model.crossborder;

import com.iyzipay.HashValidator;
import com.iyzipay.IyzipayResource;
import com.iyzipay.ResponseSignatureGenerator;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class ChannelFeeConfig extends IyzipayResource implements ResponseSignatureGenerator {

    private String configId;
    private ChannelType channelType;
    private String channelCode;
    private String fromCurrency;
    private String toCurrency;
    private BigDecimal baseFeeRate;
    private BigDecimal baseFeeFixed;
    private String feeCurrency;
    private BigDecimal minimumFeeAmount;
    private BigDecimal maximumFeeAmount;
    private List<FeeTier> feeTiers;
    private String settlementCurrency;
    private boolean fxEnabled;
    private long effectiveFrom;
    private Long effectiveTo;
    private String signature;

    public static class FeeTier {
        private BigDecimal minAmount;
        private BigDecimal maxAmount;
        private BigDecimal feeRate;
        private BigDecimal feeFixed;

        public BigDecimal getMinAmount() {
            return minAmount;
        }

        public void setMinAmount(BigDecimal minAmount) {
            this.minAmount = minAmount;
        }

        public BigDecimal getMaxAmount() {
            return maxAmount;
        }

        public void setMaxAmount(BigDecimal maxAmount) {
            this.maxAmount = maxAmount;
        }

        public BigDecimal getFeeRate() {
            return feeRate;
        }

        public void setFeeRate(BigDecimal feeRate) {
            this.feeRate = feeRate;
        }

        public BigDecimal getFeeFixed() {
            return feeFixed;
        }

        public void setFeeFixed(BigDecimal feeFixed) {
            this.feeFixed = feeFixed;
        }

        @Override
        public String toString() {
            return ToStringBuilder.reflectionToString(this, ToStringStyle.MULTI_LINE_STYLE);
        }
    }

    public boolean verifySignature(String secretKey) {
        String calculated = generateSignature(secretKey,
                Arrays.asList(getConfigId(), getChannelType(), getChannelCode(),
                        getFromCurrency(), getToCurrency(), getBaseFeeRate()));
        return HashValidator.hashValid(getSignature(), calculated);
    }

    public String getConfigId() {
        return configId;
    }

    public void setConfigId(String configId) {
        this.configId = configId;
    }

    public ChannelType getChannelType() {
        return channelType;
    }

    public void setChannelType(ChannelType channelType) {
        this.channelType = channelType;
    }

    public String getChannelCode() {
        return channelCode;
    }

    public void setChannelCode(String channelCode) {
        this.channelCode = channelCode;
    }

    public String getFromCurrency() {
        return fromCurrency;
    }

    public void setFromCurrency(String fromCurrency) {
        this.fromCurrency = fromCurrency;
    }

    public String getToCurrency() {
        return toCurrency;
    }

    public void setToCurrency(String toCurrency) {
        this.toCurrency = toCurrency;
    }

    public BigDecimal getBaseFeeRate() {
        return baseFeeRate;
    }

    public void setBaseFeeRate(BigDecimal baseFeeRate) {
        this.baseFeeRate = baseFeeRate;
    }

    public BigDecimal getBaseFeeFixed() {
        return baseFeeFixed;
    }

    public void setBaseFeeFixed(BigDecimal baseFeeFixed) {
        this.baseFeeFixed = baseFeeFixed;
    }

    public String getFeeCurrency() {
        return feeCurrency;
    }

    public void setFeeCurrency(String feeCurrency) {
        this.feeCurrency = feeCurrency;
    }

    public BigDecimal getMinimumFeeAmount() {
        return minimumFeeAmount;
    }

    public void setMinimumFeeAmount(BigDecimal minimumFeeAmount) {
        this.minimumFeeAmount = minimumFeeAmount;
    }

    public BigDecimal getMaximumFeeAmount() {
        return maximumFeeAmount;
    }

    public void setMaximumFeeAmount(BigDecimal maximumFeeAmount) {
        this.maximumFeeAmount = maximumFeeAmount;
    }

    public List<FeeTier> getFeeTiers() {
        return feeTiers;
    }

    public void setFeeTiers(List<FeeTier> feeTiers) {
        this.feeTiers = feeTiers;
    }

    public String getSettlementCurrency() {
        return settlementCurrency;
    }

    public void setSettlementCurrency(String settlementCurrency) {
        this.settlementCurrency = settlementCurrency;
    }

    public boolean isFxEnabled() {
        return fxEnabled;
    }

    public void setFxEnabled(boolean fxEnabled) {
        this.fxEnabled = fxEnabled;
    }

    public long getEffectiveFrom() {
        return effectiveFrom;
    }

    public void setEffectiveFrom(long effectiveFrom) {
        this.effectiveFrom = effectiveFrom;
    }

    public Long getEffectiveTo() {
        return effectiveTo;
    }

    public void setEffectiveTo(Long effectiveTo) {
        this.effectiveTo = effectiveTo;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.MULTI_LINE_STYLE);
    }
}
