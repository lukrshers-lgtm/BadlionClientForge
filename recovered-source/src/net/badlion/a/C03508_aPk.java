/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 */
package net.badlion.a;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.badlion.a.C02412_VB;
import net.badlion.a.C03507_aPj;
import net.badlion.a.C03563_aQm;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.util.ResourceLocation;

class C03508_aPk
implements SkinManager.SkinAvailableCallback {
    final /* synthetic */ C02412_VB.N03280_a cUZ;
    final /* synthetic */ C03507_aPj cVa;

    C03508_aPk(C03507_aPj c03507_aPj, C02412_VB.N03280_a n03280_a) {
        this.cVa = c03507_aPj;
        this.cUZ = n03280_a;
    }

    @Override
    public void skinAvailable(MinecraftProfileTexture.Type type, ResourceLocation resourceLocation, MinecraftProfileTexture minecraftProfileTexture) {
        this.cUZ.a(C02412_VB.N03281_b.values()[type.ordinal()], new C03563_aQm(resourceLocation), C03507_aPj.a(this.cVa, minecraftProfileTexture));
    }
}

