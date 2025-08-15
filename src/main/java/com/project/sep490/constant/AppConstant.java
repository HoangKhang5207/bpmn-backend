package com.project.sep490.constant;

import com.project.sep490.model.entity.AbstractAuditingEntity_;
import java.time.ZoneOffset;

public class AppConstant {
  public static final String SPRING_PROFILE_DEVELOPMENT = "dev";
  public static final String SPRING_PROFILE_PROD = "prod";

  public static final String USER_ROLE_PREFIX = "ROLE_";
  public static final String DEFAULT_PAGE = "1";
  public static final String DEFAULT_PAGE_SIZE = "30";
  public static final String DELIMITER_PARAM_VALUE = ",";
  public static final String KEYWORD_PARAM_NAME = "q";
  public static final String TIMEZONE_OFFSET_COOKIE = "timezone_offset";
  public static final ZoneOffset DEFAULT_CLIENT_ZONE_OFFSET = ZoneOffset.ofHours(7);
  public static final String CLIENT_DATE_FORMAT = "dd-MMM-yyyy";
  public static final String DEFAULT_SORT_FIELD = AbstractAuditingEntity_.LAST_MODIFIED_DATE;
}
