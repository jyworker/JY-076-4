package com.iyzipay.request.crossborder;

import com.iyzipay.Request;
import com.iyzipay.ToStringRequestBuilder;

import java.math.BigDecimal;

public class CreateExchangeRateLockRequest extends Request {

    private String fromCurrency;
    private String toCurrency;
    private BigDecimal amount;
    private String amountCurrency;
    private Long lockDurationSeconds;
    private String referenceId;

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

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getAmountCurrency() {
        return amountCurrency;
    }

    public void setAmountCurrency(String amountCurrency) {
        this.amountCurrency = amountCurrency;
    }

    public Long getLockDurationSeconds() {
        return lockDurationSeconds;
    }

    public void setLockDurationSeconds(Long lockDurationSeconds) {
        this.lockDurationSeconds = lockDurationSeconds;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    @Override
    public String toString() {
        return new ToStringRequestBuilder(this)
                .appendSuper(super.toString())
                .append("fromCurrency", fromCurrency)
                .append("toCurrency", toCurrency)
                .append("amount", amount)
                .append("amountCurrency", amountCurrency)
                .append("lockDurationSeconds", lockDurationSeconds)
                .append("referenceId", referenceId)
                .toString();
    }
}
