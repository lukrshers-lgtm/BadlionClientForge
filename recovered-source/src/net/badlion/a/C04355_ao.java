/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 */
package net.badlion.a;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.util.UUID;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C04302_an;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.util.ResourceLocation;

class C04355_ao
implements SkinManager.SkinAvailableCallback {
    final /* synthetic */ GameProfile eC;
    final /* synthetic */ UUID eD;
    final /* synthetic */ C04302_an eE;

    C04355_ao(C04302_an c04302_an, GameProfile gameProfile, UUID uUID) {
        this.eE = c04302_an;
        this.eC = gameProfile;
        this.eD = uUID;
    }

    @Override
    public void skinAvailable(MinecraftProfileTexture.Type type, ResourceLocation resourceLocation, MinecraftProfileTexture minecraftProfileTexture) {
        if (type.equals((Object)MinecraftProfileTexture.Type.SKIN)) {
            C04302_an.access$000().debug("Skin Lookup Finished: " + this.eC.getId().toString() + " file: " + resourceLocation);
            String string = minecraftProfileTexture.getMetadata("model");
            if (string == null) {
                string = "default";
            }
            this.eE.a(this.eD, new C03563_aQm(resourceLocation), string);
        }
    }
}

