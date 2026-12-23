/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Future;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02452_Vp;
import net.badlion.a.C03492_aPU;
import net.badlion.a.C05743_pJ;
import net.badlion.a.C06227_yQ;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiShareToLan;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.resources.I18n;
import net.minecraft.realms.RealmsBridge;

public class C01933_M
extends C02452_Vp {
    private final Minecraft mc = Minecraft.getMinecraft();

    @Override
    public String cM() {
        return I18n.format("menu.returnToGame", new Object[0]);
    }

    @Override
    public String getOptions() {
        return I18n.format("menu.options", new Object[0]);
    }

    @Override
    public void cN() {
        this.mc.displayGuiScreen(new GuiStats(this.cU(), this.mc.thePlayer.getStatFileWriter()));
    }

    @Override
    public void cO() {
        this.mc.displayGuiScreen(new GuiAchievements(this.cU(), this.mc.thePlayer.getStatFileWriter()));
    }

    @Override
    public void cP() {
        this.mc.displayGuiScreen(new GuiShareToLan(this.cU()));
    }

    @Override
    public void cQ() {
        this.mc.displayGuiScreen(new GuiOptions(this.cU(), this.mc.gameSettings));
    }

    @Override
    public void cR() {
        this.mc.displayGuiScreen(null);
        this.mc.setIngameFocus();
    }

    @Override
    public void cS() {
        boolean bl = this.mc.isIntegratedServerRunning();
        boolean bl2 = this.mc.isConnectedToRealms();
        this.mc.theWorld.sendQuittingDisconnectingPacket();
        this.mc.loadWorld(null, bl ? C01883_LC.b("Saving world", new Object[0]) : "");
        if (bl) {
            this.mc.displayGuiScreen(new C03492_aPU(C06227_yQ.Aj()));
        } else if (bl2) {
            RealmsBridge realmsBridge = new RealmsBridge();
            realmsBridge.switchToRealms(new C03492_aPU(C06227_yQ.Aj()));
        } else {
            this.mc.displayGuiScreen(new C03492_aPU(C05743_pJ.class));
        }
    }

    @Override
    public Future<?> cT() {
        this.mc.refreshResources();
        return null;
    }

    public GuiScreen cU() {
        return new C03492_aPU(C06227_yQ.Am());
    }
}

