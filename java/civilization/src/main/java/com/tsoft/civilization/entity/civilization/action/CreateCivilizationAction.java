package com.tsoft.civilization.entity.civilization.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.civilization.Civilization;
import com.tsoft.civilization.entity.nation.Nation;

import java.util.HashMap;

public class CreateCivilizationAction {

    public static ActionResult<Civilization> createCivilization(Nation nation) {
        Civilization civilization = new Civilization()
            .setNation(nation)
            .setCities(new HashMap<>())
            .setUnits(new HashMap<>());

        return ActionResult.success(civilization);
    }
}
