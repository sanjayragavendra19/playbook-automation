package com.sentinelcore.playbook.enums;

/**
 * Represents the overall lifecycle status of a {@link com.sentinelcore.playbook.entity.PlaybookExecution}.
 */
public enum ExecutionStatus {
    PENDING,
    RUNNING,
    COMPLETED,
    FAILED,
    PARTIALLY_COMPLETED
}
