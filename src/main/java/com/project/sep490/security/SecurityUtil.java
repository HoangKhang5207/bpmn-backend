package com.project.sep490.security;

import com.project.sep490.exception.UnauthorizedException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Objects;
import java.util.Optional;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class SecurityUtil {

  @Value("${jwt.secret}")
  private String jwtSecret;

  @Value("${jwt.valid-issuer}")
  private String validIssuer;

  @Value("${jwt.valid-audience}")
  private String validAudience;

  public static Optional<String> getCurrentUserLoginOptional() {
    SecurityContext securityContext = SecurityContextHolder.getContext();
    Authentication authentication = securityContext.getAuthentication();
    return Objects.nonNull(authentication)
        ? Optional.of(authentication.getName())
        : Optional.empty();
  }

  public static String getCurrentUserLogin() {
    return getCurrentUserLoginOptional().orElseThrow(UnauthorizedException::new);
  }

  private SecretKey getSecretKey() {
    return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
  }

  /** Parse JWT token từ .NET và trả về claims */
  public Claims parseJwtToken(String token) {
    try {
      return Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token).getPayload();
    } catch (Exception e) {
      throw new RuntimeException("Invalid JWT token", e);
    }
  }

  /** Validate JWT token từ .NET */
  public boolean validateJwtToken(String token) {
    try {
      Jwts.parser()
          .verifyWith(getSecretKey())
          .requireIssuer(validIssuer)
          .requireAudience(validAudience)
          .build()
          .parseSignedClaims(token);
      return true;
    } catch (Exception e) {
      return false;
    }
  }

  /** Lấy user ID từ JWT token */
  public String getUserIdFromToken(String token) {
    Claims claims = parseJwtToken(token);
    return claims.getSubject();
  }

  /** Lấy fullname từ JWT token */
  public String getFullNameFromToken(String token) {
    Claims claims = parseJwtToken(token);
    return claims.get("fullName", String.class);
  }

  /** Lấy email từ JWT token */
  public String getEmailFromToken(String token) {
    Claims claims = parseJwtToken(token);
    return claims.get("email", String.class);
  }

  /** Lấy role từ JWT token */
  public String getRoleFromToken(String token) {
    Claims claims = parseJwtToken(token);
    return claims.get("role", String.class);
  }

  /** Lấy organization ID từ JWT token */
  public String getOrganizationIdFromToken(String token) {
    Claims claims = parseJwtToken(token);
    return claims.get("organizationId", String.class);
  }

  /** Lấy department ID từ JWT token */
  public String getDepartmentIdFromToken(String token) {
    Claims claims = parseJwtToken(token);
    return claims.get("departmentId", String.class);
  }

  /** Kiểm tra token có hết hạn chưa */
  public boolean isTokenExpired(String token) {
    try {
      Claims claims = parseJwtToken(token);
      Date expiration = claims.getExpiration();
      return expiration != null && expiration.before(new Date());
    } catch (Exception e) {
      return true;
    }
  }

  /** Lấy thời gian hết hạn của token */
  public Date getTokenExpiration(String token) {
    Claims claims = parseJwtToken(token);
    return claims.getExpiration();
  }

  // ========== UTILITY METHODS - Tự động lấy từ current request ==========

  /** Lấy user ID từ current request */
  public String getCurrentUserId() {
    String token = getCurrentToken();
    return token != null ? getUserIdFromToken(token) : null;
  }

  /** Lấy fullName từ current request */
  public String getCurrentFullName() {
    String token = getCurrentToken();
    return token != null ? getFullNameFromToken(token) : null;
  }

  /** Lấy email từ current request */
  public String getCurrentEmail() {
    String token = getCurrentToken();
    return token != null ? getEmailFromToken(token) : null;
  }

  /** Lấy role từ current request */
  public String getCurrentRole() {
    String token = getCurrentToken();
    return token != null ? getRoleFromToken(token) : null;
  }

  /** Lấy organization ID từ current request */
  public String getCurrentOrganizationId() {
    String token = getCurrentToken();
    return token != null ? getOrganizationIdFromToken(token) : null;
  }

  /** Lấy department ID từ current request */
  public String getCurrentDepartmentId() {
    String token = getCurrentToken();
    return token != null ? getDepartmentIdFromToken(token) : null;
  }

  /** Lấy current token từ request */
  private String getCurrentToken() {
    try {
      ServletRequestAttributes attributes =
          (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
      if (attributes != null) {
        HttpServletRequest request = attributes.getRequest();
        return extractTokenFromRequest(request);
      }
    } catch (Exception e) {
      // Log error nhưng không throw exception
    }
    return null;
  }

  /** Extract token từ HTTP request */
  private String extractTokenFromRequest(HttpServletRequest request) {
    // Kiểm tra Authorization header
    String bearerToken = request.getHeader("Authorization");
    if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
      return bearerToken.substring(7);
    }

    // Kiểm tra cookie
    String cookieToken = request.getHeader("Cookie");
    if (cookieToken != null) {
      String[] cookies = cookieToken.split(";");
      for (String cookie : cookies) {
        if (cookie.trim().startsWith("JWTToken=")) {
          return cookie.trim().substring(9);
        }
      }
    }

    return null;
  }
}
