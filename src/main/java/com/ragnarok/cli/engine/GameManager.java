package com.ragnarok.cli.engine;

import com.ragnarok.cli.state.GameState;

public class GameManager {
    private GameState currentState;
    private boolean isRunning;

    public GameManager() {
        this.isRunning = true; // ลบการรับ GameState initialState ออก
    }

    public void changeState(GameState newState) {
        this.currentState = newState;
    }

    public void quitGame() {
        this.isRunning = false;
    }

    public void gameLoop() {
        // ดักไว้เผื่อลืม set state
        if (currentState == null) {
            System.out.println("⚠️ Error: GameState is not initialized!");
            return;
        }

        while (isRunning) {
            currentState.render();
            currentState.handleInput();
            currentState.update();
        }
    }
}