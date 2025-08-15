package com.project.sep490.service.mapper.workflow;

import com.project.sep490.enums.document.DocumentType;
import com.project.sep490.model.dto.workflow.WorkflowDTO;
import com.project.sep490.model.entity.workflow.Workflow;
import com.project.sep490.model.entity.workflow.WorkflowDept;
import com.project.sep490.service.mapper.bpmn.BpmnUploadMapper;
import java.util.List;
import java.util.stream.Collectors;
import org.mapstruct.*;
import org.mapstruct.MappingConstants;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    uses = {WorkflowEleMapper.class, BpmnUploadMapper.class})
public interface WorkflowMapper {
  @Named("mapCodeToDocumentType")
  static DocumentType mapCodeToDocumentType(String code) {
    return DocumentType.fromCode(code);
  }

  @Named("mapDocumentTypeToCode")
  static String mapDocumentTypeToCode(DocumentType type) {
    return type != null ? type.getCode() : null;
  }

  @Named("mapDeptListToIds")
  static List<Long> mapDeptListToIds(List<WorkflowDept> workflowDepts) {
    if (workflowDepts == null) return null;
    return workflowDepts.stream().map(WorkflowDept::getDepartmentId).collect(Collectors.toList());
  }

  @Mapping(source = "bpmnUpload.id", target = "bpmnUploadId")
  @Mapping(source = "bpmnUpload", target = "bpmnUploadDto")
  @Mapping(
      source = "documentType",
      target = "documentType",
      qualifiedByName = "mapDocumentTypeToCode")
  @Mapping(source = "workflowDepts", target = "departmentIds", qualifiedByName = "mapDeptListToIds")
  @Mapping(source = "workflowEle", target = "workflowEleDto")
  WorkflowDTO toDto(Workflow workflow);

  @Mapping(source = "bpmnUploadId", target = "bpmnUpload.id")
  @Mapping(
      source = "documentType",
      target = "documentType",
      qualifiedByName = "mapCodeToDocumentType")
  Workflow toEntity(WorkflowDTO dto);

  List<WorkflowDTO> toDtos(List<Workflow> workflows);
}
