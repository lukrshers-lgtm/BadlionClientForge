/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02441_Ve;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C03424_aOF;
import net.badlion.a.C03427_aOI;
import net.badlion.a.C03436_aOR;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class C03439_aOU
implements C02448_Vl {
    private final Slot cUE;
    private C02441_Ve cUF;

    public C03439_aOU(Slot slot) {
        this.cUE = slot;
    }

    @Override
    public int kX() {
        return this.cUE.slotNumber;
    }

    @Override
    public int abt() {
        return this.cUE.slotIndex;
    }

    @Override
    public C02441_Ve abu() {
        if (this.cUF == null) {
            this.cUF = this.cUE.inventory instanceof InventoryPlayer ? new C03436_aOR((InventoryPlayer)this.cUE.inventory) : new C03427_aOI(this.cUE.inventory);
        }
        return this.cUF;
    }

    @Override
    public int getX() {
        return this.cUE.xDisplayPosition;
    }

    @Override
    public int getY() {
        return this.cUE.yDisplayPosition;
    }

    @Override
    public boolean abv() {
        return this.cUE.getHasStack();
    }

    @Override
    public C02444_Vh la() {
        if (this.cUE.getStack() == null) {
            return C03424_aOF.cUq;
        }
        return this.cUE.getStack().getBadlionItemStack();
    }

    @Override
    public int n(C02444_Vh c02444_Vh) {
        return this.cUE.getItemStackLimit((ItemStack)c02444_Vh.aaW());
    }
}

