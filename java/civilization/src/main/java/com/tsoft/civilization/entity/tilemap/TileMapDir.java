package com.tsoft.civilization.entity.tilemap;

public class TileMapDir {

    public static final int[] EVEN_X_DIRS = new int[] { -1, 0, 1, 0, -1, -1 };
    public static final int[] EVEN_Y_DIRS = new int[] { -1, -1, 0, 1, 1, 0 };

    public static final int[] ODD_X_DIRS = new int[] { 0, 1, 1, 1, 0, -1 };
    public static final int[] ODD_Y_DIRS = new int[] { -1, -1, 0, 1, 1, 0 };
}
