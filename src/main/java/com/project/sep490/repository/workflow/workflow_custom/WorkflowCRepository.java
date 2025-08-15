package com.project.sep490.repository.workflow.workflow_custom;

import com.project.sep490.model.dto.workflow.AssignedWorkflow;
import com.project.sep490.model.entity.workflow.Workflow;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkflowCRepository {
    List<Workflow> getAssignedWorkflows(String role, Long departmentId);

    List<AssignedWorkflow> getAssignedWorkflow(Long workflowId);
}
