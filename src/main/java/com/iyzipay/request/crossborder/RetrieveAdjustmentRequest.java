package com.iyzipay.request.crossborder;

import com.iyzipay.Request;
import com.iyzipay.ToStringRequestBuilder;
import com.iyzipay.model.crossborder.AdjustmentStatus;
import com.iyzipay.model.crossborder.AdjustmentType;

public class RetrieveAdjustmentRequest extends Request {

    private String adjustmentId;
    private String batchId;
    private String transactionId;
    private AdjustmentType adjustmentType;
    private AdjustmentStatus status;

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

    @Override
    public String toString() {
        return new ToStringRequestBuilder(this)
                .appendSuper(super.toString())
                .append("adjustmentId", adjustmentId)
                .append("batchId", batchId)
                .append("transactionId", transactionId)
                .append("adjustmentType", adjustmentType)
                .append("status", status)
                .toString();
    }
}
