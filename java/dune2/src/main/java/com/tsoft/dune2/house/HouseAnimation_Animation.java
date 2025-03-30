package com.tsoft.dune2.house;

/**
 * The information for a single animation frame in House Animation. It is part
 *  of an array that stops when duration is 0.
 */
public class HouseAnimation_Animation {
	public String string;           /* Name of the WSA for this animation. */
    public int duration;            /* Duration of this animation (in 1/10th sec). */
    public int frameCount;          /* Amount of frames in this animation. */
    public int flags;               /* Flags of the animation. */
}
