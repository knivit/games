package com.tsoft.civilization.entity.worldsize;

import java.util.Map;

public class WorldSizeCatalog {

    private static final Map<String, WorldSize> CATALOG = Map.of(
        "DUEL", new WorldSize().setWidth(40).setHeight(24),
        "TINY", new WorldSize().setWidth(56).setHeight(36),
        "SMALL", new WorldSize().setWidth(66).setHeight(42),
        "STANDARD", new WorldSize().setWidth(80).setHeight(52),
        "LARGE", new WorldSize().setWidth(104).setHeight(64),
        "HUGE", new WorldSize().setWidth(128).setHeight(80)
    );

    public static WorldSize getByName(String name) {
        WorldSize size = CATALOG.get(name.toUpperCase());
        if (size == null) {
            throw new IllegalArgumentException("Unknown world size " + name);
        }
        return size;
    }
}
