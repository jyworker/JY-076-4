package com.iyzipay.request.crossborder;

import com.iyzipay.Request;
import com.iyzipay.ToStringRequestBuilder;

public class RetrieveChannelFeeSplitRequest extends Request {

    private String splitId;
    private String settlementBatchId;
    private String transactionId;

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

    @Override
    public String toString() {
        return new ToStringRequestBuilder(this)
                .appendSuper(super.toString())
                .append("splitId", splitId)
                .append("settlementBatchId", settlementBatchId)
                .append("transactionId", transactionId)
                .toString();
    }
}
