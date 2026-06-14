package com.iyzipay.request.crossborder;

import com.iyzipay.Request;
import com.iyzipay.ToStringRequestBuilder;

import java.math.BigDecimal;

public class CreateCurrencyConversionRequest extends Request {

    private String fromCurrency;
    private String toCurrency;
    private BigDecimal sourceAmount;
    private String rateLockId;
    private String referenceId;
    private String description;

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

    public String getRateLockId() {
        return rateLockId;
    }

    public void setRateLockId(String rateLockId) {
        this.rateLockId = rateLockId;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return new ToStringRequestBuilder(this)
                .appendSuper(super.toString())
                .append("fromCurrency", fromCurrency)
                .append("toCurrency", toCurrency)
                .append("sourceAmount", sourceAmount)
                .append("rateLockId", rateLockId)
                .append("referenceId", referenceId)
                .append("description", description)
                .toString();
    }
}
