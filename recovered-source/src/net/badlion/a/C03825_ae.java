/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import net.badlion.a.C02569_Y;
import net.badlion.a.C03772_ad;
import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

final class C03825_ae
implements Runnable {
    final /* synthetic */ Map.Entry em;
    final /* synthetic */ TextureMap en;
    final /* synthetic */ IResourceManager eo;
    final /* synthetic */ Stitcher ep;
    final /* synthetic */ CountDownLatch eq;

    C03825_ae(Map.Entry entry, TextureMap textureMap, IResourceManager iResourceManager, Stitcher stitcher, CountDownLatch countDownLatch) {
        this.em = entry;
        this.en = textureMap;
        this.eo = iResourceManager;
        this.ep = stitcher;
        this.eq = countDownLatch;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        TextureAtlasSprite textureAtlasSprite = (TextureAtlasSprite)this.em.getValue();
        ResourceLocation resourceLocation = new ResourceLocation(textureAtlasSprite.getIconName());
        ResourceLocation resourceLocation2 = this.en.completeResourceLocation(resourceLocation, 0);
        try {
            Object object;
            List<Integer> list;
            IResource iResource = this.eo.getResourceImage(resourceLocation2);
            BufferedImage[] bufferedImageArray = new BufferedImage[1 + this.en.mipmapLevels];
            bufferedImageArray[0] = iResource.readImageData().bBL();
            TextureMetadataSection textureMetadataSection = (TextureMetadataSection)iResource.getMetadata("texture");
            if (textureMetadataSection != null) {
                int n;
                list = textureMetadataSection.getListMipmaps();
                if (!list.isEmpty()) {
                    int n2 = bufferedImageArray[0].getWidth();
                    n = bufferedImageArray[0].getHeight();
                    if (MathHelper.roundUpToPowerOfTwo(n2) != n2 || MathHelper.roundUpToPowerOfTwo(n) != n) {
                        throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
                    }
                }
                object = list.iterator();
                while (object.hasNext()) {
                    n = object.next();
                    if (n <= 0 || n >= bufferedImageArray.length - 1 || bufferedImageArray[n] != null) continue;
                    ResourceLocation resourceLocation3 = this.en.completeResourceLocation(resourceLocation, n);
                    try {
                        bufferedImageArray[n] = this.eo.getResourceImage(resourceLocation3).readImageData().bBL();
                    }
                    catch (IOException iOException) {
                        C03772_ad.access$000().error("Unable to load miplevel {} from: {}", new Object[]{n, resourceLocation3, iOException});
                    }
                }
            }
            C02569_Y.processTexture(resourceLocation, resourceLocation2, bufferedImageArray);
            list = (AnimationMetadataSection)iResource.getMetadata("animation");
            textureAtlasSprite.loadSprite(bufferedImageArray, (AnimationMetadataSection)((Object)list));
            object = this.ep;
            synchronized (object) {
                this.ep.addSprite(textureAtlasSprite);
            }
        }
        catch (RuntimeException runtimeException) {
            C03772_ad.access$000().error("Unable to parse metadata from " + resourceLocation2, (Throwable)runtimeException);
        }
        catch (IOException iOException) {
            C03772_ad.access$000().error("Using missing texture, unable to load " + resourceLocation2, (Throwable)iOException);
        }
        catch (Exception exception) {
            C03772_ad.access$000().error("Failed to load sprite {}", (Object)resourceLocation2, (Object)exception);
        }
        finally {
            this.eq.countDown();
        }
    }
}

