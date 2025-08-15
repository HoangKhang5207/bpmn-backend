package com.project.sep490.model.entity.workflow;

import com.project.sep490.model.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "workflow_org")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WorkflowDept extends BaseEntity {
  @Column(name = "department_id")
  private Long departmentId;

  @ManyToOne
  @JoinColumn(name = "workflow_id")
  private Workflow workflow;
}
