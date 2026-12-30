package scenario;

import com.tsoft.civilization.Civ5;
import com.tsoft.civilization.entity.game.Game;
import org.junit.jupiter.api.Test;

public class StartGameScenarioTest {

    @Test
    void start() {
        Game game = Civ5.run("-f /map/SIMPLE_TILES_MAP.txt");
    }
}
