package com.tsoft.civilization.entity.game.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.game.Game;

import static com.tsoft.civilization.action.ActionResult.SUCCESS_RESULT;

public class LoopGameAction {

    public static ActionResult<?> loopGame(Game game) {
        return SUCCESS_RESULT;
    }
}
