package scenario;

import com.tsoft.civilization.game.Game;
import mock.MockGame;
import mock.MockWorld;
import org.junit.jupiter.api.Test;

import java.util.List;

import static mock.MockTileMapGenerator.SIMPLE_TILES_MAP;

public class StartGameScenarioTest {

    @Test
    void start() {
        Game game = MockGame.of(List.of("America"), MockWorld.of(SIMPLE_TILES_MAP), -5000);
    }
}
