/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.badlion.a.C02423_VM;
import net.badlion.a.C03520_aPw;
import net.badlion.a.C04355_ao;
import net.badlion.clientcommon.util.C06967_b;
import net.minecraft.client.Minecraft;
import org.apache.logging.log4j.Logger;

public class C04302_an
extends C06967_b {
    @Override
    public void a(UUID uUID, String string) {
        GameProfile gameProfile = new GameProfile(uUID, string);
        Minecraft.getMinecraft().getSkinManager().loadProfileTextures(gameProfile, new C04355_ao(this, gameProfile, uUID), false, true);
    }

    @Override
    public C02423_VM a(C06967_b.N08543_b n08543_b) {
        return new C03520_aPw(n08543_b.getDisplayName(), n08543_b.getUuid(), n08543_b.getAccessToken(), n08543_b.bAa() ? "MOJANG" : "LEGACY", n08543_b.getUserID());
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }
}

