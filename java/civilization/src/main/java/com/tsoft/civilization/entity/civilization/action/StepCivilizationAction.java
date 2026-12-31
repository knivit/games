package com.tsoft.civilization.entity.civilization.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.civilization.Civilization;
import com.tsoft.civilization.entity.civilization.CivilizationStatus;

public class StepCivilizationAction {

    public static ActionResult<CivilizationStatus> stepCivilization(Civilization civilization) {
        if (civilization.isFinished()) {
            return ActionResult.success(new CivilizationStatus());
        }

        // Step the Tiles


        return ActionResult.success(new CivilizationStatus());
    }
}
