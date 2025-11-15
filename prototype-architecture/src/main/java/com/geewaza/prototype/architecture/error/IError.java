package com.geewaza.prototype.architecture.error;

public interface IError {

    Integer getCode();
    ErrorGroup getErrorGroup();
    String getSubCode();
    String getMessage();

    default String getErrorCode() {
        return getErrorGroup().toString() + "_" + getSubCode();
    }

}
