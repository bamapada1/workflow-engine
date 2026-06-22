package com.bdutta.workflow;

import java.time.Instant;

public class StepExecution {

    private final String stepName;

    private StepStatus status;

    private Instant startTime;

    private Instant endTime;

    public StepExecution(String stepName) {
        this.stepName = stepName;
        this.status = StepStatus.PENDING;
    }

    public void markRunning() {
        status = StepStatus.RUNNING;
        startTime = Instant.now();
    }

    public void markCompleted() {
        status = StepStatus.COMPLETED;
        endTime = Instant.now();
    }

    public void markFailed() {
        status = StepStatus.FAILED;
        endTime = Instant.now();
    }

    public String getStepName() {
        return stepName;
    }

    public StepStatus getStatus() {
        return status;
    }

    public Instant getStartTime() {
        return startTime;
    }

    public Instant getEndTime() {
        return endTime;
    }
}