package utils;

import java.io.File;
import java.io.IOException;

public class AdbLogManager {
    private static Process logProcess;

    /**
     * Starts ADB logcat and redirects output to adb.log in the current log folder.
     * @throws IOException if process start fails
     */
    public static void startLogging() throws IOException {
        LoggerUtil.log("Starting ADB log capture");
        String logFilePath = LogManager.getLogFolderPath() + File.separator + "adb.log";
        ProcessBuilder pb = new ProcessBuilder("adb", "logcat", "-f", logFilePath);
        pb.redirectOutput(new File(logFilePath));
        logProcess = pb.start();
        LoggerUtil.log("ADB log capture started");
    }

    /**
     * Stops the ADB logcat process if running.
     */
    public static void stopLogging() {
        if (logProcess != null) {
            LoggerUtil.log("Stopping ADB log capture");
            logProcess.destroyForcibly();
            LoggerUtil.log("ADB log capture stopped");
        }
    }
}
