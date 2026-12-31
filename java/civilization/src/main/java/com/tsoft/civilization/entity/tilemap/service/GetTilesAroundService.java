package com.tsoft.civilization.entity.tilemap.service;

import com.tsoft.civilization.entity.tile.Tile;
import com.tsoft.civilization.entity.tilemap.TileMap;
import com.tsoft.civilization.entity.tilemap.struct.TileMapBordersToCenterStream;

import java.util.ArrayList;
import java.util.List;

public class GetTilesAroundService {

    // Doesn't include the given tile
    public static List<Tile> getTilesAround(TileMap tileMap, Tile center, int radius) {
        List<Tile> tiles = new ArrayList<>();
        if (radius == 0) {
            return tiles;
        }

        TileMapBordersToCenterStream tilesStream = new TileMapBordersToCenterStream(tileMap, center, radius);

        Tile tile;
        while ((tile = tilesStream.getNextTile()) != null) {
            tiles.add(tile);
        }

        return tiles;
    }
}
