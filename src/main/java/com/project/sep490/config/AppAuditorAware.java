package com.project.sep490.config;

import com.project.sep490.security.SecurityUtil;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

@Component
public class AppAuditorAware implements AuditorAware<String> {

  private static final Logger logger = LoggerFactory.getLogger(AppAuditorAware.class);

  @Autowired private SecurityUtil securityUtil;

  @Override
  public Optional<String> getCurrentAuditor() {
    try {
      // Sử dụng method utility để lấy fullName từ current request
      String fullName = securityUtil.getCurrentFullName();
      if (fullName != null && !fullName.isEmpty()) {
        logger.debug("Using fullName as auditor: {}", fullName);
        return Optional.of(fullName);
      }
    } catch (Exception e) {
      logger.error("Error getting current auditor: {}", e.getMessage(), e);
    }

    // Fallback to current user login
    Optional<String> fallback = SecurityUtil.getCurrentUserLoginOptional();
    if (fallback.isPresent()) {
      logger.debug("Using fallback auditor: {}", fallback.get());
    } else {
      logger.warn("No auditor found, using empty");
    }
    return fallback;
  }
}
