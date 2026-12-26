package com.tsoft.civilization.entity.unit;

import com.tsoft.civilization.utils.catalog.CatalogLoader;

import java.util.Map;

public class UnitCatalog {

    private static final Map<String, UnitJson> CATALOG = loadCatalog("Units.json");

    public static UnitJson getByName(String name) {
        return CATALOG.get(name);
    }

    private static Map<String, UnitJson> loadCatalog(String jsonFileName) {
        return CatalogLoader.loadFronJson(jsonFileName, UnitJson.class);
    }
}
