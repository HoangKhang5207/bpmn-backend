package com.project.sep490.service.task;

import com.project.sep490.model.dto.task.request.ProcessTRequest;
import com.project.sep490.model.dto.task.response.ProcessTResponse;
import com.project.sep490.model.dto.task.response.TaskInfoResponse;
import org.camunda.bpm.engine.task.Task;

public interface WTaskService {
  TaskInfoResponse getTaskInfo(Long documentId);

  Task createTask(String instanceId, String condition, Long createUser, Long processUser);

  ProcessTResponse processTask(Long documentId, ProcessTRequest request);
}
