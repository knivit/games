package com.tsoft.civilization.entity.world;

import com.tsoft.civilization.entity.tile.Tile;
import com.tsoft.civilization.entity.tilemap.TileMap;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class World {

    private TileMap tileMap;
}
