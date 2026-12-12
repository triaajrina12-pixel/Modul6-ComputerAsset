
package com.usm.asset.exception;

public class WarehouseCapacityFullException extends AssetStorageException {
    public WarehouseCapacityFullException(String rackLocation) {
        super("ERR_RACK_FULL", "Rak penyimpanan '" 
            + rackLocation + "' sudah penuh!");
    }
}
