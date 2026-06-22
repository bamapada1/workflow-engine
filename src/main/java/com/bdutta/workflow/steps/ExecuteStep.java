package com.bdutta.workflow.steps;

import com.bdutta.workflow.*;

public class PaymentStep
        implements WorkflowStep {

    @Override
    public String getName() {
        return "EXECUTE";
    }

    @Override
    public StepResult execute(
            WorkflowContext context) {

        System.out.println(
                "Execute Processed");

        return StepResult.end();
    }
}