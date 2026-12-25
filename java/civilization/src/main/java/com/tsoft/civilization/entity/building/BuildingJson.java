package com.tsoft.civilization.entity.building;

import com.tsoft.civilization.entity.HasName;
import lombok.Data;

import java.util.List;

@Data
public class BuildingJson implements HasName {

    private String name;
    private Boolean isNationalWonder;
    private Integer production;
    private Integer science;
    private Integer gold;
    private Integer culture;
    private Integer cityStrength;
    private Integer cost;
    private List<String> uniques;
}
