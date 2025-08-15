package com.project.sep490.service.workflow;

import com.project.sep490.model.dto.workflow.WorkflowStepsDTO;
import com.project.sep490.model.entity.workflow.WorkflowSteps;
import java.util.List;

public interface WorkflowStepsService {
  List<WorkflowStepsDTO> getWorkflowStepsDtos(
      List<WorkflowStepsDTO> currentWStepDtos, List<WorkflowSteps> nextWSteps);
} 