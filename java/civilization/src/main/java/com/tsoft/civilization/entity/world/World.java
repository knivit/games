package com.tsoft.civilization.entity.world;

import com.tsoft.civilization.entity.tilemap.TileMap;
import com.tsoft.civilization.entity.worldsize.WorldSize;
import com.tsoft.civilization.entity.worldyear.WorldYear;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class World {

    private boolean finished;
    private WorldYear worldYear;
    private TileMap tileMap;
}
