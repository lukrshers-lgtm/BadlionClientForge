/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02539_XW;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03572_aQv;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.IChatComponent;

public class C03514_aPq
implements C02419_VI {
    private final NetworkPlayerInfo cVi;

    public C03514_aPq(NetworkPlayerInfo networkPlayerInfo) {
        this.cVi = networkPlayerInfo;
    }

    @Override
    public int acZ() {
        return this.cVi.getResponseTime();
    }

    @Override
    public C02474_WK ada() {
        return new C03563_aQm(this.cVi.getLocationSkin());
    }

    @Override
    public UUID getId() {
        return this.cVi.getGameProfile().getId();
    }

    @Override
    public String getName() {
        return this.cVi.getGameProfile().getName();
    }

    public NetworkPlayerInfo bJp() {
        return this.cVi;
    }

    @Override
    public C02555_Xm Zb() {
        IChatComponent iChatComponent = this.cVi.getDisplayName();
        if (iChatComponent == null) {
            return null;
        }
        return new C03572_aQv(iChatComponent);
    }

    @Override
    public C02539_XW Zv() {
        return C02539_XW.fromMinecraftEnum(this.cVi.getGameType());
    }

    @Override
    public String adb() {
        return this.cVi.getPlayerName();
    }
}

