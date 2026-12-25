package com.tsoft.civilization;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.world.World;

import static com.tsoft.civilization.entity.world.action.CreateWorldAction.createWorld;

public class Civ5 {

    public static void main(String[] args) throws Throwable {
        ActionResult<World> worldActionResult = createWorld(-5000);
    }
}
