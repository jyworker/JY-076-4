package com.iyzipay.model.crossborder;

import com.iyzipay.HashValidator;
import com.iyzipay.IyzipayResource;
import com.iyzipay.ResponseSignatureGenerator;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class ChannelFeeSplit extends IyzipayResource implements ResponseSignatureGenerator {

    private String splitId;
    private String settlementBatchId;
    private String transactionId;
    private ChannelType channelType;
    private String channelCode;
    private BigDecimal totalAmount;
    private String amountCurrency;
    private BigDecimal channelFeeAmount;
    private BigDecimal channelFeeRate;
    private BigDecimal platformFeeAmount;
    private BigDecimal platformFeeRate;
    private BigDecimal merchantNetAmount;
    private List<FeeDetail> feeDetails;
    private String convertedCurrency;
    private BigDecimal convertedAmount;
    private BigDecimal exchangeRateApplied;
    private long splitTime;
    private String signature;

    public boolean verifySignature(String secretKey) {
        String calculated = generateSignature(secretKey,
                Arrays.asList(getSplitId(), getTransactionId(), getChannelType(),
                        getTotalAmount(), getChannelFeeAmount(), getMerchantNetAmount()));
        return HashValidator.hashValid(getSignature(), calculated);
    }

    public static class FeeDetail {
        private String feeCode;
        private String feeName;
        private BigDecimal feeAmount;
        private String feeCurrency;
        private BigDecimal feeRate;
        private String feeBearer;

        public String getFeeCode() {
            return feeCode;
        }

        public void setFeeCode(String feeCode) {
            this.feeCode = feeCode;
        }

        public String getFeeName() {
            return feeName;
        }

        public void setFeeName(String feeName) {
            this.feeName = feeName;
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

        public BigDecimal getFeeRate() {
            return feeRate;
        }

        public void setFeeRate(BigDecimal feeRate) {
            this.feeRate = feeRate;
        }

        public String getFeeBearer() {
            return feeBearer;
        }

        public void setFeeBearer(String feeBearer) {
            this.feeBearer = feeBearer;
        }

        @Override
        public String toString() {
            return ToStringBuilder.reflectionToString(this, ToStringStyle.MULTI_LINE_STYLE);
        }
    }

    public String getSplitId() {
        return splitId;
    }

    public void setSplitId(String splitId) {
        this.splitId = splitId;
    }

    public String getSettlementBatchId() {
        return settlementBatchId;
    }

    public void setSettlementBatchId(String settlementBatchId) {
        this.settlementBatchId = settlementBatchId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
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

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getAmountCurrency() {
        return amountCurrency;
    }

    public void setAmountCurrency(String amountCurrency) {
        this.amountCurrency = amountCurrency;
    }

    public BigDecimal getChannelFeeAmount() {
        return channelFeeAmount;
    }

    public void setChannelFeeAmount(BigDecimal channelFeeAmount) {
        this.channelFeeAmount = channelFeeAmount;
    }

    public BigDecimal getChannelFeeRate() {
        return channelFeeRate;
    }

    public void setChannelFeeRate(BigDecimal channelFeeRate) {
        this.channelFeeRate = channelFeeRate;
    }

    public BigDecimal getPlatformFeeAmount() {
        return platformFeeAmount;
    }

    public void setPlatformFeeAmount(BigDecimal platformFeeAmount) {
        this.platformFeeAmount = platformFeeAmount;
    }

    public BigDecimal getPlatformFeeRate() {
        return platformFeeRate;
    }

    public void setPlatformFeeRate(BigDecimal platformFeeRate) {
        this.platformFeeRate = platformFeeRate;
    }

    public BigDecimal getMerchantNetAmount() {
        return merchantNetAmount;
    }

    public void setMerchantNetAmount(BigDecimal merchantNetAmount) {
        this.merchantNetAmount = merchantNetAmount;
    }

    public List<FeeDetail> getFeeDetails() {
        return feeDetails;
    }

    public void setFeeDetails(List<FeeDetail> feeDetails) {
        this.feeDetails = feeDetails;
    }

    public String getConvertedCurrency() {
        return convertedCurrency;
    }

    public void setConvertedCurrency(String convertedCurrency) {
        this.convertedCurrency = convertedCurrency;
    }

    public BigDecimal getConvertedAmount() {
        return convertedAmount;
    }

    public void setConvertedAmount(BigDecimal convertedAmount) {
        this.convertedAmount = convertedAmount;
    }

    public BigDecimal getExchangeRateApplied() {
        return exchangeRateApplied;
    }

    public void setExchangeRateApplied(BigDecimal exchangeRateApplied) {
        this.exchangeRateApplied = exchangeRateApplied;
    }

    public long getSplitTime() {
        return splitTime;
    }

    public void setSplitTime(long splitTime) {
        this.splitTime = splitTime;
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
