package com.project.sep490.service.mapper.bpmn;

import com.project.sep490.helper.AzureSasTokenMapperHelper;
import com.project.sep490.model.dto.bpmn.BpmnUploadDTO;
import com.project.sep490.model.entity.bpmn.BpmnUpload;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    uses = AzureSasTokenMapperHelper.class)
public interface BpmnUploadMapper {

  @Mapping(source = "path", target = "path", qualifiedByName = "generateSASToken")
  @Mapping(source = "pathSvg", target = "pathSvg", qualifiedByName = "generateSASToken")
  BpmnUploadDTO toDto(BpmnUpload bpmnUpload);

  BpmnUpload toEntity(BpmnUploadDTO bpmnUploadDto);

  List<BpmnUploadDTO> toDtos(List<BpmnUpload> bpmnUploads);
}
