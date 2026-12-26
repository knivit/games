package com.tsoft.civilization.entity.terrain.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.terrain.Terrain;
import com.tsoft.civilization.entity.terrain.TerrainCatalog;
import com.tsoft.civilization.entity.terrain.TerrainJson;

public class CreateTerrainAction {

    private static final String UNKNOWN_TERRAIN = "Unknown terrain";

    public static ActionResult<Terrain> createTerrain(String terrainName) {
        TerrainJson json = TerrainCatalog.getByName(terrainName);
        if (json == null) {
            return ActionResult.fail(UNKNOWN_TERRAIN);
        }

        Terrain terrain = new Terrain()
            .setName(json.getName());

        return ActionResult.success(terrain);
    }
}
