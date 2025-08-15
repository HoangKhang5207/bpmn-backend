package com.project.sep490.repository.bpmn;

import com.project.sep490.model.entity.bpmn.BpmnUploadHistory;
import com.project.sep490.repository.BaseRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public interface BpmnUploadHistoryRepository extends BaseRepository<BpmnUploadHistory, Long> {
  Optional<BpmnUploadHistory> findByBpmnUploadIdAndVersion(Long bpmnUploadId, int version);

  Optional<BpmnUploadHistory> findTopByBpmnUploadIdOrderByVersionDesc(Long bpmnUploadId);

  List<BpmnUploadHistory> findByBpmnUploadId(Long bpmnUploadId);
}
