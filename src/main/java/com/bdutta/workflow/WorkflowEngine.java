package com.bdutta.workflow;

public class WorkflowEngine {

    public WorkflowExecutionState execute(
            Workflow workflow,
            WorkflowContext context) {

        WorkflowExecutionState state =
                new WorkflowExecutionState("WF-1001");

        workflow.getSteps()
                .keySet()
                .forEach(state::registerStep);

        String currentStep =
                workflow.getStartStep();

        while (currentStep != null) {

            WorkflowStep step =
                    workflow.getStep(currentStep);

            if (step == null) {
                throw new IllegalStateException(
                        "Step not found: " + currentStep);
            }

            state.setCurrentStep(currentStep);

            StepExecution execution =
                    state.getStep(currentStep);

            execution.markRunning();

            System.out.println(
                    "Executing Step : " + currentStep);

            StepResult result =
                    step.execute(context);

            if (!result.isSuccess()) {

                execution.markFailed();

                System.out.println(
                        "Workflow Failed");

                return state;
            }

            execution.markCompleted();

            currentStep =
                    result.getNextStep();
        }

        System.out.println(
                "Workflow Completed Successfully");

        return state;
    }
}