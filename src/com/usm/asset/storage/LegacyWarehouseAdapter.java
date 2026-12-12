
package com.usm.asset.storage;

import com.usm.asset.external.LegacyWarehouseSystem;
import com.usm.asset.model.ComputerAsset;

public class LegacyWarehouseAdapter implements AssetStorageService {

    private final LegacyWarehouseSystem legacySystem;

    public LegacyWarehouseAdapter(LegacyWarehouseSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public void storeAsset(ComputerAsset asset) {

        String deskripsi = asset.category() + " - "
            + asset.brandModel()
            + " (Rp" + asset.purchasePrice() + ")";

        int status = legacySystem.simpanBarangGudang(
            asset.serialNumber(), deskripsi, asset.rackLocation()
        );

        if (status != 200) {
            throw new RuntimeException("Gagal sinkronisasi ke Legacy ERP");
        }
    }
}
