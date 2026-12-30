package com.tsoft.civilization.entity.game;

import com.tsoft.civilization.entity.civilization.Civilization;
import com.tsoft.civilization.entity.world.World;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Map;

@Data
@Accessors(chain = true)
public class Game {

    private World world;
    private Map<String, Civilization> civilizations;
}
