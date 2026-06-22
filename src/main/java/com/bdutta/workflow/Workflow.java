package com.bdutta.workflow;

import java.util.LinkedHashMap;
import java.util.Map;

public class Workflow {

	private final String workflowId;
    private final String startStep;

    private final Map<String, WorkflowStep> steps =
            new LinkedHashMap<>();

    public Workflow(String workflowId. String startStep) {
		this.workflowId = workflowId;
        this.startStep = startStep;
    }

	public String getWorkflowId() {
        return workflowId;
    }
	
    public void addStep(WorkflowStep step) {
        steps.put(step.getName(), step);
    }

    public WorkflowStep getStep(String name) {
        return steps.get(name);
    }

    public String getStartStep() {
        return startStep;
    }

    public Map<String, WorkflowStep> getSteps() {
        return steps;
    }
}