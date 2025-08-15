package com.project.sep490.repository.bpmn;

import com.project.sep490.model.entity.bpmn.BpmnUpload;
import com.project.sep490.repository.BaseRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface BpmnUploadRepository extends BaseRepository<BpmnUpload, Long> {
    List<BpmnUpload> findByOrganizationIdAndDeletedFalse(Long organizationId);
    
    List<BpmnUpload> findByOrganizationIdAndIsPublishedTrueAndDeletedFalse(Long organizationId);
}
