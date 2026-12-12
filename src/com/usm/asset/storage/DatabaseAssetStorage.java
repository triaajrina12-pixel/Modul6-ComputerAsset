
package com.usm.asset.storage;

import com.usm.asset.exception.DuplicateSerialNumberException;
import com.usm.asset.exception.WarehouseCapacityFullException;
import com.usm.asset.exception.InvalidAssetDataException;
import com.usm.asset.model.ComputerAsset;

import java.util.HashSet;
import java.util.Set;

public class DatabaseAssetStorage implements AssetStorageService {

    private final Set<String> registeredSerials = new HashSet<>();

    @Override
    public void storeAsset(ComputerAsset asset) {

        // Validasi Serial Number kosong
        if (asset.serialNumber() == null ||
            asset.serialNumber().isBlank()) {

            throw new InvalidAssetDataException(
                "Serial Number tidak boleh kosong!"
            );
        }

        // Cek Serial Number duplikat
        if (registeredSerials.contains(asset.serialNumber())) {
            throw new DuplicateSerialNumberException(asset.serialNumber());
        }

        // Cek kapasitas rak
        if ("RAK-PENUH".equalsIgnoreCase(asset.rackLocation())) {
            throw new WarehouseCapacityFullException(asset.rackLocation());
        }

        registeredSerials.add(asset.serialNumber());

        System.out.println("[DB INVENTORY] Aset tersimpan: "
            + asset.brandModel()
            + " (SN: " + asset.serialNumber()
            + ") di " + asset.rackLocation());
    }
}
