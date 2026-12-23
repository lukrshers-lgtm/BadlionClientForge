/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05211_fH;
import net.badlion.a.C05212_fI;
import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.packet.HypixelPacket;

public abstract class C03257_aKy {
    public C03257_aKy() {
        HypixelModAPI.getInstance().setPacketSender(this::sendPacket);
    }

    protected abstract boolean sendPacket(HypixelPacket var1);

    public abstract void a(C05211_fH var1);

    public abstract void a(C05212_fI var1);
}

