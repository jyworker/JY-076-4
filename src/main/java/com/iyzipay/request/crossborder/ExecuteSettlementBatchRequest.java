package com.iyzipay.request.crossborder;

import com.iyzipay.Request;
import com.iyzipay.ToStringRequestBuilder;

public class ExecuteSettlementBatchRequest extends Request {

    private String batchId;
    private String rateLockId;
    private String description;

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public String getRateLockId() {
        return rateLockId;
    }

    public void setRateLockId(String rateLockId) {
        this.rateLockId = rateLockId;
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
                .append("batchId", batchId)
                .append("rateLockId", rateLockId)
                .append("description", description)
                .toString();
    }
}
