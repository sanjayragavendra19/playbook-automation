package com.sentinelcore.playbook.enums;

/**
 * Represents the execution status of an individual {@link com.sentinelcore.playbook.entity.ExecutionLog} step.
 */
public enum StepStatus {
    PENDING,
    RUNNING,
    SUCCESS,
    FAILED,
    SKIPPED,
    TIMED_OUT
}
