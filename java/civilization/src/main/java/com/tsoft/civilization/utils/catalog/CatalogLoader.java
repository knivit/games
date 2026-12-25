package com.tsoft.civilization.utils.catalog;

import com.tsoft.civilization.entity.HasName;
import com.tsoft.civilization.utils.json.JsonLoader;

import java.util.Map;
import java.util.stream.Collectors;

public class CatalogLoader {

    public static <T extends HasName> Map<String, T> loadFronJson(String jsonFileName, Class<T> jsonClass) {
        return JsonLoader.loadFromFile(jsonClass, jsonFileName)
            .stream()
            .collect(Collectors.toMap(HasName::getName, e -> e));
    }
}
