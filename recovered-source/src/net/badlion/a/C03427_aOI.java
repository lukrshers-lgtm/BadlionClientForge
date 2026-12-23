/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.AbstractList;
import java.util.List;
import net.badlion.a.C02441_Ve;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03424_aOF;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class C03427_aOI
implements C02441_Ve {
    private final IInventory cUs;

    protected C03427_aOI(IInventory iInventory) {
        this.cUs = iInventory;
    }

    @Override
    @NotNull
    public List<C02444_Vh> getContents() {
        return new N04479_a();
    }

    @Override
    @NotNull
    public C02444_Vh cJ(int n) {
        ItemStack itemStack = this.cUs.getStackInSlot(n);
        return itemStack == null ? C03424_aOF.cUq : itemStack.getBadlionItemStack();
    }

    public String toString() {
        return "Inventory(wrappedInventory=" + this.cUs + ")";
    }

    protected class N04479_a
    extends AbstractList<C02444_Vh> {
        protected N04479_a() {
        }

        public C02444_Vh jv(int n) {
            ItemStack itemStack = C03427_aOI.this.cUs.getStackInSlot(n);
            return itemStack == null ? C03424_aOF.cUq : itemStack.getBadlionItemStack();
        }

        @Override
        public int size() {
            return C03427_aOI.this.cUs.getSizeInventory();
        }

        @Override
        public /* synthetic */ Object get(int n) {
            return this.jv(n);
        }
    }
}

