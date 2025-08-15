package com.project.sep490.repository.workflow;

import com.project.sep490.model.entity.workflow.WorkflowSteps;
import com.project.sep490.repository.BaseRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkflowStepsRepository extends BaseRepository<WorkflowSteps, Long> {
  List<WorkflowSteps> findByProcessKeyAndWorkflowIdAndTaskKey(String processKey, Long workflowId, String taskKey);

  List<WorkflowSteps> findByProcessKeyAndWorkflowIdAndTaskKeyIn(String processKey, Long workflowId, List<String> taskKey);

  List<WorkflowSteps> findByWorkflowIdAndTaskKeyIn(Long workflowId, List<String> nextKeys);

  WorkflowSteps findByTaskKeyAndCondition(String taskKey, String condition);
}
