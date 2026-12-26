package com.tsoft.civilization.entity.unittype;

import com.tsoft.civilization.utils.catalog.CatalogLoader;

import java.util.Map;

public class UnitTypeCatalog {

    private static final Map<String, UnitTypeJson> CATALOG = loadCatalog("UnitTypes.json");

    public static UnitTypeJson getByName(String name) {
        return CATALOG.get(name);
    }

    private static Map<String, UnitTypeJson> loadCatalog(String jsonFileName) {
        return CatalogLoader.loadFronJson(jsonFileName, UnitTypeJson.class);
    }
}
