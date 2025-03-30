package com.tsoft.dune2.house;

/**
 * Subtitle information part of House Information. It is part of an array that
 *  stops when stringID is 0xFFFF.
 */
public class HouseAnimation_Subtitle {
    public int stringID;                       /* StringID for the subtitle. */
    public int colour;                         /* Colour of the subtitle. */
    public int animationID;                    /* To which AnimationID this Subtitle belongs. */
    public int top;                            /* The top of the subtitle, in pixels. */
    public int waitFadein;                     /* How long to wait before we fadein this Subtitle. */
    public int paletteFadein;                  /* How many ticks the palette update should take when appearing. */
    public int waitFadeout;                    /* How long to wait before we fadeout this Subtitle. */
    public int paletteFadeout;                 /* How many ticks the palette update should take when disappearing. */
}
