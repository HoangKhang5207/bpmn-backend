package com.project.sep490.model.entity.bpmn;

import com.project.sep490.model.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "bpmn_upload")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BpmnUpload extends BaseEntity {
  @Column(name = "name")
  private String name;

  @Column(name = "version")
  private int version;

  @Column(name = "process_key")
  private String processKey;

  @Column(name = "path")
  private String path;

  @Column(name = "path_svg")
  private String pathSvg;

  @Column(name = "is_published")
  private Boolean isPublished  = false;

  @Column(name = "is_deployed")
  private Boolean isDeployed = false;

  @Column(name = "organization_id")
  private Long organizationId;
}
