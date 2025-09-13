package com.myblog.backend.common;

public enum ServiceResultEnum {
    SAME_LOGIN_NAME_EXIST(406, "用户名已存在！"),
    LOGIN_NAME_NOT_EXIST(404, "用户名不存在！"),
    USER_NOT_EXIST(404, "用户不存在！"),
    PASSWORD_ERROR(406, "密码错误！"),
    USER_UPDATE_FAILED(406, "用户信息更新失败！"),
    USER_NOT_LOGIN(401, "用户未登录！"),
    USER_NO_AUTH(403, "无权访问！"),

    POST_NOT_FOUND(404, "文章未找到！"),
    POST_DELETE_FAILED(406, "文章删除失败！"),
    POST_INSERT_FAILED(406, "文章发布失败！"),

    COMMENT_NOT_FOUND(404, "评论未找到！"),
    COMMENT_DELETE_FAILED(406, "评论删除失败！"),
    COMMENT_CREATE_FAILED(406, "评论发布失败！");

    private int resultCode;
    private String result;

    ServiceResultEnum(int resultCode, String result) {
        this.resultCode = resultCode;
        this.result = result;
    }

    // --- Getter ---
    public int getResultCode() {
        return resultCode;
    }

    public String getResult() {
        return result;
    }
}
