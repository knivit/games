package com.tsoft.dune2.include;

public class Multichar {

    private static int FOURCC(char A, char B, char C, char D) {
        return ((A << 24) | (B << 16) | (C << 8) | D);
    }

    public static int CC_BLDG = FOURCC('B','L','D','G');
    public static int CC_CAT  = FOURCC('C','A','T',' ');
    public static int CC_DATA = FOURCC('D','A','T','A');
    public static int CC_EVNT = FOURCC('E','V','N','T');
    public static int CC_FORM = FOURCC('F','O','R','M');
    public static int CC_INFO = FOURCC('I','N','F','O');
    public static int CC_MAP  = FOURCC('M','A','P',' ');
    public static int CC_NAME = FOURCC('N','A','M','E');
    public static int CC_ORDR = FOURCC('O','R','D','R');
    public static int CC_PLYR = FOURCC('P','L','Y','R');
    public static int CC_RPAL = FOURCC('R','P','A','L');
    public static int CC_RTBL = FOURCC('R','T','B','L');
    public static int CC_SCEN = FOURCC('S','C','E','N');
    public static int CC_SINF = FOURCC('S','I','N','F');
    public static int CC_SSET = FOURCC('S','S','E','T');
    public static int CC_TEAM = FOURCC('T','E','A','M');
    public static int CC_TEXT = FOURCC('T','E','X','T');
    public static int CC_UNIT = FOURCC('U','N','I','T');
    public static int CC_XMID = FOURCC('X','M','I','D');

    /* OpenDUNE extensions. */
    public static int CC_ODUN = FOURCC('O','D','U','N');  /* OpenDUNE Unit New. */
}
