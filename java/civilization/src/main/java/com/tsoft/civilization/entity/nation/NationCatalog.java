package com.tsoft.civilization.entity.nation;

import com.tsoft.civilization.utils.catalog.CatalogLoader;

import java.util.Map;

public class NationCatalog {

    private static final Map<String, NationJson> CATALOG = loadCatalog("/assets/assets/jsons/Civ V - Gods & Kings/Nations.json");

    public static NationJson getByName(String name) {
        return CATALOG.get(name);
    }

    private static Map<String, NationJson> loadCatalog(String jsonFileName) {
        return CatalogLoader.loadFronJson(jsonFileName, NationJson.class);
    }
}
