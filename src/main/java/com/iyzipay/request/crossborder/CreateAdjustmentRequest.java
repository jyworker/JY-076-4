package com.iyzipay.request.crossborder;

import com.iyzipay.Request;
import com.iyzipay.ToStringRequestBuilder;
import com.iyzipay.model.crossborder.AdjustmentType;

import java.math.BigDecimal;

public class CreateAdjustmentRequest extends Request {

    private String batchId;
    private String transactionId;
    private AdjustmentType adjustmentType;
    private String currency;
    private BigDecimal originalAmount;
    private BigDecimal correctedAmount;
    private String fromCurrency;
    private String toCurrency;
    private BigDecimal originalExchangeRate;
    private BigDecimal correctedExchangeRate;
    private String reasonCode;
    private String reasonDescription;
    private String operatorId;
    private String remark;

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public AdjustmentType getAdjustmentType() {
        return adjustmentType;
    }

    public void setAdjustmentType(AdjustmentType adjustmentType) {
        this.adjustmentType = adjustmentType;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public BigDecimal getOriginalAmount() {
        return originalAmount;
    }

    public void setOriginalAmount(BigDecimal originalAmount) {
        this.originalAmount = originalAmount;
    }

    public BigDecimal getCorrectedAmount() {
        return correctedAmount;
    }

    public void setCorrectedAmount(BigDecimal correctedAmount) {
        this.correctedAmount = correctedAmount;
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

    public BigDecimal getOriginalExchangeRate() {
        return originalExchangeRate;
    }

    public void setOriginalExchangeRate(BigDecimal originalExchangeRate) {
        this.originalExchangeRate = originalExchangeRate;
    }

    public BigDecimal getCorrectedExchangeRate() {
        return correctedExchangeRate;
    }

    public void setCorrectedExchangeRate(BigDecimal correctedExchangeRate) {
        this.correctedExchangeRate = correctedExchangeRate;
    }

    public String getReasonCode() {
        return reasonCode;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public String getReasonDescription() {
        return reasonDescription;
    }

    public void setReasonDescription(String reasonDescription) {
        this.reasonDescription = reasonDescription;
    }

    public String getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(String operatorId) {
        this.operatorId = operatorId;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return new ToStringRequestBuilder(this)
                .appendSuper(super.toString())
                .append("batchId", batchId)
                .append("transactionId", transactionId)
                .append("adjustmentType", adjustmentType)
                .append("currency", currency)
                .append("originalAmount", originalAmount)
                .append("correctedAmount", correctedAmount)
                .append("fromCurrency", fromCurrency)
                .append("toCurrency", toCurrency)
                .append("originalExchangeRate", originalExchangeRate)
                .append("correctedExchangeRate", correctedExchangeRate)
                .append("reasonCode", reasonCode)
                .append("reasonDescription", reasonDescription)
                .append("operatorId", operatorId)
                .append("remark", remark)
                .toString();
    }
}
