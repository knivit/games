package com.tsoft.civilization.entity.world.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.tilemap.TileMap;
import com.tsoft.civilization.entity.tilemapgenerator.TileMapGenerator;
import com.tsoft.civilization.entity.tilemapgenerator.TileMapGeneratorOptions;
import com.tsoft.civilization.entity.world.World;
import com.tsoft.civilization.entity.worldyear.WorldYear;

import static com.tsoft.civilization.entity.tilemap.action.GenerateTileMapAction.generateTileMap;

public class CreateWorldAction {

    public static ActionResult<World> createWorld(WorldYear worldYear, TileMapGenerator generator, TileMapGeneratorOptions tileMapGeneratorOptions) {
        // Create TileMap
        ActionResult<TileMap> generateTileMapResult = generateTileMap(generator, tileMapGeneratorOptions);
        if (generateTileMapResult.isFailed()) {
            return ActionResult.fail(generateTileMapResult);
        }
        TileMap tileMap = generateTileMapResult.getRes();

        World world = new World()
            .setWorldYear(worldYear)
            .setTileMap(tileMap);

        return ActionResult.success(world);
    }
}
