package android.app;

/** Android 12's game service: engines ask which game mode the player picked, and tell the system what the game is doing. */
public final class GameManager {
    public static final int GAME_MODE_UNSUPPORTED = 0, GAME_MODE_STANDARD = 1, GAME_MODE_PERFORMANCE = 2, GAME_MODE_BATTERY = 3, GAME_MODE_CUSTOM = 4;
    public int getGameMode() { return GAME_MODE_STANDARD; }
    public void setGameState(GameState s) {}
}
