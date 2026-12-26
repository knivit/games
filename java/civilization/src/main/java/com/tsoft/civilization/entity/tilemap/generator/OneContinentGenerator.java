package com.tsoft.civilization.entity.tilemap.generator;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.terrain.Terrain;
import com.tsoft.civilization.entity.tile.Tile;
import com.tsoft.civilization.entity.tilemap.TileMap;
import com.tsoft.civilization.entity.tilemap.TileMapGenerator;

import static com.tsoft.civilization.entity.terrain.action.CreateTerrainAction.createTerrain;
import static com.tsoft.civilization.entity.tile.action.GenerateTileAction.createTile;

public class OneContinentGenerator implements TileMapGenerator {

    public static final TileMapGenerator ONE_CONTINENT_GENERATOR = new OneContinentGenerator();

    @Override
    public ActionResult<TileMap> generate(int width, int height) {
        Tile[][] map = new Tile[width][height];

        for (int y = 0; y < height; y ++) {
            for (int x = 0; x < width; x ++) {
                ActionResult<Terrain> createTerrainResult = createTerrain("Grassland");
                if (createTerrainResult.isFailed()) {
                    return ActionResult.fail(createTerrainResult);
                }
                Terrain terrain = createTerrainResult.getRes();

                ActionResult<Tile> createTileResult = createTile(x, y, terrain);
                if (createTileResult.isFailed()) {
                    return ActionResult.fail(createTileResult);
                }
                Tile tile = createTileResult.getRes();

                map[x][y] = tile;
            }
        }

        TileMap tileMap = new TileMap()
            .setWidth(width)
            .setHeight(height)
            .setMap(map);

        return ActionResult.success(tileMap);
    }

    private OneContinentGenerator() { }
}
