package com.bdutta.workflow;

public interface WorkflowStep {

    String getName();

    StepResult execute(WorkflowContext context);
}