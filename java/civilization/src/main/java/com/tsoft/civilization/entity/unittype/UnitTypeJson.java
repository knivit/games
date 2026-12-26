package com.tsoft.civilization.entity.unittype;

import com.tsoft.civilization.entity.HasName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class UnitTypeJson implements HasName {

    private String name;
    private String movementType;
    private List<String> uniques;
}
