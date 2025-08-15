package com.project.sep490.model.dto.bpmn;

import com.project.sep490.model.dto.workflow.WorkflowDTO;
import com.project.sep490.model.dto.workflow.WorkflowStepsDTO;
import java.time.Instant;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BpmnUploadDTO {
  private Long id;

  private int version;

  private String processKey;

  private String name;

  private String path;

  private String pathSvg;

  private Boolean isPublished;

  private Boolean isDeployed;

  private Long organizationId;

  private String createdBy;

  private Instant createdDate;

  private String lastModifiedBy;

  private Instant lastModifiedDate;

  private List<WorkflowDTO> workflowDTOs;

  private List<WorkflowStepsDTO> workflowStepsDTOs;
}
