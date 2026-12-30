package com.tsoft.civilization.entity.worldsize;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class WorldSize {

    private int width;
    private int height;
}
