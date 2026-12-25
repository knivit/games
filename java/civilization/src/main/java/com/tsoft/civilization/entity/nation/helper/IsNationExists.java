package com.tsoft.civilization.entity.nation.helper;

import com.tsoft.civilization.entity.world.World;

public class IsNationExists {

    public static boolean isNationExists(String nationName, World world) {
        return world.getCivilizations().containsKey(nationName);
    }
}
