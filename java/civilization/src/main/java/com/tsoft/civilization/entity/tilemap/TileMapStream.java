package com.tsoft.civilization.entity.tilemap;

import com.tsoft.civilization.entity.tile.Tile;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class TileMapStream {

    protected final TileMap tileMap;
    protected final Tile center;
    protected final int radius;

    public abstract Tile getNextTile();
}
