package com.tsoft.civilization.entity.worldyear.action;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.worldyear.WorldYear;

import static com.tsoft.civilization.action.ActionResult.SUCCESS_RESULT;

public class StepYearAction {

    public static ActionResult<?> stepYear(WorldYear worldYear) {
        int year = worldYear.getYear() + 1;
        worldYear.setYear(year);
        return SUCCESS_RESULT;
    }
}
