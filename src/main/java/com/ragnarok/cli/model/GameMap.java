package com.ragnarok.cli.model;

import lombok.Data;
import java.util.List;

@Data
public class GameMap {
    private int id;
    private String name;
    private int minLevel;
    private List<String> spawnList;
}