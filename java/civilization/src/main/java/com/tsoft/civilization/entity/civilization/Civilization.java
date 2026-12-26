package com.tsoft.civilization.entity.civilization;

import com.tsoft.civilization.entity.city.City;
import com.tsoft.civilization.entity.nation.Nation;
import com.tsoft.civilization.entity.unit.Unit;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Map;

@Data
@Accessors(chain = true)
public class Civilization {

    private Nation nation;
    private Map<String, City> cities;
    private Map<String, Unit> units;
}
