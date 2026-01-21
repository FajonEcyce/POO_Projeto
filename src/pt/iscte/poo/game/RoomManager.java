package pt.iscte.poo.game;

public class RoomManager {
    private static RoomManager instance;
    private int currentRoomIndex = 0;
    private GameEngine gameEngine;

    private RoomManager() { 
    }

    public static RoomManager getInstance() {
        if (instance == null) {
            instance = new RoomManager();
        }
        return instance;
    }
    
    public GameEngine getGameEngine() {
        return gameEngine;
    }

    public void initialize(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    public void nextRoom() {
        if (gameEngine == null) {
            throw new IllegalStateException("GameEngine não foi inicializado!");
        }
        currentRoomIndex++;
        gameEngine.nextRoom();
    }

    public void lostLife() {
        if (gameEngine == null) {
            throw new IllegalStateException("GameEngine não foi inicializado!");
        }
        gameEngine.lostLife();
    }

    public int getCurrentRoomIndex() {
        return currentRoomIndex;
    }
}
