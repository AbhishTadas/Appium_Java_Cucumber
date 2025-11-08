package utils;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

import config.ConfigReader;

public class AppiumServerManager {
    private static Process appiumProcess;

    /**
     * Starts the Appium server with IP and port from config.
     * Kills any existing Appium server processes before starting.
     * Waits for the server to be ready before returning.
     * @throws IOException if process start fails
     * @throws InterruptedException if waiting is interrupted
     */
    public static void startServer() throws IOException, InterruptedException{
        String ip = ConfigReader.get("appium.server.ip");
        String port = ConfigReader.get("appium.server.port");
        // Kill any existing Appium server (node.exe and cmd.exe processes)
        try {
            ProcessKiller.killProcessByCommandLine("--use-plugins=relaxed-caps");
            //LoggerUtil.log("Killed existing node processes");
        } catch (Exception e) {
            LoggerUtil.log("No existing node processes to kill or error in killing: " + e.getMessage());
        }

        // Always start new server
        LoggerUtil.log("Starting Appium Server----");
        String logFilePath = LogManager.getLogFolderPath() + File.separator + "appium.log";
        ProcessBuilder pb = new ProcessBuilder(
                "cmd", "/C",
                "start",
                "appium",
                //"-a", ip,
                "-p", port,
                "--use-plugins=relaxed-caps",
                "--log", logFilePath);
        appiumProcess = pb.start();
        LoggerUtil.log("Appium server started with relaxed-caps plugin");
        // Wait for server to be ready
        waitForServerReady(ip, port);
    }

    /**
     * Waits for the Appium server to be ready by polling the /status endpoint.
     * Times out after a maximum number of attempts.
     * @param ip Appium server IP
     * @param port Appium server port
     * @throws InterruptedException if sleep is interrupted
     */
    private static void waitForServerReady(String ip, String port) throws InterruptedException {
        String statusUrl = "http://" + ip + ":" + port + "/status";
        int maxAttempts = 30;
        for (int i = 0; i < maxAttempts; i++) {
            try {
                URL url = new URL(statusUrl);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(1000);
                conn.setReadTimeout(1000);
                int responseCode = conn.getResponseCode();
                if (responseCode == 200) {
                    LoggerUtil.log("Appium server is ready");
                    return;
                }
            } catch (IOException e) {
                
            }
            Thread.sleep(2000);
        }
        throw new RuntimeException("Appium server did not start within expected time");
    }

    /**
     * Stops the Appium server process if running.
     */
    public static void stopServer(){
        if(appiumProcess != null){
            LoggerUtil.log("Stopping Appium server----");
            appiumProcess.destroyForcibly();
            LoggerUtil.log("Appium Server Stopped");
        }
    }
}
