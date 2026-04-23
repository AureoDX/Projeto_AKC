package splashscreen;

import java.net.ServerSocket;

public class AppLock {

    private static ServerSocket socket;

    public static boolean isRunning() {
        try {
            socket = new ServerSocket(9999);
            return false;
        } catch (Exception e) {
            return true;
        }
    }
}
