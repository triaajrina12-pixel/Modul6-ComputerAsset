
package com.usm.asset.exception;

public class InvalidAssetDataException extends AssetStorageException {

    public InvalidAssetDataException(String message) {
        super("ERR_INVALID_DATA", message);
    }
}
