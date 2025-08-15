package com.project.sep490.service.mapper.workflow;

import com.project.sep490.model.dto.workflow.WorkflowStepsDTO;
import com.project.sep490.model.entity.workflow.WorkflowSteps;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface WorkflowStepsMapper {
    WorkflowStepsDTO toDto(WorkflowSteps workflowSteps);

    WorkflowSteps toEntity(WorkflowStepsDTO workflowStepsDto);

    List<WorkflowStepsDTO> toDtos(List<WorkflowSteps> workflowSteps);
}
