package com.tsoft.civilization.entity.civilization.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.civilization.Civilization;
import com.tsoft.civilization.entity.nation.Nation;
import com.tsoft.civilization.entity.tilemap.TileMap;

import java.util.HashMap;

public class CreateCivilizationAction {

    public static ActionResult<Civilization> createCivilization(Nation nation, TileMap tileMap) {
        Civilization civilization = new Civilization()
            .setNation(nation)
            .setTiles(new HashMap<>())
            .setCities(new HashMap<>())
            .setUnits(new HashMap<>());

        return ActionResult.success(civilization);
    }
}
