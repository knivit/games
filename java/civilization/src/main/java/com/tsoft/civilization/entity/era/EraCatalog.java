package com.tsoft.civilization.entity.era;

import com.tsoft.civilization.utils.catalog.CatalogLoader;

import java.util.Map;

public class EraCatalog {

    private static final Map<String, EraJson> CATALOG = loadCatalog("Eras.json");

    public static EraJson getByName(String name) {
        EraJson era = CATALOG.get(name);
        if (era == null) {
            throw new IllegalArgumentException("Unknown era " + name);
        }
        return era;
    }

    private static Map<String, EraJson> loadCatalog(String jsonFileName) {
        return CatalogLoader.loadFronJson(jsonFileName, EraJson.class);
    }
}
