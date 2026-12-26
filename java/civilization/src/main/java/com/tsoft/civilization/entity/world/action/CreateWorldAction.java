package com.tsoft.civilization.entity.world.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.tilemap.TileMap;
import com.tsoft.civilization.entity.tilemap.TileMapGenerator;
import com.tsoft.civilization.entity.world.World;

import static com.tsoft.civilization.entity.tilemap.action.GenerateTileMapAction.generateTileMap;

public class CreateWorldAction {

    public static ActionResult<World> createWorld(int width, int height, TileMapGenerator generator) {
        // Create TileMap
        ActionResult<TileMap> generateTileMapResult = generateTileMap(width, height, generator);
        if (generateTileMapResult.isFailed()) {
            return ActionResult.fail(generateTileMapResult);
        }
        TileMap tileMap = generateTileMapResult.getRes();

        World world = new World()
            .setTileMap(tileMap);

        return ActionResult.success(world);
    }
}
