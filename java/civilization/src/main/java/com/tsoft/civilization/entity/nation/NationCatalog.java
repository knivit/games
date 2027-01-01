package com.tsoft.civilization.entity.nation;

import com.tsoft.civilization.utils.catalog.CatalogLoader;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class NationCatalog {

    private static final Map<String, NationJson> CATALOG = loadCatalog("Nations.json");

    public static NationJson getByName(String name) {
        return CATALOG.get(name);
    }

    public static List<String> getUnused(Set<String> used) {
        List<String> unused = new ArrayList<>();
        for (String nation : CATALOG.keySet()) {
            if (!used.contains(nation)) {
                unused.add(nation);
            }
        }
        return unused;
    }

    private static Map<String, NationJson> loadCatalog(String jsonFileName) {
        return CatalogLoader.loadFronJson(jsonFileName, NationJson.class);
    }
}
