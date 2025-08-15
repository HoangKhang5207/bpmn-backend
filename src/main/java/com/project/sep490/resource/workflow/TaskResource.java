package com.project.sep490.resource.workflow;

import static com.project.sep490.constant.MessageCode.CommonMessage.SUCCESS_CREATE_DATA;
import static com.project.sep490.constant.MessageCode.CommonMessage.SUCCESS_GET_DATA;

import com.project.sep490.exception.ResourceNotFoundException;
import com.project.sep490.model.dto.BaseResponseDto;
import com.project.sep490.model.dto.task.request.ProcessTRequest;
import com.project.sep490.model.dto.task.response.ProcessTResponse;
import com.project.sep490.model.dto.task.response.TaskInfoResponse;
import com.project.sep490.resource.BaseResource;
import com.project.sep490.service.task.WTaskService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/task")
@AllArgsConstructor
public class TaskResource extends BaseResource {
  private final WTaskService taskService;

  @GetMapping("/{document_id}")
  public ResponseEntity<BaseResponseDto> getTaskInfo(@PathVariable("document_id") Long documentId) {
    try {
      TaskInfoResponse response = taskService.getTaskInfo(documentId);
      return success(response, SUCCESS_GET_DATA);
    } catch (ResourceNotFoundException e) {
      return notFound(e.getMessage());
    } catch (IllegalArgumentException e) {
      return badRequest(e.getMessage());
    } catch (Exception e) {
      return internalServerError("Error fetching task info: " + e.getMessage());
    }
  }

  @PostMapping("/{document_id}/process")
  @Transactional
  public ResponseEntity<BaseResponseDto> processTask(
      @PathVariable("document_id") Long documentId, @RequestBody ProcessTRequest request) {
    try {
      ProcessTResponse response = taskService.processTask(documentId, request);
      return success(response, SUCCESS_CREATE_DATA);
    } catch (ResourceNotFoundException e) {
      return notFound(e.getMessage());
    } catch (IllegalArgumentException e) {
      return badRequest(e.getMessage());
    } catch (Exception e) {
      return internalServerError("Error processing task: " + e.getMessage());
    }
  }
}
