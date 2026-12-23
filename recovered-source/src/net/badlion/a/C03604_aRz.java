/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.src.Config
 *  net.optifine.util.TextureUtils
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import net.badlion.a.C02569_Y;
import net.badlion.a.C03603_aRy;
import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.optifine.util.TextureUtils;

final class C03604_aRz
implements Runnable {
    final /* synthetic */ Map.Entry a;
    final /* synthetic */ IResourceManager b;
    final /* synthetic */ ResourceLocation c;
    final /* synthetic */ TextureMap d;
    final /* synthetic */ CountDownLatch e;
    final /* synthetic */ int f;
    final /* synthetic */ ResourceLocation g;
    final /* synthetic */ Stitcher h;

    C03604_aRz(Map.Entry entry, IResourceManager iResourceManager, ResourceLocation resourceLocation, TextureMap textureMap, CountDownLatch countDownLatch, int n, ResourceLocation resourceLocation2, Stitcher stitcher) {
        this.a = entry;
        this.b = iResourceManager;
        this.c = resourceLocation;
        this.d = textureMap;
        this.e = countDownLatch;
        this.f = n;
        this.g = resourceLocation2;
        this.h = stitcher;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        TextureAtlasSprite textureAtlasSprite = (TextureAtlasSprite)this.a.getValue();
        try {
            Object object;
            List<Integer> list;
            TextureMetadataSection textureMetadataSection;
            IResource iResource = this.b.getResourceImage(this.c);
            BufferedImage[] bufferedImageArray = new BufferedImage[1 + this.d.mipmapLevels];
            bufferedImageArray[0] = iResource.readImageData().bBL();
            int n = bufferedImageArray[0].getWidth();
            int n2 = bufferedImageArray[0].getHeight();
            if (n < 1 || n2 < 1) {
                Config.warn((String)("Invalid sprite size: " + textureAtlasSprite));
                this.e.countDown();
                return;
            }
            if (n < this.f || this.d.mipmapLevels > 0) {
                int n3;
                int n4 = n3 = this.d.mipmapLevels > 0 ? TextureUtils.scaleToGrid((int)n, (int)this.f) : TextureUtils.scaleToMin((int)n, (int)this.f);
                if (n3 != n) {
                    if (!TextureUtils.isPowerOfTwo((int)n)) {
                        Config.log((String)("Scaled non power of 2: " + textureAtlasSprite.getIconName() + ", " + n + " -> " + n3));
                    } else {
                        Config.log((String)("Scaled too small texture: " + textureAtlasSprite.getIconName() + ", " + n + " -> " + n3));
                    }
                    bufferedImageArray[0] = TextureUtils.scaleImage((BufferedImage)bufferedImageArray[0], (int)n3);
                }
            }
            if ((textureMetadataSection = (TextureMetadataSection)iResource.getMetadata("texture")) != null) {
                int n5;
                list = textureMetadataSection.getListMipmaps();
                if (!list.isEmpty()) {
                    int n6 = bufferedImageArray[0].getWidth();
                    n5 = bufferedImageArray[0].getHeight();
                    if (MathHelper.roundUpToPowerOfTwo(n6) != n6 || MathHelper.roundUpToPowerOfTwo(n5) != n5) {
                        this.e.countDown();
                        throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
                    }
                }
                object = list.iterator();
                while (object.hasNext()) {
                    n5 = object.next();
                    if (n5 <= 0 || n5 >= bufferedImageArray.length - 1 || bufferedImageArray[n5] != null) continue;
                    ResourceLocation resourceLocation = this.d.completeResourceLocation(this.g, n5);
                    try {
                        bufferedImageArray[n5] = this.b.getResourceImage(resourceLocation).readImageData().bBL();
                    }
                    catch (IOException iOException) {
                        C03603_aRy.a().error("Unable to load miplevel {} from: {}", new Object[]{n5, resourceLocation, iOException});
                    }
                }
            }
            C02569_Y.processTexture(this.g, this.c, bufferedImageArray);
            list = (AnimationMetadataSection)iResource.getMetadata("animation");
            textureAtlasSprite.loadSprite(bufferedImageArray, (AnimationMetadataSection)((Object)list));
            object = this.h;
            synchronized (object) {
                this.h.addSprite(textureAtlasSprite);
            }
        }
        catch (RuntimeException runtimeException) {
            C03603_aRy.a().error("Unable to parse metadata from " + this.c, (Throwable)runtimeException);
        }
        catch (IOException iOException) {
            C03603_aRy.a().error("Using missing texture, unable to load " + this.c + ", " + iOException.getClass().getName());
        }
        catch (Exception exception) {
            C03603_aRy.a().error("Failed to load sprite {}", (Object)this.c, (Object)exception);
        }
        finally {
            this.e.countDown();
        }
    }
}

