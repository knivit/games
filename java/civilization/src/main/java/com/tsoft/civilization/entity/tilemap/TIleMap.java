package com.tsoft.civilization.entity.tilemap;

import com.tsoft.civilization.entity.tile.Tile;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class TileMap {

    private int width;
    private int height;
    private Tile[][] map;
}
