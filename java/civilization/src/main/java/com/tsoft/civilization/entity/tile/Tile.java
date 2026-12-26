package com.tsoft.civilization.entity.tile;

import com.tsoft.civilization.entity.terrain.Terrain;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@EqualsAndHashCode(of = { "x", "y" })
public class Tile {

    private int x;
    private int y;
    private Terrain terrain;
}
