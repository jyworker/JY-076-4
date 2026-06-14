package com.iyzipay.model.crossborder;

public enum BatchStatus {
    CREATED,
    VALIDATING,
    PROCESSING,
    EXECUTING,
    COMPLETED,
    PARTIAL_COMPLETED,
    FAILED,
    CANCELLED,
    RECONCILING
}
