package com.project.sep490.model.dto.workflow;

import com.project.sep490.model.entity.bpmn.BpmnUpload;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignedWorkflow {
  private Long id;

  private String name;

  private String categoryIds;

  private String urgency;

  private String security;

  private BpmnUpload bpmnUpload;

  private WorkflowStepsDTO workflowStepsDto;
}
