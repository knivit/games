package com.tsoft.civilization.entity.tilemap.service;

import static com.tsoft.civilization.entity.tilemap.TileMapDir.*;

public class TileMapDirService {

    public static int[] getXDirs(int y) {
        if ((y % 2) == 0) {
            return EVEN_X_DIRS;
        }
        return ODD_X_DIRS;
    }

    public static int[] getYDirs(int y) {
        if ((y % 2) == 0) {
            return EVEN_Y_DIRS;
        }
        return ODD_Y_DIRS;
    }
}
