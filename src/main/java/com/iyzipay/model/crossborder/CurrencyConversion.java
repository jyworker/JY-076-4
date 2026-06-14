package com.iyzipay.model.crossborder;

import com.iyzipay.HashValidator;
import com.iyzipay.IyzipayResource;
import com.iyzipay.ResponseSignatureGenerator;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Arrays;

public class CurrencyConversion extends IyzipayResource implements ResponseSignatureGenerator {

    private String conversionId;
    private String fromCurrency;
    private String toCurrency;
    private BigDecimal sourceAmount;
    private BigDecimal targetAmount;
    private BigDecimal appliedRate;
    private ExchangeRateSource rateSource;
    private String rateLockId;
    private BigDecimal feeAmount;
    private String feeCurrency;
    private BigDecimal spreadAmount;
    private long conversionTime;
    private String referenceId;
    private String signature;

    public boolean verifySignature(String secretKey) {
        String calculated = generateSignature(secretKey,
                Arrays.asList(getConversionId(), getFromCurrency(), getToCurrency(),
                        getSourceAmount(), getTargetAmount(), getAppliedRate()));
        return HashValidator.hashValid(getSignature(), calculated);
    }

    public String getConversionId() {
        return conversionId;
    }

    public void setConversionId(String conversionId) {
        this.conversionId = conversionId;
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

    public BigDecimal getSourceAmount() {
        return sourceAmount;
    }

    public void setSourceAmount(BigDecimal sourceAmount) {
        this.sourceAmount = sourceAmount;
    }

    public BigDecimal getTargetAmount() {
        return targetAmount;
    }

    public void setTargetAmount(BigDecimal targetAmount) {
        this.targetAmount = targetAmount;
    }

    public BigDecimal getAppliedRate() {
        return appliedRate;
    }

    public void setAppliedRate(BigDecimal appliedRate) {
        this.appliedRate = appliedRate;
    }

    public ExchangeRateSource getRateSource() {
        return rateSource;
    }

    public void setRateSource(ExchangeRateSource rateSource) {
        this.rateSource = rateSource;
    }

    public String getRateLockId() {
        return rateLockId;
    }

    public void setRateLockId(String rateLockId) {
        this.rateLockId = rateLockId;
    }

    public BigDecimal getFeeAmount() {
        return feeAmount;
    }

    public void setFeeAmount(BigDecimal feeAmount) {
        this.feeAmount = feeAmount;
    }

    public String getFeeCurrency() {
        return feeCurrency;
    }

    public void setFeeCurrency(String feeCurrency) {
        this.feeCurrency = feeCurrency;
    }

    public BigDecimal getSpreadAmount() {
        return spreadAmount;
    }

    public void setSpreadAmount(BigDecimal spreadAmount) {
        this.spreadAmount = spreadAmount;
    }

    public long getConversionTime() {
        return conversionTime;
    }

    public void setConversionTime(long conversionTime) {
        this.conversionTime = conversionTime;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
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
