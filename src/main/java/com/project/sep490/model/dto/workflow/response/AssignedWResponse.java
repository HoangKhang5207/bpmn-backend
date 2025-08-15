package com.project.sep490.model.dto.workflow.response;

import com.project.sep490.model.dto.bpmn.BpmnUploadDTO;
import com.project.sep490.model.dto.workflow.WorkflowEleDTO;
import com.project.sep490.model.dto.workflow.WorkflowStepsDTO;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignedWResponse {
  private Long id;

  private String name;

  private BpmnUploadDTO bpmnUploadDto;

  private WorkflowEleDTO workflowEleDto;

  private List<WorkflowStepsDTO> workflowStepDtos;
}
