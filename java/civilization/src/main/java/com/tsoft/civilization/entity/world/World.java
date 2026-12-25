package com.tsoft.civilization.entity.world;

import com.tsoft.civilization.entity.civilization.Civilization;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Map;

@Data
@Accessors(chain = true)
public class World {

    private int year;
    private Map<String, Civilization> civilizations;
}
