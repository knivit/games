package com.tsoft.civilization;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.world.World;
import com.tsoft.civilization.game.Game;

import java.util.List;

import static com.tsoft.civilization.entity.tilemap.generator.OneContinentGenerator.ONE_CONTINENT_GENERATOR;
import static com.tsoft.civilization.entity.world.action.CreateWorldAction.createWorld;
import static com.tsoft.civilization.game.action.CreateGameAction.createGame;

public class Civ5 {

    public static void main(String[] args) {
        // Create World
        ActionResult<World> createWorldResult = createWorld(10, 10, ONE_CONTINENT_GENERATOR);
        if (createWorldResult.isFailed()) {
            throw new IllegalStateException(createWorldResult.getMsg());
        }
        World world = createWorldResult.getRes();

        // Create Game
        ActionResult<Game> createGameResult = createGame(List.of("America"), world, -5000);
    }
}
