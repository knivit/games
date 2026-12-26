package mock;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.world.World;
import com.tsoft.civilization.game.Game;

import java.util.List;

import static com.tsoft.civilization.game.action.CreateGameAction.createGame;

public class MockGame {

    public static Game of(List<String> nations, World world, int year) {
        ActionResult<Game> createGameResult = createGame(nations, world, year);
        if (createGameResult.isFailed()) {
            throw new IllegalStateException(createGameResult.getMsg());
        }

        return createGameResult.getRes();
    }
}
