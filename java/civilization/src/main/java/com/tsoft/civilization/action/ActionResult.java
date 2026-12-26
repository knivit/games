package com.tsoft.civilization.action;

import lombok.Getter;

@Getter
public class ActionResult<T> {

    public static final ActionResult<?> SUCCESS_RESULT = ActionResult.success(null);

    private boolean failed;
    private String msg;
    private T res;

    public static <T> ActionResult<T> success(T res) {
        ActionResult<T> result = new ActionResult<>();
        result.res = res;
        return result;
    }

    public static <T> ActionResult<T> fail(ActionResult<?> res) {
        return fail(res.msg);
    }

    public static <T> ActionResult<T> fail(String msg) {
        ActionResult<T> result = new ActionResult<>();
        result.failed = true;
        result.msg = msg;
        return result;
    }
}
