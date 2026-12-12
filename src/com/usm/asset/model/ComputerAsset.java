
package com.usm.asset.model;

import java.math.BigDecimal;

public record ComputerAsset(
    String serialNumber,
    String brandModel,
    String category,
    String rackLocation,
    BigDecimal purchasePrice
) {}
