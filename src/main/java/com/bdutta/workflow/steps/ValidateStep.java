package com.bdutta.workflow.steps;

import com.bdutta.workflow.*;

public class ValidateStep implements WorkflowStep {

    @Override
    public String getName() {
        return "VALIDATE";
    }

    @Override
    public StepResult execute(WorkflowContext context) {

        String contractId = context.get("contractId", String.class);

        if (contractId == null || "".equals(contractId.trim()) {
            return StepResult.fail();
        }

        return StepResult.next("APPROVE");
    }
}