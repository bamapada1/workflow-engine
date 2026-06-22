package com.bdutta.workflow;

public class StepResult {

    private final boolean success;
    private final String nextStep;

    public StepResult(boolean success, String nextStep) {
        this.success = success;
        this.nextStep = nextStep;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getNextStep() {
        return nextStep;
    }

    public static StepResult next(String step) {
        return new StepResult(true, step);
    }

    public static StepResult end() {
        return new StepResult(true, null);
    }

    public static StepResult fail() {
        return new StepResult(false, null);
    }
}