/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Lists
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.input.Keyboard
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.List;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C03423_aOE;
import net.badlion.a.C03424_aOF;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerBeacon;
import net.minecraft.inventory.ContainerFurnace;
import net.minecraft.inventory.ContainerHopper;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

public class C03422_aOD
implements C02438_Vb {
    private final Container cUo;

    public C03422_aOD(Container container) {
        this.cUo = container;
    }

    @Override
    public boolean ZT() {
        return this.cUo instanceof GuiContainerCreative.ContainerCreative;
    }

    @Override
    public boolean ZU() {
        return this.cUo instanceof ContainerPlayer;
    }

    @Override
    public int ZV() {
        if (this.cUo instanceof ContainerHopper) {
            return 4;
        }
        if (this.cUo instanceof ContainerFurnace) {
            return 6;
        }
        if (this.cUo instanceof ContainerBeacon) {
            return 8;
        }
        return 0;
    }

    @Override
    public int ZW() {
        return this.cUo.inventorySlots.size();
    }

    @Override
    @NotNull
    public C02444_Vh cJ(int n) {
        Slot slot = this.cUo.getSlot(n);
        if (slot == null) {
            return C03424_aOF.cUq;
        }
        ItemStack itemStack = slot.getStack();
        return itemStack != null ? itemStack.getBadlionItemStack() : C03424_aOF.cUq;
    }

    @Override
    public C02448_Vl cK(int n) {
        Slot slot = this.cUo.getSlot(n);
        return slot != null ? slot.getBadlionSlot() : null;
    }

    @Override
    @NotNull
    public List<C02444_Vh> getContents() {
        return Lists.transform(this.cUo.getInventory(), (Function)new C03423_aOE(this));
    }

    @Override
    public void ZX() {
        Keyboard.enableRepeatEvents((boolean)true);
    }
}

