package com.project.sep490.repository.workflow;

import com.project.sep490.model.entity.workflow.Workflow;
import com.project.sep490.repository.BaseRepository;
import com.project.sep490.repository.workflow.workflow_custom.WorkflowCRepository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkflowRepository extends BaseRepository<Workflow, Long>, WorkflowCRepository {
  @Query("""
    SELECT DISTINCT w FROM Workflow w
        LEFT JOIN FETCH w.bpmnUpload
        LEFT JOIN FETCH w.workflowEle
        LEFT JOIN FETCH w.workflowDepts
        WHERE w.bpmnUpload.organizationId = :organizationId
  """)
  List<Workflow> findByOrganizationId(Long organizationId);

  @Query("SELECT w FROM Workflow w JOIN FETCH w.bpmnUpload bu WHERE w.id = :workflowId")
  Workflow findByWorkflowId(Long workflowId);
}
