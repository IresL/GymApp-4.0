package com.gym.gymapp.util;

import org.slf4j.Logger;

public final class LoggingUtils {
    private LoggingUtils() {}
    public static void logInfo(Logger logger, String message, Object... args) {
        if (logger.isInfoEnabled()) logger.info(sanitize(message), args);
    }
    public static void logDebug(Logger logger, String message, Object... args) {
        if (logger.isDebugEnabled()) logger.debug(sanitize(message), args);
    }
    public static void logWarn(Logger logger, String message, Object... args) {
        if (logger.isWarnEnabled()) logger.warn(sanitize(message), args);
    }
    public static void logError(Logger logger, String message, Object... args) {
        if (logger.isErrorEnabled()) logger.error(sanitize(message), args);
    }
    private static String sanitize(String message) {
        if (message == null) return null;
        return message.replaceAll("(?i)password=\\~S+", "password=****");
    }
}
