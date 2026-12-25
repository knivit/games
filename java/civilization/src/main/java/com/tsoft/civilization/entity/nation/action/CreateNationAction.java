package com.tsoft.civilization.entity.nation.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.nation.Nation;
import com.tsoft.civilization.entity.nation.NationCatalog;
import com.tsoft.civilization.entity.nation.NationJson;
import com.tsoft.civilization.entity.world.World;

import static com.tsoft.civilization.entity.nation.helper.IsNationExists.isNationExists;

public class CreateNationAction {

    private static final ActionResult<Nation> NATION_ALREADY_EXISTS = ActionResult.fail("Nation already exists");
    private static final ActionResult<Nation> INVALID_NATION_NAME = ActionResult.fail("Invalid nation name");

    public static ActionResult<Nation> createNation(String nationName, World world) {
        if (isNationExists(nationName, world)) {
            return NATION_ALREADY_EXISTS;
        }

        NationJson json = NationCatalog.getByName(nationName);
        if (json == null) {
            return INVALID_NATION_NAME;
        }

        Nation nation = new Nation()
            .setName(json.getName());

        return ActionResult.success(nation);
    }
}
