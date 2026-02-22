package com.ragnarok.cli.engine;

import com.ragnarok.cli.model.Player;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GameContext {
    private static GameContext instance; // ใช้ Singleton Pattern เบื้องต้น
    private Player currentPlayer;

    private GameContext() {
    }

    public static GameContext getInstance() {
        if (instance == null) {
            instance = new GameContext();
        }
        return instance;
    }
}