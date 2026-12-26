package mock;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.world.World;

import static com.tsoft.civilization.entity.world.action.CreateWorldAction.createWorld;

public class MockWorld {

    public static World of(MockTileMapGenerator generator) {
        int width = generator.getWidth();
        int height = generator.getHeight();

        ActionResult<World> createWorldResult = createWorld(width, height, generator);
        if (createWorldResult.isFailed()) {
            throw new IllegalStateException(createWorldResult.getMsg());
        }

        return createWorldResult.getRes();
    }
}
