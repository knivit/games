package com.tsoft.civilization.entity.tilemap;

import com.tsoft.civilization.action.ActionResult;

public interface TileMapGenerator {

    ActionResult<TileMap> generate(int width, int height);
}
