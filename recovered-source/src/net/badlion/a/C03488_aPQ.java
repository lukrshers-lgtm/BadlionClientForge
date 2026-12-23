/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02419_VI;
import net.badlion.a.C02505_Wp;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C03514_aPq;
import net.badlion.a.C03572_aQv;
import net.badlion.a.C05125_db;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.util.IChatComponent;

public class C03488_aPQ
implements C02505_Wp {
    private final GuiPlayerTabOverlay cWa;

    C03488_aPQ(GuiPlayerTabOverlay guiPlayerTabOverlay) {
        this.cWa = guiPlayerTabOverlay;
    }

    @Override
    public C02555_Xm afB() {
        IChatComponent iChatComponent = this.cWa.header;
        if (iChatComponent == null) {
            return null;
        }
        return new C03572_aQv(iChatComponent);
    }

    @Override
    public C02555_Xm afC() {
        IChatComponent iChatComponent = this.cWa.footer;
        if (iChatComponent == null) {
            return null;
        }
        return new C03572_aQv(iChatComponent);
    }

    @Override
    public void k(C02555_Xm c02555_Xm) {
        if (c02555_Xm == null) {
            this.cWa.setHeader(null);
        } else {
            this.cWa.setHeader(((C03572_aQv)c02555_Xm).bJI());
        }
    }

    @Override
    public String a(C02419_VI c02419_VI) {
        return this.cWa.getPlayerName(((C03514_aPq)c02419_VI).bJp());
    }

    @Override
    public boolean isOpen() {
        if (C05125_db.minecraft.UT() != null) {
            return false;
        }
        C02565_Xw.N03455_a n03455_a = C05125_db.jG.dL(Minecraft.getMinecraft().gameSettings.keyBindPlayerList.getKeyCode());
        return C05125_db.jG.k(n03455_a) && (!Minecraft.getMinecraft().isIntegratedServerRunning() || Minecraft.getMinecraft().thePlayer.sendQueue.getPlayerInfoMap().size() > 1);
    }
}

