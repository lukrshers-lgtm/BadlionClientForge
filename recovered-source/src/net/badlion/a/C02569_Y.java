/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.util.concurrent.Phaser;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02622_Z;
import net.badlion.a.C02745_aBP;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03632_aaS;
import net.badlion.a.C05095_cy;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06968_bA;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;

@C02745_aBP
public class C02569_Y {
    public static void generateMipmap(Phaser phaser, TextureAtlasSprite textureAtlasSprite, int n) {
        phaser.register();
        C05125_db.jp.l(new C02622_Z(textureAtlasSprite, n, phaser));
    }

    public static void processTexture(ResourceLocation resourceLocation, ResourceLocation resourceLocation2, BufferedImage[] bufferedImageArray) {
        C03563_aQm c03563_aQm = new C03563_aQm(resourceLocation2);
        C06968_bA.process((C02474_WK)c03563_aQm, bufferedImageArray);
        C03632_aaS.processGlassTextureStatic((C02474_WK)c03563_aQm, bufferedImageArray[0]);
        C05095_cy.processTexture(bufferedImageArray, resourceLocation);
    }
}

