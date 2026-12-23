/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C04083_ait;
import net.minecraft.inventory.IInvBasic;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;

public class C03607_aU
implements IInvBasic {
    @Override
    public void onInventoryChanged(InventoryBasic inventoryBasic) {
        ArrayList<C02444_Vh> arrayList = new ArrayList<C02444_Vh>();
        for (int i = 0; i < inventoryBasic.getSizeInventory(); ++i) {
            ItemStack itemStack = inventoryBasic.getStackInSlot(i);
            if (itemStack != null) {
                arrayList.add(itemStack.getBadlionItemStack());
                continue;
            }
            arrayList.add(null);
        }
        C04083_ait.bhQ.aw(arrayList);
    }
}

