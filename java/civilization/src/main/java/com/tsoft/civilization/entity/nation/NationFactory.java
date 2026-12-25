package com.tsoft.civilization.entity.nation;

public class NationFactory {

    public static Nation fromJson(NationJson json) {
        return new Nation()
            .setName(json.getName());
    }
}
