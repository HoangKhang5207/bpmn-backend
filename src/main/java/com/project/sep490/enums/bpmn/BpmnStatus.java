package com.project.sep490.enums.bpmn;

import lombok.Getter;

@Getter
public enum BpmnStatus {
  DRAFT("01", "Bản nháp"),
  PUBLISHED("02", "Bản chính thức"),
  DEPLOYED("03", "Đã triển khai");

  private final String code;
  private final String label;

  BpmnStatus(String code, String label) {
    this.code = code;
    this.label = label;
  }

  public static BpmnStatus fromCode(String code) {
    for (BpmnStatus type : values()) {
      if (type.code.equals(code)) {
        return type;
      }
    }
    throw new IllegalArgumentException("Invalid BpmnStatus code: " + code);
  }
}
