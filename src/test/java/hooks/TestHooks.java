package hooks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.FileVisitResult;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.AdbLogManager;
import utils.AppiumServerManager;
import utils.EmulatorManager;
import utils.LogManager;
import utils.LoggerUtil;

public class TestHooks {
    private static boolean reportsCopied = false;

    private static void copyDirectory(Path source, Path dest) throws IOException {
        Files.walkFileTree(source, new SimpleFileVisitor<Path>() {
            @Override
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                Path targetDir = dest.resolve(source.relativize(dir));
                Files.createDirectories(targetDir);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Files.copy(file, dest.resolve(source.relativize(file)), StandardCopyOption.REPLACE_EXISTING);
                return FileVisitResult.CONTINUE;
            }
        });
    }

    /**
     * Setup method executed before each test scenario.
     * Creates log folder, starts ADB logging, starts Android emulator,
     * starts Appium server, and waits for emulator boot.
     * @throws Exception if any setup step fails
     */
    @Before(order=0)
    public void setup() throws Exception{
        LogManager.createLogFolder();
        LoggerUtil.log("test setup started");
        AdbLogManager.startLogging();
        EmulatorManager.startEmulatorProcess();
        AppiumServerManager.startServer();
        EmulatorManager.waitForBoot();
        LoggerUtil.log("Test setup completed");
    }

    /**
     * Teardown method executed after each test scenario.
     * Stops Appium server, stops emulator, stops ADB logging,
     * closes Chrome app, and copies Cucumber reports to log folder.
     * @throws Exception if any teardown step fails
     */
    @After(order=0)
    public void tearDown() throws Exception{
        LoggerUtil.log("Teardown Started");
        AppiumServerManager.stopServer();
        EmulatorManager.stopEmulator();
        AdbLogManager.stopLogging();
        // Close Chrome application
        try {
            ProcessBuilder pb = new ProcessBuilder("adb", "-s", "emulator-5554", "shell", "am", "force-stop", "com.android.chrome");
            pb.start();
            LoggerUtil.log("Chrome application closed");
        } catch (IOException e) {
            LoggerUtil.log("Error closing Chrome application: " + e.getMessage());
        }
        LoggerUtil.log("Teardown Stoped");
        // Copy reports to log folder
        if (!reportsCopied) {
            try {
                Path source = Paths.get("target/cucumber-reports");
                Path dest = Paths.get(LogManager.getLogFolderPath(), "cucumber-reports");
                if (Files.exists(source)) {
                    copyDirectory(source, dest);
                    LoggerUtil.log("Cucumber reports copied to log folder");
                }
                reportsCopied = true;
            } catch (IOException e) {
                LoggerUtil.log("Error copying reports: " + e.getMessage());
            }
        }
    }
}
