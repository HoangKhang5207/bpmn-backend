package com.project.sep490.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class TypeConverterUtil {

    public static Object castToExpectedType(Object rawValue, Class<?> targetType) {
        if (rawValue == null) return null;

        if (targetType.isInstance(rawValue)) {
            return rawValue;
        }

        String valueStr = rawValue.toString();

        try {
            if (targetType == String.class) {
                return valueStr;
            }
            if (targetType == Integer.class || targetType == int.class) {
                return Integer.parseInt(valueStr);
            }
            if (targetType == Long.class || targetType == long.class) {
                return Long.parseLong(valueStr);
            }
            if (targetType == Boolean.class || targetType == boolean.class) {
                return Boolean.parseBoolean(valueStr);
            }
            if (targetType == Double.class || targetType == double.class) {
                return Double.parseDouble(valueStr);
            }
            if (targetType == Float.class || targetType == float.class) {
                return Float.parseFloat(valueStr);
            }
            if (targetType == LocalDate.class) {
                return LocalDate.parse(valueStr); // ISO-8601: yyyy-MM-dd
            }
            if (targetType == LocalDateTime.class) {
                return LocalDateTime.parse(valueStr); // ISO-8601: yyyy-MM-ddTHH:mm:ss
            }
            if (targetType == UUID.class) {
                return UUID.fromString(valueStr);
            }

            // Mở rộng thêm nếu cần
        } catch (Exception e) { return null; }

        return null;
    }
}
