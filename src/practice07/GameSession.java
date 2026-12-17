package practice07;

import java.util.UUID;

public class GameSession {
    public static final int MAX_SESSIONS = 3;

    private static int activeSessionsCount = 0;

    private String sessionToken;
    private String hostPlayer;
    private boolean isActive;

    private GameSession(String host) {
        this.sessionToken = UUID.randomUUID().toString().substring(0, 8);
        this.hostPlayer = host;
        this.isActive = true;
        activeSessionsCount++;
    }

    public static GameSession createSession(String host) {
        if (activeSessionsCount >= MAX_SESSIONS) {
            System.out.println("Помилка: усі сервера перевантажені!");
            return null;
        }
        return new GameSession(host);
    }

    public void terminate() {
        if (this.isActive) {
            this.isActive = false;
            if (activeSessionsCount > 0) {
                activeSessionsCount--;
            }
        }
    }

    public String getSessionToken() {
        return sessionToken;
    }

    public String getHostPlayer() {
        return hostPlayer;
    }

    public boolean isActive() {
        return isActive;
    }

    public static int getActiveSessionsCount() {
        return activeSessionsCount;
    }
}
