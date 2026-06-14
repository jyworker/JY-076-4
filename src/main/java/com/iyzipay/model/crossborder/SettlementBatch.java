package com.iyzipay.model.crossborder;

import com.iyzipay.HashValidator;
import com.iyzipay.IyzipayResource;
import com.iyzipay.ResponseSignatureGenerator;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class SettlementBatch extends IyzipayResource implements ResponseSignatureGenerator {

    private String batchId;
    private String batchName;
    private BatchStatus status;
    private String settlementCurrency;
    private String sourceCurrency;
    private ChannelType channelType;
    private String channelCode;
    private Integer totalTransactionCount;
    private Integer successTransactionCount;
    private Integer failedTransactionCount;
    private BigDecimal totalAmount;
    private BigDecimal totalFeeAmount;
    private BigDecimal netSettlementAmount;
    private BigDecimal appliedExchangeRate;
    private long createdTime;
    private long executionTime;
    private long completedTime;
    private String settlementDate;
    private String cutOffTime;
    private List<String> transactionIds;
    private String previousBatchId;
    private String remark;
    private String signature;

    public boolean verifySignature(String secretKey) {
        String calculated = generateSignature(secretKey,
                Arrays.asList(getBatchId(), getStatus(), getSettlementCurrency(),
                        getTotalAmount(), getNetSettlementAmount(), getSettlementDate()));
        return HashValidator.hashValid(getSignature(), calculated);
    }

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public String getBatchName() {
        return batchName;
    }

    public void setBatchName(String batchName) {
        this.batchName = batchName;
    }

    public BatchStatus getStatus() {
        return status;
    }

    public void setStatus(BatchStatus status) {
        this.status = status;
    }

    public String getSettlementCurrency() {
        return settlementCurrency;
    }

    public void setSettlementCurrency(String settlementCurrency) {
        this.settlementCurrency = settlementCurrency;
    }

    public String getSourceCurrency() {
        return sourceCurrency;
    }

    public void setSourceCurrency(String sourceCurrency) {
        this.sourceCurrency = sourceCurrency;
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

    public Integer getTotalTransactionCount() {
        return totalTransactionCount;
    }

    public void setTotalTransactionCount(Integer totalTransactionCount) {
        this.totalTransactionCount = totalTransactionCount;
    }

    public Integer getSuccessTransactionCount() {
        return successTransactionCount;
    }

    public void setSuccessTransactionCount(Integer successTransactionCount) {
        this.successTransactionCount = successTransactionCount;
    }

    public Integer getFailedTransactionCount() {
        return failedTransactionCount;
    }

    public void setFailedTransactionCount(Integer failedTransactionCount) {
        this.failedTransactionCount = failedTransactionCount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalFeeAmount() {
        return totalFeeAmount;
    }

    public void setTotalFeeAmount(BigDecimal totalFeeAmount) {
        this.totalFeeAmount = totalFeeAmount;
    }

    public BigDecimal getNetSettlementAmount() {
        return netSettlementAmount;
    }

    public void setNetSettlementAmount(BigDecimal netSettlementAmount) {
        this.netSettlementAmount = netSettlementAmount;
    }

    public BigDecimal getAppliedExchangeRate() {
        return appliedExchangeRate;
    }

    public void setAppliedExchangeRate(BigDecimal appliedExchangeRate) {
        this.appliedExchangeRate = appliedExchangeRate;
    }

    public long getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(long createdTime) {
        this.createdTime = createdTime;
    }

    public long getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(long executionTime) {
        this.executionTime = executionTime;
    }

    public long getCompletedTime() {
        return completedTime;
    }

    public void setCompletedTime(long completedTime) {
        this.completedTime = completedTime;
    }

    public String getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(String settlementDate) {
        this.settlementDate = settlementDate;
    }

    public String getCutOffTime() {
        return cutOffTime;
    }

    public void setCutOffTime(String cutOffTime) {
        this.cutOffTime = cutOffTime;
    }

    public List<String> getTransactionIds() {
        return transactionIds;
    }

    public void setTransactionIds(List<String> transactionIds) {
        this.transactionIds = transactionIds;
    }

    public String getPreviousBatchId() {
        return previousBatchId;
    }

    public void setPreviousBatchId(String previousBatchId) {
        this.previousBatchId = previousBatchId;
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
