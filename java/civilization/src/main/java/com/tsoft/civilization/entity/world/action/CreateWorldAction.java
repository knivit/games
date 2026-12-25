package com.tsoft.civilization.entity.world.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.world.World;

import java.util.HashMap;

public class CreateWorldAction {

    public static ActionResult<World> createWorld(int year) {
        World world = new World()
            .setYear(year)
            .setCivilizations(new HashMap<>());

        return ActionResult.success(world);
    }
}
