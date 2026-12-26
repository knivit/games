package com.tsoft.civilization.entity.terrain;

import com.tsoft.civilization.utils.catalog.CatalogLoader;

import java.util.Map;

public class TerrainCatalog {

    private static final Map<String, TerrainJson> CATALOG = loadCatalog("Terrains.json");

    public static TerrainJson getByName(String name) {
        return CATALOG.get(name);
    }

    private static Map<String, TerrainJson> loadCatalog(String jsonFileName) {
        return CatalogLoader.loadFronJson(jsonFileName, TerrainJson.class);
    }
}
