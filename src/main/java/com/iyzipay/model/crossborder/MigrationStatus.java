package com.iyzipay.model.crossborder;

public enum MigrationStatus {
    INIT,
    VALIDATING,
    MIGRATING,
    COMPLETED,
    FAILED,
    ROLLBACKING,
    ROLLBACKED,
    PARTIAL_ROLLBACK
}
