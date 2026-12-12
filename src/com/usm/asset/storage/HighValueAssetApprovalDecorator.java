
package com.usm.asset.storage;

import com.usm.asset.model.ComputerAsset;
import java.math.BigDecimal;

public class HighValueAssetApprovalDecorator implements AssetStorageService {

    private final AssetStorageService wrappedStorage;

    public HighValueAssetApprovalDecorator(AssetStorageService wrappedStorage) {
        this.wrappedStorage = wrappedStorage;
    }

    @Override
    public void storeAsset(ComputerAsset asset) {

        if (asset.purchasePrice().compareTo(
                new BigDecimal("20000000")) > 0) {

            System.out.println(
                "[APPROVAL REQUIRED] Membutuhkan persetujuan Kepala Lab IT"
            );
        }

        wrappedStorage.storeAsset(asset);
    }
}
