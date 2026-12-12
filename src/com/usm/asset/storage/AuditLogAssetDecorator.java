
package com.usm.asset.storage;

import com.usm.asset.model.ComputerAsset;
import java.time.LocalDateTime;

public class AuditLogAssetDecorator implements AssetStorageService {

    private final AssetStorageService wrappedStorage;
    private final String picAdmin;

    public AuditLogAssetDecorator(
        AssetStorageService wrappedStorage, String picAdmin) {
        this.wrappedStorage = wrappedStorage;
        this.picAdmin = picAdmin;
    }

    @Override
    public void storeAsset(ComputerAsset asset) {

        System.out.println("[AUDIT START] Admin '" + picAdmin
            + "' input SN: " + asset.serialNumber()
            + " pada " + LocalDateTime.now());

        wrappedStorage.storeAsset(asset);

        System.out.println("[AUDIT END] Selesai mencatat SN: "
            + asset.serialNumber());
    }
}
