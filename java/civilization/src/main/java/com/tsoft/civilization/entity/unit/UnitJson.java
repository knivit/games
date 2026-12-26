package com.tsoft.civilization.entity.unit;

import com.tsoft.civilization.entity.HasName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class UnitJson implements HasName {

    private String name;
    private String unitType;
    private Integer movement;
    private Integer strength;
    private Integer rangedStrength;
    private Integer range;
    private Integer interceptRange;
    private Integer cost;
    private String requiredTech;
    private String requiredResource;
    private String upgradesTo;
    private List<String> uniques;
    private String attackSound;
}
