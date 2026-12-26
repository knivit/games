package com.tsoft.civilization.entity.nation.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.nation.Nation;
import com.tsoft.civilization.entity.nation.NationCatalog;
import com.tsoft.civilization.entity.nation.NationJson;

public class CreateNationAction {

    private static final ActionResult<Nation> INVALID_NATION_NAME = ActionResult.fail("Invalid nation name");

    public static ActionResult<Nation> createNation(String nationName) {
        NationJson json = NationCatalog.getByName(nationName);
        if (json == null) {
            return INVALID_NATION_NAME;
        }

        Nation nation = new Nation()
            .setName(json.getName());

        return ActionResult.success(nation);
    }
}
