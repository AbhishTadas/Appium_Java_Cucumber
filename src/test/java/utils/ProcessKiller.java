package utils;

import java.io.IOException;

public class ProcessKiller {
    /**
     * Kills processes whose command line contains the specified search string.
     * Uses PowerShell to find and forcibly stop matching processes.
     * @param searchString substring to search in process command lines
     * @throws InterruptedException if the process wait is interrupted
     */
    public static void killProcessByCommandLine(String searchString) throws InterruptedException {
        try {
            String psCommand = "$p = Get-CimInstance Win32_Process | Where-Object {$_.Commandline -and $_.CommandLine -like '*"+ searchString + "*'}; if ($p) {Stop-Process -Id $p.ProcessId -Force; Write-Output $p.ProcessId}";

            ProcessBuilder pb = new ProcessBuilder("powershell.exe","-Command", psCommand);
            Process process = pb.start();
            process.waitFor();
            /*
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream(),
                StandardCharsets.UTF_8));
            LoggerUtil.log("Reader = "+reader);

            String pidStr = reader.readLine();
            LoggerUtil.log("ProcessID = "+pidStr);
            if(pidStr != null && !pidStr.trim().isEmpty()){
                LoggerUtil.log("Killed process with PID: " + pidStr.trim());
            } else {
                LoggerUtil.log("No Process found with the specified paarameter" + pidStr.trim());
            }
            */
        } catch (IOException e) {
            
        }
    }
}
