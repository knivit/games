package com.tsoft.civilization.entity.tilemapgenerator.generator;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.terrain.Terrain;
import com.tsoft.civilization.entity.tile.Tile;
import com.tsoft.civilization.entity.tilemap.TileMap;
import com.tsoft.civilization.entity.tilemapgenerator.TileMapGenerator;
import com.tsoft.civilization.entity.tilemapgenerator.TileMapGeneratorOptions;
import com.tsoft.civilization.utils.json.JsonLoader;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.tsoft.civilization.action.ActionResult.SUCCESS_RESULT;
import static com.tsoft.civilization.entity.terrain.action.CreateTerrainAction.createTerrain;
import static com.tsoft.civilization.entity.tile.action.GenerateTileAction.createTile;

public class TextMapGenerator implements TileMapGenerator {

    public static final TextMapGenerator TEXT_MAP_GENERATOR = new TextMapGenerator();

    private static final Map<Character, String> TILE_CODES = new HashMap<>();

    static {
        // base tiles
        TILE_CODES.put('.', "Ocean");
        TILE_CODES.put('d', "Desert");
        TILE_CODES.put('g', "Grassland");
        TILE_CODES.put('l', "Lakes");
        TILE_CODES.put('p', "Plains");
        TILE_CODES.put('s', "Snow");
        TILE_CODES.put('t', "Tundra");
        TILE_CODES.put('M', "Mountain");
        TILE_CODES.put(',', "Coast");

        // terrain features
        TILE_CODES.put('i', "Ice");
        TILE_CODES.put('a', "Atoll");
        TILE_CODES.put('F', "Fallout");
        TILE_CODES.put('n', "Flood plains");
        TILE_CODES.put('f', "Forest");
        TILE_CODES.put('h', "Hill");
        TILE_CODES.put('j', "Jungle");
        TILE_CODES.put('m', "Marsh");
        TILE_CODES.put('o', "Oasis");
        TILE_CODES.put('r', "River");
    }

    @Override
    public ActionResult<TileMap> generate(TileMapGeneratorOptions options) {
        if (options.getTextMapFileName() == null) {
            throw new IllegalArgumentException("textMapFileName can't be empty");
        }

        List<String> lines;
        try {
            URI fileName = JsonLoader.class.getResource(options.getTextMapFileName()).toURI();
            lines = Files.lines(Paths.get(fileName), StandardCharsets.UTF_8).toList();
        } catch (Exception ex) {
            throw new IllegalStateException(ex);
        }

        int layerCount = 1;
        int width = (lines.get(1).length() - 2) / 2;
        int height = lines.size() / layerCount - 2;

        Tile[][] tiles = new Tile[width][height];
        for (int layer = 0; layer < layerCount; layer ++) {
            for (int y = 2; y < lines.size() / layerCount; y ++) {
                ActionResult<?> res = generateLine(tiles, y - 2, lines.get(y * layerCount + layer), (layer == 0));
                if (res.isFailed()) {
                    return ActionResult.fail(res);
                }
            }
        }

        TileMap map = new TileMap()
            .setWidth(width)
            .setHeight(height)
            .setMap(tiles);

        return ActionResult.success(map);
    }

    private ActionResult<?> generateLine(Tile[][] tiles, int y, String line, boolean isTile) {
        int x = 0;
        int n = line.indexOf("|") + 1;
        if ((y % 2) == 1) {
            n ++;
        }

        for (; n < line.length(); n += 2, x ++) {
            char ch = line.charAt(n);

            String terrainName = TILE_CODES.get(ch);
            if (terrainName == null) {
                throw new IllegalStateException("Tile class doesn't defined for [" + ch + "] char");
            }

            if (isTile) {
                ActionResult<Terrain> createTerrainResult = createTerrain(terrainName);
                if (createTerrainResult.isFailed()) {
                    return ActionResult.fail(createTerrainResult);
                }
                Terrain terrain = createTerrainResult.getRes();

                ActionResult<Tile> createTileResult = createTile(x, y, terrain);
                if (createTileResult.isFailed()) {
                    return ActionResult.fail(createTileResult);
                }
                Tile tile = createTileResult.getRes();

                tiles[x][y] = tile;
                continue;
            }

            // for a feature layer, '.' char is a space marker
            if (ch == '.') {
                continue;
            }

            Tile tile = tiles[x][y];
            // todo add feature on then tile
        }

        return SUCCESS_RESULT;
    }
}
