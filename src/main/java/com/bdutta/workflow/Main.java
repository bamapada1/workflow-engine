package com.bdutta.workflow;

import com.bdutta.workflow.steps.*;

public class Main {

    public static void main(String[] args) {

        Workflow workflow = new Workflow("contract-review", "VALIDATE");

        workflow.addStep(new ValidateStep());

        workflow.addStep(new ApproveStep());

        workflow.addStep(new ExecuteStep());

        WorkflowContext context = new WorkflowContext();

        WorkflowEngine engine = new WorkflowEngine();

        WorkflowExecutionState state = engine.execute(workflow, context);

        System.out.println();
        System.out.println(
                "===== EXECUTION REPORT =====");

        state.getStepExecutions()
                .values()
                .forEach(step ->
                        System.out.println(
                                step.getStepName()
                                        + " -> "
                                        + step.getStatus()));
    }
}