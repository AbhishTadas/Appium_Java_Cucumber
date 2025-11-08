package utils;
import java.io.File;
import java.util.logging.FileHandler;
import java.util.logging.Handler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LoggerUtil {
    private static final Logger logger = Logger.getLogger("TestLogger");

    static{
        try {
            String logFilePath = LogManager.getLogFolderPath() + File.separator + "test.log";
            Handler fileHandler = new FileHandler(logFilePath, true);
            fileHandler.setFormatter( new SimpleFormatter());
            logger.addHandler(fileHandler);
            logger.setUseParentHandlers(true);
        } catch (Exception e){
            throw new RuntimeException("Failed to initialize logger", e);
        }
    }

    /**
     * Logs an info-level message to the test.log file.
     * @param message message to log
     */
    public static void log (String message){
        logger.info(message);
    }
}
