package utils;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogManager {
    private static String logFolderPath;

    /**
     * Creates a new log folder with current timestamp under logs/ directory.
     */
    public static void createLogFolder() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        String timestamp = LocalDateTime.now().format(formatter);
        logFolderPath = "logs" + File.separator + timestamp;
        File logDir = new File(logFolderPath);
        if (!logDir.exists()) {
            logDir.mkdirs();
        }
        LoggerUtil.log("Log folder created: " + logFolderPath);
    }

    /**
     * Returns the path to the current log folder.
     * @return log folder path
     */
    public static String getLogFolderPath() {
        return logFolderPath;
    }
}
