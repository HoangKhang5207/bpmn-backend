package com.project.sep490.model.entity.workflow;

import com.project.sep490.enums.document.DocumentType;
import com.project.sep490.model.entity.BaseEntity;
import com.project.sep490.model.entity.bpmn.BpmnUpload;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "workflow")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Workflow extends BaseEntity {
  @Column(name = "version")
  private int version = 0;

  @Column(name = "document_type")
  private DocumentType documentType;

  @Column(name = "name")
  private String name;

  @Column(name = "description")
  private String description;

  @Column(name = "started_role")
  private String startedRole;

  @Column(name = "organization_id")
  private Long organizationId;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "bpmn_upload_id")
  private BpmnUpload bpmnUpload;

  @OneToOne(mappedBy = "workflow")
  private WorkflowEle workflowEle;

  @OneToMany(mappedBy = "workflow") private List<WorkflowSteps> workflowSteps;

  @OneToMany(mappedBy = "workflow", fetch = FetchType.LAZY)
  private List<WorkflowDept> workflowDepts = new ArrayList<>();
}
