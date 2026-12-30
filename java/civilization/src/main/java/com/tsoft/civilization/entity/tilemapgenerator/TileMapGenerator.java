package com.tsoft.civilization.entity.tilemapgenerator;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.tilemap.TileMap;

public interface TileMapGenerator {

    ActionResult<TileMap> generate(TileMapGeneratorOptions options);
}
