package com.tsoft.civilization.entity.terrain;

import com.tsoft.civilization.entity.HasName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class TerrainJson implements HasName {

    private String name;
    private String type;
    private Integer food;
    private Integer production;
    private Integer movementCost;
    private byte[] RGB;
    private List<String> uniques;
}
