package com.tsoft.civilization.game.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.civilization.Civilization;
import com.tsoft.civilization.entity.nation.Nation;
import com.tsoft.civilization.entity.tilemap.TileMap;
import com.tsoft.civilization.entity.world.World;
import com.tsoft.civilization.game.Game;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.tsoft.civilization.entity.civilization.action.CreateCivilizationAction.createCivilization;
import static com.tsoft.civilization.entity.nation.action.CreateNationAction.createNation;
import static com.tsoft.civilization.entity.world.action.CreateWorldAction.createWorld;

public class CreateGameAction {

    public static ActionResult<Game> createGame(int width, int height, List<String> nations, int year) {
        // Create World
        ActionResult<World> createWorldResult = createWorld(width, height);
        if (createWorldResult.isFailed()) {
            return ActionResult.fail(createWorldResult);
        }
        World world = createWorldResult.getRes();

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
            ActionResult<Civilization> createCivilizationResult = createCivilization(nation);
            if (createCivilizationResult.isFailed()) {
                return ActionResult.fail(createCivilizationResult);
            }
            Civilization civilization = createCivilizationResult.getRes();

            civilizations.put(nationName, civilization);
        }

        Game game = new Game()
            .setYear(year)
            .setWorld(world)
            .setCivilizations(civilizations);

        return ActionResult.success(game);
    }
}
