
package com.usm.asset.exception;

public class DuplicateSerialNumberException extends AssetStorageException {
    public DuplicateSerialNumberException(String serialNumber) {
        super("ERR_DUP_SN", "Gagal simpan: Serial Number '" 
            + serialNumber + "' sudah terdaftar di gudang!");
    }
}
