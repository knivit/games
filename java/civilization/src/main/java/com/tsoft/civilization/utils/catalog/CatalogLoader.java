package com.tsoft.civilization.utils.catalog;

import com.tsoft.civilization.entity.HasName;
import com.tsoft.civilization.utils.json.JsonLoader;

import java.util.Map;
import java.util.stream.Collectors;

public class CatalogLoader {

    private static final String ASSETS_FOLDER = "/assets/assets/jsons/Civ V - Gods & Kings/";

    public static <T extends HasName> Map<String, T> loadFronJson(String jsonFileName, Class<T> jsonClass) {
        String fullFileName = ASSETS_FOLDER + jsonFileName;

        return JsonLoader.loadFromFile(jsonClass, fullFileName)
            .stream()
            .collect(Collectors.toMap(HasName::getName, e -> e));
    }
}
