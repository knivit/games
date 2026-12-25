package com.tsoft.civilization.entity.building;

import com.tsoft.civilization.entity.HasName;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class Building implements HasName {

    private String name;
}
