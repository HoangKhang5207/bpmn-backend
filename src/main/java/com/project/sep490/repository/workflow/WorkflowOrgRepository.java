package com.project.sep490.repository.workflow;

import com.project.sep490.model.entity.workflow.WorkflowDept;
import com.project.sep490.repository.BaseRepository;
import java.util.List;

public interface WorkflowOrgRepository extends BaseRepository<WorkflowDept, Long> {
    List<WorkflowDept> findByWorkflowId(Long workflowId);
}
