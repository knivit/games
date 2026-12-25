package com.tsoft.civilization.entity.building;

public class BuildingFactory {

    public static Building fromJson(BuildingJson json) {
        return new Building()
            .setName(json.getName());
    }
}
