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

    public Tile getTile(int x, int y) {
        if (x < 0) {
            throw new IllegalArgumentException("x must be >= 0");
        }

        if (x >= width) {
            throw new IllegalArgumentException("x must be < " + width);
        }

        if (y < 0) {
            throw new IllegalArgumentException("y must be >= 0");
        }

        if (y >= height) {
            throw new IllegalArgumentException("y must be < " + height);
        }

        return map[x][y];
    }
}
