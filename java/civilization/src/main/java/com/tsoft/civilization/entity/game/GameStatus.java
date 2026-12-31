package com.tsoft.civilization.entity.game;

import com.tsoft.civilization.entity.civilization.CivilizationStatus;
import com.tsoft.civilization.entity.world.WorldStatus;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Map;

@Data
@Accessors(chain = true)
public class GameStatus {

    private WorldStatus worldStatus;
    private Map<String, CivilizationStatus> civilizationStatuses;
}
