package com.geewaza.prototype.architecture.error;

public enum CommonError implements IError {

    BAD_REQUEST(400, "Invalid request parameters"),
    UNAUTHORIZED_ACCESS(401,"Authorization verification failed"),
    FORBIDDEN_ACCESS(400,"Access denied"),
    RESOURCE_NOT_FOUND(400,"Resource not found"),
    SYSTEM_INTERNAL_ERROR(400,"System error"),
    GATEWAY_ERROR(400,"Gateway error"),
    SERVER_NOT_AVAILABLE(400,"Service unavailable"),

    // file related errors
    FILE_NOT_EXIST(400,"Provided file {0} does not exist"),
    READ_FILE_FAILED(400,"Something goes wrong when reading file {0}"),
    WRITE_FILE_FAILED(400,"Something goes wrong when writing file {0}"),
    FILE_READING_ERROR(400,"Reading File {0} with errors"),
    PROCESS_JSON_FAILED(400,"Something goes wrong when processing json with data {0}"),

    // other errors
    NULL_OBJECT(400,"Fail to handle null Object {0}"),
    INVALID_OBJECT_TYPE(400,"Object type {0} does not match"),
    MAP_KEY_NOT_EXIST(400,"Fail to get key {0} from map"),
    NO_MATCHED_BUSINESS_TYPE(400,"Provided business type {0} is not found"),
    ILLEGAL_BUSINESS_RULE(400,"Provided business rule {0} is not valid"),
    ILLEGAL_DATA_DICTIONARY(400,"Provided data dictionary {0} is not valid"),
    NUMBER_ERROR(400,"Error occur when handling number {0}"),
    LOCK_FAILED(400,"The lock is occupied, please submit later!"),
    VALIDATION_FAILED(400,"Fail to validate some data"),
    ;

    private final Integer code;

    private final String message;

    CommonError(int code, String message) {
        this.code = code;
        this.message = message;
    }

    @Override
    public Integer getCode() {
        return this.code;
    }

    @Override
    public ErrorGroup getErrorGroup() {
        return ErrorGroup.COMMON;
    }

    @Override
    public String getMessage() {
        return this.message;
    }

    @Override
    public String getSubCode() {
        return this.name();
    }

}
