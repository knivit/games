package com.tsoft.civilization.entity.game.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.civilization.Civilization;
import com.tsoft.civilization.entity.civilization.CivilizationStatus;
import com.tsoft.civilization.entity.game.Game;
import com.tsoft.civilization.entity.game.GameStatus;
import com.tsoft.civilization.entity.world.World;
import com.tsoft.civilization.entity.world.WorldStatus;

import static com.tsoft.civilization.entity.civilization.action.StepCivilizationAction.stepCivilization;
import static com.tsoft.civilization.entity.world.action.StepWorldAction.stepWorld;

public class LoopGameAction {

    public static ActionResult<GameStatus> loopGame(Game game) {
        while (true) {
            // Step the World
            World world = game.getWorld();
            ActionResult<WorldStatus> stepWorldResult = stepWorld(world);
            if (stepWorldResult.isFailed()) {
                return ActionResult.fail(stepWorldResult);
            }

            if (world.isFinished()) {
                break;
            }

            // Step the Civilizations
            boolean civilizationsFinished = true;
            for (Civilization civilization : game.getCivilizations().values()) {
                ActionResult<CivilizationStatus> stepCivilizationResult = stepCivilization(civilization);
                if (stepCivilizationResult.isFailed()) {
                    return ActionResult.fail(stepCivilizationResult);
                }

                if (!civilization.isFinished()) {
                    civilizationsFinished = false;
                }
            }

            if (civilizationsFinished) {
                break;
            }
        }

        return ActionResult.success(new GameStatus());
    }
}
