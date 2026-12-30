package com.tsoft.civilization.entity.tilemap.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.tilemap.TileMap;
import com.tsoft.civilization.entity.tilemapgenerator.TileMapGenerator;
import com.tsoft.civilization.entity.tilemapgenerator.TileMapGeneratorOptions;

public class GenerateTileMapAction {

    public static ActionResult<TileMap> generateTileMap(TileMapGenerator generator, TileMapGeneratorOptions options) {
        return generator.generate(options);
    }
}
