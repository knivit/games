package com.tsoft.civilization.entity.tilemapgenerator;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class TileMapGeneratorOptions {

    private int width;
    private int height;
    private String textMapFileName;
}
