package com.tsoft.civilization;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.world.World;
import com.tsoft.civilization.game.Game;

import java.util.List;

import static com.tsoft.civilization.game.action.CreateGameAction.createGame;

public class Civ5 {

    public static void main(String[] args) throws Throwable {
        ActionResult<Game> createGameResult = createGame(10, 10, List.of("America"), -5000);
    }
}
