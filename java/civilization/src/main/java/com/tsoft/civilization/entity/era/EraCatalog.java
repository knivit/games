package com.tsoft.civilization.entity.era;

import com.tsoft.civilization.utils.catalog.CatalogLoader;

import java.util.Map;

public class EraCatalog {

    private static final Map<String, EraJson> CATALOG = loadCatalog("Eras.json");

    public static EraJson getByName(String name) {
        return CATALOG.get(name);
    }

    private static Map<String, EraJson> loadCatalog(String jsonFileName) {
        return CatalogLoader.loadFronJson(jsonFileName, EraJson.class);
    }
}
