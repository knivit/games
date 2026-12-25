package com.tsoft.civilization.entity.building;

import com.tsoft.civilization.utils.catalog.CatalogLoader;

import java.util.Map;

public class BuildingCatalog {

    private static final Map<String, BuildingJson> CATALOG = loadCatalog("/assets/assets/jsons/Civ V - Gods & Kings/Buildings.json");

    public static BuildingJson getByName(String name) {
        return CATALOG.get(name);
    }

    private static Map<String, BuildingJson> loadCatalog(String jsonFileName) {
        return CatalogLoader.loadFronJson(jsonFileName, BuildingJson.class);
    }
}
