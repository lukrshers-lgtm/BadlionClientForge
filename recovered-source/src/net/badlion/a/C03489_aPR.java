/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02507_Wr;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03434_aOP;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Slot;

public abstract class C03489_aPR
extends GuiScreen
implements C02508_Ws {
    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    @Override
    public boolean afL() {
        return false;
    }

    @Override
    public C02426_VP afM() {
        return null;
    }

    @Override
    public int afN() {
        return 0;
    }

    @Override
    public boolean afO() {
        return false;
    }

    @Override
    public boolean afP() {
        return false;
    }

    @Override
    public C02437_Va afQ() {
        return null;
    }

    @Override
    public C02507_Wr afR() {
        return null;
    }

    @Override
    public boolean afS() {
        return true;
    }

    @Override
    public void dp(int n) {
    }

    @Override
    public void L(int n, int n2, int n3) {
    }

    @Override
    public C02444_Vh bb(int n, int n2) {
        if (!(Minecraft.getMinecraft().currentScreen instanceof GuiContainer)) {
            return null;
        }
        GuiContainer guiContainer = (GuiContainer)Minecraft.getMinecraft().currentScreen;
        Slot slot = guiContainer.getSlotAtPosition(n, n2);
        if (slot != null && slot.getHasStack()) {
            return new C03434_aOP(slot.getStack());
        }
        return null;
    }

    @Override
    public C02448_Vl afT() {
        GuiScreen guiScreen = Minecraft.getMinecraft().currentScreen;
        if (!(guiScreen instanceof GuiContainer)) {
            return null;
        }
        GuiContainer guiContainer = (GuiContainer)guiScreen;
        if (guiContainer.theSlot == null) {
            return null;
        }
        return guiContainer.theSlot.getBadlionSlot();
    }

    @Override
    public void a(int n, int n2, List<String> list) {
        super.drawHoveringText(list, n, n2);
    }

    @Override
    public int getGuiLeft() {
        return -1;
    }

    @Override
    public int afU() {
        return -1;
    }

    @Override
    public Object afZ() {
        return this;
    }

    @Override
    public int dq(int n) {
        return 0;
    }
}

