package com.tsoft.civilization.entity.tilemap.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.tilemap.TileMap;
import com.tsoft.civilization.entity.tilemap.TileMapGenerator;

public class GenerateTileMapAction {

    public static ActionResult<TileMap> generateTileMap(int width, int height, TileMapGenerator generator) {
        return generator.generate(width, height);
    }
}
