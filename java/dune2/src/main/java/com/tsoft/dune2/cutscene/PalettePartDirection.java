package com.tsoft.dune2.cutscene;

public class PalettePartDirection {

    public static int PPD_STOPPED = 0;        /*!< Not changing. */
    public static int PPD_TO_NEW_PALETTE = 1; /*!< Modifying towards #s_palettePartTarget */
    public static int PPD_TO_BLACK = 2;       /*!< Modifying towards all black. */
}
