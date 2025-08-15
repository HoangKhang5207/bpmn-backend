package com.project.sep490.service.workflow;

import com.project.sep490.model.dto.task.response.ProcessTResponse;
import com.project.sep490.model.dto.workflow.WorkflowDTO;
import com.project.sep490.model.dto.workflow.WorkflowEleDTO;
import com.project.sep490.model.dto.workflow.WorkflowStepsDTO;
import com.project.sep490.model.dto.workflow.request.StartWRequest;
import com.project.sep490.model.dto.workflow.response.AssignedWResponse;
import com.project.sep490.model.entity.workflow.Workflow;
import com.project.sep490.model.entity.workflow.WorkflowSteps;
import com.project.sep490.service.BaseService;
import java.io.IOException;
import java.util.List;

public interface WorkflowService extends BaseService<Workflow, Long> {
  List<WorkflowDTO> getWorkflowList(Long organizationId);

  String deployProcess(WorkflowDTO workflowDto) throws IOException;

  void assignDept(Long workflowId, List<Long> departmentIds);

  void assignEle(Long workflowId, WorkflowEleDTO workflowEleDTO);

  ProcessTResponse startProcess(StartWRequest startWRequestDTO);

  List<WorkflowDTO> getAssignedWorkflows(Long departmentId, String role);

  AssignedWResponse getAssignedWorkflow(Long workflowId);

  public List<WorkflowStepsDTO> getWorkflowStepsDtos(
      List<WorkflowStepsDTO> currentWStepDtos, List<WorkflowSteps> nextWSteps);
}
