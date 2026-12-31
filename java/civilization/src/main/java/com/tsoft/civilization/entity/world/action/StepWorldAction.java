package com.tsoft.civilization.entity.world.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.world.World;
import com.tsoft.civilization.entity.world.WorldStatus;

import static com.tsoft.civilization.entity.worldyear.action.StepYearAction.stepYear;

public class StepWorldAction {

    public static ActionResult<WorldStatus> stepWorld(World world) {
        // Step the Year
        ActionResult<?> stepYearResult = stepYear(world.getWorldYear());
        if (stepYearResult.isFailed()) {
            return ActionResult.fail(stepYearResult);
        }

        return ActionResult.success(new WorldStatus());
    }
}
