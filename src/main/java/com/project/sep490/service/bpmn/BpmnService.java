package com.project.sep490.service.bpmn;

import com.project.sep490.model.dto.bpmn.BpmnUploadDTO;
import com.project.sep490.model.dto.bpmn.BpmnUploadHistoryDTO;
import com.project.sep490.model.dto.bpmn.VersionInfoDTO;
import com.project.sep490.model.dto.bpmn.request.SaveBRequest;
import com.project.sep490.model.entity.bpmn.BpmnUpload;
import com.project.sep490.service.BaseService;
import java.util.List;

public interface BpmnService extends BaseService<BpmnUpload, Long> {
    List<BpmnUploadDTO> getBpmnList(Long organizationId);

    BpmnUploadHistoryDTO getBpmnInfo(Long bpmnUploadId, int version);

    List<BpmnUploadDTO> getPublishedBpmnList(Long organizationId);

    List<VersionInfoDTO> getVersionInfo(Long bpmnUploadId);

    BpmnUpload getBpmnUpload(Long id);

    BpmnUploadDTO saveBpmnUpload(SaveBRequest saveBRequest, Long organizationId);

    void deleteBpmn(Long bpmnUploadId);
}
