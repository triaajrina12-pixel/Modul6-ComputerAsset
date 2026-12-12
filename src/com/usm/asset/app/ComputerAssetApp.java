
package com.usm.asset.app;

import com.usm.asset.exception.AssetStorageException;
import com.usm.asset.external.LegacyWarehouseSystem;
import com.usm.asset.model.ComputerAsset;
import com.usm.asset.storage.AssetStorageService;
import com.usm.asset.storage.AuditLogAssetDecorator;
import com.usm.asset.storage.DatabaseAssetStorage;
import com.usm.asset.storage.LegacyWarehouseAdapter;
import com.usm.asset.storage.HighValueAssetApprovalDecorator;

import java.math.BigDecimal;
import java.util.List;

public class ComputerAssetApp {

    public static void main(String[] args) {

        // Database modern dengan Decorator Approval dan Audit
        AssetStorageService dbStorageWithAudit =
            new HighValueAssetApprovalDecorator(
                new AuditLogAssetDecorator(
                    new DatabaseAssetStorage(), "Admin_Lab_USM"
                )
            );

        // Sistem gudang lama dengan Adapter dan Decorator
        AssetStorageService legacyStorageWithAudit =
            new AuditLogAssetDecorator(
                new LegacyWarehouseAdapter(
                    new LegacyWarehouseSystem()
                ), "Admin_Gudang"
            );

        // Data aset komputer
        List<ComputerAsset> asetMasuk = List.of(

            new ComputerAsset(
                "SN-MBP-001",
                "MacBook Pro 14 M1 Pro",
                "LAPTOP",
                "RAK-A1",
                new BigDecimal("24500000")
            ),

            new ComputerAsset(
                "SN-PC-002",
                "Dell OptiPlex 7090",
                "DESKTOP",
                "RAK-B2",
                new BigDecimal("12000000")
            ),

            new ComputerAsset(
                "SN-MBP-001",
                "MacBook Pro 14 Duplikat",
                "LAPTOP",
                "RAK-A1",
                new BigDecimal("24500000")
            ),

            new ComputerAsset(
                "SN-SRV-003",
                "Lenovo ThinkSystem SR650",
                "SERVER",
                "RAK-PENUH",
                new BigDecimal("65000000")
            ),

            new ComputerAsset(
                "",
                "Acer Aspire",
                "LAPTOP",
                "RAK-C1",
                new BigDecimal("8000000")
            )
        );

        System.out.println(
            "=== SIMULASI WORKFLOW PENYIMPANAN ASET KOMPUTER ==="
        );

        for (ComputerAsset asset : asetMasuk) {

            System.out.println(
                "\n--------------------------------------------------"
            );

            try {
                dbStorageWithAudit.storeAsset(asset);
                legacyStorageWithAudit.storeAsset(asset);

            } catch (AssetStorageException e) {

                System.err.println(
                    "[ALERT " + e.getErrorCode() + "] "
                    + e.getMessage()
                );
            }
        }
    }
}
