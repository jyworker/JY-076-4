package com.iyzipay.model.crossborder;

import com.iyzipay.HashValidator;
import com.iyzipay.IyzipayResource;
import com.iyzipay.ResponseSignatureGenerator;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Arrays;

public class Adjustment extends IyzipayResource implements ResponseSignatureGenerator {

    private String adjustmentId;
    private String batchId;
    private String transactionId;
    private AdjustmentType adjustmentType;
    private AdjustmentStatus status;
    private String currency;
    private BigDecimal originalAmount;
    private BigDecimal adjustedAmount;
    private BigDecimal differenceAmount;
    private BigDecimal exchangeRateDiff;
    private String fromCurrency;
    private String toCurrency;
    private BigDecimal originalExchangeRate;
    private BigDecimal correctedExchangeRate;
    private BigDecimal originalFeeAmount;
    private BigDecimal correctedFeeAmount;
    private String reasonCode;
    private String reasonDescription;
    private String approverId;
    private String operatorId;
    private String referenceAdjustmentId;
    private long createdAt;
    private long approvedAt;
    private long executedAt;
    private String remark;
    private String signature;

    public boolean verifySignature(String secretKey) {
        String calculated = generateSignature(secretKey,
                Arrays.asList(getAdjustmentId(), getAdjustmentType(), getStatus(),
                        getOriginalAmount(), getAdjustedAmount(), getDifferenceAmount()));
        return HashValidator.hashValid(getSignature(), calculated);
    }

    public String getAdjustmentId() {
        return adjustmentId;
    }

    public void setAdjustmentId(String adjustmentId) {
        this.adjustmentId = adjustmentId;
    }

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

    public AdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(AdjustmentStatus status) {
        this.status = status;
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

    public BigDecimal getAdjustedAmount() {
        return adjustedAmount;
    }

    public void setAdjustedAmount(BigDecimal adjustedAmount) {
        this.adjustedAmount = adjustedAmount;
    }

    public BigDecimal getDifferenceAmount() {
        return differenceAmount;
    }

    public void setDifferenceAmount(BigDecimal differenceAmount) {
        this.differenceAmount = differenceAmount;
    }

    public BigDecimal getExchangeRateDiff() {
        return exchangeRateDiff;
    }

    public void setExchangeRateDiff(BigDecimal exchangeRateDiff) {
        this.exchangeRateDiff = exchangeRateDiff;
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

    public BigDecimal getOriginalFeeAmount() {
        return originalFeeAmount;
    }

    public void setOriginalFeeAmount(BigDecimal originalFeeAmount) {
        this.originalFeeAmount = originalFeeAmount;
    }

    public BigDecimal getCorrectedFeeAmount() {
        return correctedFeeAmount;
    }

    public void setCorrectedFeeAmount(BigDecimal correctedFeeAmount) {
        this.correctedFeeAmount = correctedFeeAmount;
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

    public String getApproverId() {
        return approverId;
    }

    public void setApproverId(String approverId) {
        this.approverId = approverId;
    }

    public String getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(String operatorId) {
        this.operatorId = operatorId;
    }

    public String getReferenceAdjustmentId() {
        return referenceAdjustmentId;
    }

    public void setReferenceAdjustmentId(String referenceAdjustmentId) {
        this.referenceAdjustmentId = referenceAdjustmentId;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getApprovedAt() {
        return approvedAt;
    }

    public void setApprovedAt(long approvedAt) {
        this.approvedAt = approvedAt;
    }

    public long getExecutedAt() {
        return executedAt;
    }

    public void setExecutedAt(long executedAt) {
        this.executedAt = executedAt;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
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
