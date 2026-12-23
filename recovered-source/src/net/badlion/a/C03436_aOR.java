/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Lists
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C03424_aOF;
import net.badlion.a.C03427_aOI;
import net.badlion.a.C03437_aOS;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class C03436_aOR
extends C03427_aOI
implements C02446_Vj {
    public static final Function<ItemStack, C02444_Vh> cUB = new C03437_aOS();
    private final InventoryPlayer cUC;

    public C03436_aOR(InventoryPlayer inventoryPlayer) {
        super(inventoryPlayer);
        this.cUC = inventoryPlayer;
    }

    @Override
    @NotNull
    public List<C02444_Vh> getContents() {
        return Lists.transform(Arrays.asList(this.cUC.mainInventory), cUB);
    }

    @Override
    @NotNull
    public List<C02444_Vh> abl() {
        return Lists.transform(Arrays.asList(this.cUC.armorInventory), cUB);
    }

    @Override
    @NotNull
    public C02444_Vh abn() {
        ItemStack itemStack = this.cUC.getCurrentItem();
        return itemStack == null ? C03424_aOF.cUq : itemStack.getBadlionItemStack();
    }

    @Override
    public int abo() {
        return this.cUC.currentItem;
    }

    @Override
    @NotNull
    public C02444_Vh cS(int n) {
        ItemStack itemStack = this.cUC.armorInventory[n];
        if (itemStack == null) {
            return C03424_aOF.cUq;
        }
        return itemStack.getBadlionItemStack();
    }

    @Override
    @NotNull
    public C02444_Vh abm() {
        return C03424_aOF.cUq;
    }

    @Override
    @NotNull
    public C02444_Vh abk() {
        ItemStack itemStack = this.cUC.getItemStack();
        return itemStack == null ? C03424_aOF.cUq : itemStack.getBadlionItemStack();
    }
}

