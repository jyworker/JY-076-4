package com.iyzipay.request.crossborder;

import com.iyzipay.Request;
import com.iyzipay.ToStringRequestBuilder;
import com.iyzipay.model.crossborder.ChannelType;

import java.math.BigDecimal;

public class CalculateChannelFeeRequest extends Request {

    private ChannelType channelType;
    private String channelCode;
    private String fromCurrency;
    private String toCurrency;
    private BigDecimal amount;
    private String rateLockId;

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

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getRateLockId() {
        return rateLockId;
    }

    public void setRateLockId(String rateLockId) {
        this.rateLockId = rateLockId;
    }

    @Override
    public String toString() {
        return new ToStringRequestBuilder(this)
                .appendSuper(super.toString())
                .append("channelType", channelType)
                .append("channelCode", channelCode)
                .append("fromCurrency", fromCurrency)
                .append("toCurrency", toCurrency)
                .append("amount", amount)
                .append("rateLockId", rateLockId)
                .toString();
    }
}
