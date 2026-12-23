/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.CountDownLatch;
import net.badlion.a.C03578_aRA;
import net.badlion.a.C03604_aRz;
import net.badlion.a.C05125_db;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03603_aRy {
    private static final Logger a = LogManager.getLogger(C03603_aRy.class);

    public static void a(TextureMap textureMap, IResourceManager iResourceManager, Map.Entry<String, TextureAtlasSprite> entry, ResourceLocation resourceLocation, ResourceLocation resourceLocation2, int n, Stitcher stitcher, CountDownLatch countDownLatch) {
        C05125_db.jp.l(new C03604_aRz(entry, iResourceManager, resourceLocation2, textureMap, countDownLatch, n, resourceLocation, stitcher));
    }

    public static void a(IImageBuffer iImageBuffer) {
        if (iImageBuffer != null) {
            C05125_db.jp.m(new C03578_aRA(iImageBuffer));
        }
    }

    static /* synthetic */ Logger a() {
        return a;
    }
}

