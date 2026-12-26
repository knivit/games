package com.tsoft.civilization.entity.tile.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.terrain.Terrain;
import com.tsoft.civilization.entity.tile.Tile;

public class GenerateTileAction {

    public static ActionResult<Tile> createTile(int x, int y, Terrain terrain) {
        Tile tile = new Tile()
            .setX(x)
            .setY(y)
            .setTerrain(terrain);

        return ActionResult.success(tile);
    }
}
