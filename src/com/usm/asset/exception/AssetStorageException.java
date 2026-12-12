
package com.usm.asset.exception;

public class AssetStorageException extends RuntimeException {
    private final String errorCode;

    public AssetStorageException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
