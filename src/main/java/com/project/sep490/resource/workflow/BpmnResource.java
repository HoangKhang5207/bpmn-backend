package com.project.sep490.resource.workflow;

import static com.project.sep490.constant.MessageCode.CommonMessage.*;

import com.project.sep490.model.dto.BaseResponseDto;
import com.project.sep490.model.dto.bpmn.BpmnUploadDTO;
import com.project.sep490.model.dto.bpmn.BpmnUploadHistoryDTO;
import com.project.sep490.model.dto.bpmn.VersionInfoDTO;
import com.project.sep490.model.dto.bpmn.request.SaveBRequest;
import com.project.sep490.resource.BaseResource;
import com.project.sep490.service.bpmn.BpmnService;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/api/bpmn")
@AllArgsConstructor
@Slf4j
public class BpmnResource extends BaseResource {
  private final BpmnService bpmnService;

  @GetMapping("/{organization_id}")
  public ResponseEntity<BaseResponseDto> getBpmnList(
      @PathVariable("organization_id") Long organizationId) {
    log.info("[getBpmnList] Input: organizationId={}", organizationId);
    try {
      List<BpmnUploadDTO> bpmnUploadDtos = bpmnService.getBpmnList(organizationId);
      log.info("[getBpmnList] Success, result size={}", bpmnUploadDtos.size());
      return success(bpmnUploadDtos, SUCCESS_GET_DATA);
    } catch (Exception e) {
      log.error("[getBpmnList] Error: {}", e.getMessage(), e);
      return internalServerError("System error: " + e.getMessage());
    }
  }

  @GetMapping("/{organization_id}/{bpmn_upload_id}")
  public ResponseEntity<BaseResponseDto> getBpmnInfo(
      @PathVariable("bpmn_upload_id") Long bpmnUploadId, @RequestParam int version) {
    log.info("[getBpmnInfo] Input: bpmnUploadId={}, version={}", bpmnUploadId, version);
    try {
      BpmnUploadHistoryDTO bpmnUploadHistoryDto = bpmnService.getBpmnInfo(bpmnUploadId, version);
      log.info(
          "[getBpmnInfo] Success, result {}", bpmnUploadHistoryDto != null ? "found" : "not found");
      return success(bpmnUploadHistoryDto, SUCCESS_GET_DATA);
    } catch (Exception e) {
      log.error("[getBpmnInfo] Error: {}", e.getMessage(), e);
      return internalServerError("System error: " + e.getMessage());
    }
  }

  @GetMapping("/{organization_id}/published")
  public ResponseEntity<BaseResponseDto> getPublishedBpmnList(
      @PathVariable("organization_id") Long organizationId) {
    log.info("[getBpmnInfo] Input: organizationId={}", organizationId);
    try {
      List<BpmnUploadDTO> bpmnUploadDtos = bpmnService.getPublishedBpmnList(organizationId);
      log.info("[getBpmnInfo] Success, result {}", bpmnUploadDtos != null ? "found" : "not found");
      return success(bpmnUploadDtos, SUCCESS_GET_DATA);
    } catch (Exception e) {
      log.error("[getBpmnInfo] Error: {}", e.getMessage(), e);
      return internalServerError("System error: " + e.getMessage());
    }
  }

  @GetMapping("/{organization_id}/{bpmn_upload_id}/versions")
  public ResponseEntity<BaseResponseDto> getVersionInfo(
      @PathVariable("bpmn_upload_id") Long bpmnUploadId) {
    log.info("[getVersionInfo] Input: bpmnUploadId={}", bpmnUploadId);
    try {
      List<VersionInfoDTO> versionInfo = bpmnService.getVersionInfo(bpmnUploadId);
      log.info("[getVersionInfo] Success, result {}", versionInfo != null ? "found" : "not found");
      return success(versionInfo, SUCCESS_GET_DATA);
    } catch (Exception e) {
      log.error("[getVersionInfo] Error: {}", e.getMessage(), e);
      return internalServerError("System error: " + e.getMessage());
    }
  }

  @PostMapping("/{organization_id}/save")
  @Transactional
  public ResponseEntity<BaseResponseDto> saveBpmn(
      @ModelAttribute SaveBRequest saveBRequest,
      @PathVariable("organization_id") Long organizationId) {
    try {
      if (saveBRequest.getFile() == null
          || saveBRequest.getFile().isEmpty()
          || saveBRequest.getSvgFile() == null
          || saveBRequest.getSvgFile().isEmpty()) {
        String msg = "BPMN file/svgFile must not be empty";
        log.warn("[saveBpmn] {}", msg);
        return badRequest("The request could not be completed");
      }
      log.info(
          "[saveBpmn] Input: bpmnFileId={}, file={}, svgFile={}",
          saveBRequest.getBpmnUploadId(),
          saveBRequest.getFile().getOriginalFilename(),
          saveBRequest.getSvgFile().getOriginalFilename());

      BpmnUploadDTO bpmnUploadDto = bpmnService.saveBpmnUpload(saveBRequest, organizationId);
      return success(bpmnUploadDto, SUCCESS_UPDATE_DATA);
    } catch (IllegalArgumentException e) {
      log.error("[saveBpmn] Business error: {}", e.getMessage(), e);
      return badRequest("Business error: " + e.getMessage());
    } catch (Exception e) {
      log.error("[saveBpmn] System error: {}", e.getMessage(), e);
      return internalServerError("System error: " + e.getMessage());
    }
  }

  @DeleteMapping("/{organization_id}/{bpmn_upload_id}")
  @Transactional
  public ResponseEntity<BaseResponseDto> deleteBpmn(
      @PathVariable("bpmn_upload_id") Long bpmnUploadId) {
    try {
      bpmnService.deleteBpmn(bpmnUploadId);
      log.info("[deleteBpmn] Deleted BPMN with id={}", bpmnUploadId);
      return success(SUCCESS_DELETE_DATA);
    } catch (IllegalArgumentException e) {
      log.error("[deleteBpmn] Business error: {}", e.getMessage(), e);
      return badRequest("Business error: " + e.getMessage());
    } catch (Exception e) {
      log.error("[deleteBpmn] System error: {}", e.getMessage(), e);
      return internalServerError("System error: " + e.getMessage());
    }
  }
}
