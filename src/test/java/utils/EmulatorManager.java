package utils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import config.ConfigReader;

public class EmulatorManager {
    private static Process emulatorProcess;

    /**
     * Starts the Android emulator if not already booted.
     * Uses emulator name and snapshot from config.
     * @throws IOException if process start fails
     * @throws InterruptedException if interrupted while waiting
     */
    public static void startEmulatorProcess() throws IOException, InterruptedException{
        if (isEmulatorBooted()) {
            LoggerUtil.log("Emulator already booted, reusing existing emulator");
            return;
        }

        String emulatorName = ConfigReader.get("emulator.name");
        String snapshot = ConfigReader.get("emulator.snapshot");

        LoggerUtil.log("Starting Android Emulator -----");
        ProcessBuilder pb;
        pb = new ProcessBuilder(
                    "cmd", "/c", "start",
                    "emulator",
                    "-avd", emulatorName,
                    "-snapshot", snapshot,
                    "-no-boot-anim"
            );

        pb.redirectErrorStream(true);
        emulatorProcess = pb.start();
        LoggerUtil.log("Emulator process started, waiting for boot----");
    }

    /**
     * Waits for the emulator to fully boot by polling sys.boot_completed property.
     * Times out after 60 seconds.
     * @throws InterruptedException if sleep is interrupted
     * @throws IOException if process execution fails
     */
    public static void waitForBoot() throws InterruptedException, IOException {
        boolean booted = false;
        int maxAttempts = 60;
        for (int i = 0; i <maxAttempts; i++) {
            Process getPropProcess = new ProcessBuilder(
                    "adb", "-s", "emulator-5554", "shell", "getprop", "sys.boot_completed"
            ).start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(getPropProcess.getInputStream()));
            String line = reader.readLine();
            if ("1".equals(line)) {
                booted = true;
                break;
            }
            Thread.sleep(1000);
        }
        if (booted){
            LoggerUtil.log("Emulator booted and ready for automation");
        } else {
            LoggerUtil.log("Emulator not booted ");
            throw new RuntimeException("Emulator did not booted");
        }
    }

    /**
     * Checks if the emulator is already booted.
     * @return true if booted, false otherwise
     * @throws IOException if process execution fails
     * @throws InterruptedException if interrupted while waiting
     */
    private static boolean isEmulatorBooted() throws IOException, InterruptedException {
        Process getPropProcess = new ProcessBuilder(
                "adb", "-s", "emulator-5554", "shell", "getprop", "sys.boot_completed"
        ).start();
        BufferedReader reader = new BufferedReader(new InputStreamReader(getPropProcess.getInputStream()));
        String line = reader.readLine();
        return "1".equals(line);
    }

    /**
     * Stops the emulator process.
     * (Method currently not implemented)
     */
    public static void stopEmulator() {

    }

    /**
     * Returns the emulator process instance.
     * @return the emulator process
     */
    public static Process getEmulatorProcess() {
        return emulatorProcess;
    }

    /**
     * Sets the emulator process instance.
     * @param emulatorProcess the emulator process to set
     */
    public static void setEmulatorProcess(Process emulatorProcess) {
        EmulatorManager.emulatorProcess = emulatorProcess;
    }

}
