package com.project.sep490.service.mapper.bpmn;

import com.project.sep490.helper.AzureSasTokenMapperHelper;
import com.project.sep490.model.dto.bpmn.BpmnUploadHistoryDTO;
import com.project.sep490.model.dto.bpmn.VersionInfoDTO;
import com.project.sep490.model.entity.bpmn.BpmnUploadHistory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    uses = AzureSasTokenMapperHelper.class)
public interface BpmnUploadHistoryMapper {
  @Mapping(source = "path", target = "path", qualifiedByName = "generateSASToken")
  @Mapping(source = "pathSvg", target = "pathSvg", qualifiedByName = "generateSASToken")
  BpmnUploadHistoryDTO toDto(BpmnUploadHistory bpmnUploadHistory);

  VersionInfoDTO toVersionInfo(BpmnUploadHistory bpmnUploadHistory);

  BpmnUploadHistory toEntity(BpmnUploadHistoryDTO bpmnUploadHistoryDto);
}
