package com.bdutta.workflow.steps;

import com.bdutta.workflow.*;

public class ApproveStep
        implements WorkflowStep {

    @Override
    public String getName() {
        return "APPROVE";
    }

    @Override
    public StepResult execute(
            WorkflowContext context) {

        return StepResult.next("EXECUTE");
    }
}