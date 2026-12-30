package com.tsoft.civilization.entity.tilemapgenerator;

import java.util.Map;

import static com.tsoft.civilization.entity.tilemapgenerator.generator.OneContinentGenerator.ONE_CONTINENT_GENERATOR;
import static com.tsoft.civilization.entity.tilemapgenerator.generator.TextMapGenerator.TEXT_MAP_GENERATOR;

public class TileMapGeneratorCatalog {

    private static final Map<String, TileMapGenerator> CATALOG = Map.of(
        "TextMapGenerator", TEXT_MAP_GENERATOR,
        "OneContinent", ONE_CONTINENT_GENERATOR
    );

    public static TileMapGenerator getByName(String name) {
        TileMapGenerator generator = CATALOG.get(name);
        if (generator == null) {
            throw new IllegalArgumentException("Unknown map generator " + name);
        }
        return generator;
    }
}
