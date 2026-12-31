package com.tsoft.civilization.entity.tilemap.struct;

import com.tsoft.civilization.entity.tile.Tile;
import com.tsoft.civilization.entity.tilemap.TileMap;
import com.tsoft.civilization.entity.tilemap.TileMapStream;

public class TileMapBordersToCenterStream extends TileMapStream {

    // Doesn't include the given tile
    //
    // radius = 1
    //      * *         : 2 = r + 1
    //     * X *        : 3 = 2 * r + 1
    //      * *         : 2
    //
    // radius = 2
    //      * * *       : 3 = r + 1
    //     * * * *      : 4 = r + 2
    //    * * X * *     : 5 = 2 * r + 1
    //     * * * *      : 4
    //      * * *       : 3
    //
    // radius = 3 etc
    //      * * * *     : 4 = r + 1             - min / cur
    //     * * * * *    : 5 = r + 2             - cur
    //    * * * * * *   : 6 = r + 3
    //   * * * X * * *  : 7 = 2 * r + 1         - max
    //    * * * * * *   : 6
    //     * * * * *    : 5
    //      * * * *     : 4                     - min

    private int pos = -1;
    private int min;
    private int cur;
    private int max;
    private int x;
    private int y;

    public TileMapBordersToCenterStream(TileMap tileMap, Tile center, int radius) {
        super(tileMap, center, radius);
    }

    @Override
    public Tile getNextTile() {
        // On first call, move to the upper-left corner of the given radius
        if (pos == -1) {
            min = radius + 1;
            cur = -min;
            pos = -cur;
            max = 2 * radius + 1;
            y = center.getY() - radius;
            x = center.getX() - ((y % 2) == 0 ? 0 : 1);
        } else {
            // Last tile in the current row, move to the next row
            if (pos == 0) {
                if (cur == min) {
                    return null;
                }

                cur --;

                // Is this an equator ?
                if (max == -cur) {
                    cur = max;
                }

                pos = (cur < 0 ? -cur : cur);
                y ++;
                x = x - pos / 2 - ((y % 2) == 0 ? 0 : 1);
            }
        }

        Tile tile = tileMap.getTile(x, y);
        pos --;
        x ++;

        return tile;
    }
}
