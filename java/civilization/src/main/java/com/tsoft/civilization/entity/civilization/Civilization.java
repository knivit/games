package com.tsoft.civilization.entity.civilization;

import com.tsoft.civilization.entity.city.City;
import com.tsoft.civilization.entity.nation.Nation;
import lombok.Data;

import java.util.List;

@Data
public class Civilization {

    private Nation nation;
    private List<City> cities;
}
