package com.bdutta.workflow;

import java.util.LinkedHashMap;
import java.util.Map;

public class WorkflowExecutionState {

    private final String workflowId;

    private String currentStep;

    private final Map<String, StepExecution> stepExecutions =
            new LinkedHashMap<>();

    public WorkflowExecutionState(String workflowId) {
        this.workflowId = workflowId;
    }

    public void registerStep(String stepName) {
        stepExecutions.put(stepName,
                new StepExecution(stepName));
    }

    public StepExecution getStep(String stepName) {
        return stepExecutions.get(stepName);
    }

    public String getWorkflowId() {
        return workflowId;
    }

    public String getCurrentStep() {
        return currentStep;
    }

    public void setCurrentStep(String currentStep) {
        this.currentStep = currentStep;
    }

    public Map<String, StepExecution> getStepExecutions() {
        return stepExecutions;
    }
}