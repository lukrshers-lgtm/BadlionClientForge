/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02437_Va;
import net.badlion.a.C03422_aOD;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;

public class C03421_aOC
extends C03422_aOD
implements C02437_Va {
    private final ContainerChest cUn;

    public C03421_aOC(ContainerChest containerChest) {
        super(containerChest);
        this.cUn = containerChest;
    }

    @Override
    public int ZV() {
        return 9 - this.cUn.getLowerChestInventory().getSizeInventory();
    }

    @Override
    public String ZR() {
        IInventory iInventory = this.cUn.getLowerChestInventory();
        if (iInventory.hasCustomName()) {
            return iInventory.getDisplayName().getUnformattedText();
        }
        return null;
    }

    @Override
    public int ZS() {
        return this.cUn.getLowerChestInventory().getSizeInventory();
    }
}

