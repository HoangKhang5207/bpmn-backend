package com.project.sep490.repository.workflow;

import com.project.sep490.model.entity.workflow.WorkflowEle;
import com.project.sep490.repository.BaseRepository;
import java.util.Optional;

public interface WorkflowEleRepository extends BaseRepository<WorkflowEle, Long> {
  Optional<WorkflowEle> findByWorkflowId(Long workflowId);
}
