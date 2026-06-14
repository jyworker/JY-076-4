package com.iyzipay.request.crossborder;

import com.iyzipay.Request;
import com.iyzipay.ToStringRequestBuilder;
import com.iyzipay.model.crossborder.ExchangeRateSource;

public class RetrieveExchangeRateRequest extends Request {

    private String fromCurrency;
    private String toCurrency;
    private ExchangeRateSource source;
    private String rateDate;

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

    public ExchangeRateSource getSource() {
        return source;
    }

    public void setSource(ExchangeRateSource source) {
        this.source = source;
    }

    public String getRateDate() {
        return rateDate;
    }

    public void setRateDate(String rateDate) {
        this.rateDate = rateDate;
    }

    @Override
    public String toString() {
        return new ToStringRequestBuilder(this)
                .appendSuper(super.toString())
                .append("fromCurrency", fromCurrency)
                .append("toCurrency", toCurrency)
                .append("source", source)
                .append("rateDate", rateDate)
                .toString();
    }
}
