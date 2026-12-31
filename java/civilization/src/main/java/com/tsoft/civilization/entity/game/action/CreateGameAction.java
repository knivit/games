package com.tsoft.civilization.entity.game.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.civilization.Civilization;
import com.tsoft.civilization.entity.nation.Nation;
import com.tsoft.civilization.entity.world.World;
import com.tsoft.civilization.entity.game.Game;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.tsoft.civilization.entity.civilization.action.CreateCivilizationAction.createCivilization;
import static com.tsoft.civilization.entity.nation.action.CreateNationAction.createNation;

public class CreateGameAction {

    public static ActionResult<Game> createGame(World world, List<String> nations) {
        // Create Civilizations
        Map<String, Civilization> civilizations = new HashMap<>();
        for (String nationName : nations) {
            if (civilizations.containsKey(nationName)) {
                return ActionResult.fail("Duplicate nations");
            }

            // Create Nation
            ActionResult<Nation> createNationResult = createNation(nationName);
            if (createNationResult.isFailed()) {
                return ActionResult.fail(createNationResult);
            }
            Nation nation = createNationResult.getRes();

            // Create Civilization
            ActionResult<Civilization> createCivilizationResult = createCivilization(nation, world.getTileMap());
            if (createCivilizationResult.isFailed()) {
                return ActionResult.fail(createCivilizationResult);
            }
            Civilization civilization = createCivilizationResult.getRes();

            civilizations.put(nationName, civilization);
        }

        Game game = new Game()
            .setWorld(world)
            .setCivilizations(civilizations);

        return ActionResult.success(game);
    }
}
