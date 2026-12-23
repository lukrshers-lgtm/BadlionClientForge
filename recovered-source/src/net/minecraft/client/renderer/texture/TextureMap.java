/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Phaser;
import net.badlion.a.C01961_Mb;
import net.badlion.a.C02569_Y;
import net.badlion.a.C03567_aQq;
import net.badlion.a.C03710_abr;
import net.badlion.a.C03772_ad;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.IIconCreator;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextureMap
extends AbstractTexture
implements ITickableTextureObject {
    private static final Logger logger = LogManager.getLogger();
    public static final ResourceLocation LOCATION_MISSING_TEXTURE = new ResourceLocation("missingno");
    public static final ResourceLocation locationBlocksTexture = new ResourceLocation("textures/atlas/blocks.png");
    private final List<TextureAtlasSprite> listAnimatedSprites = Lists.newArrayList();
    private final Map<String, TextureAtlasSprite> mapRegisteredSprites = Maps.newHashMap();
    private final Map<String, TextureAtlasSprite> mapUploadedSprites = Maps.newHashMap();
    private final String basePath;
    private final IIconCreator iconCreator;
    public int mipmapLevels;
    private final TextureAtlasSprite missingImage = new TextureAtlasSprite("missingno");

    public TextureMap(String string) {
        this(string, null);
    }

    public TextureMap(String string, IIconCreator iIconCreator) {
        this.basePath = string;
        this.iconCreator = iIconCreator;
    }

    private void initMissingImage() {
        int[] nArray = TextureUtil.missingTextureData;
        this.missingImage.setIconWidth(16);
        this.missingImage.setIconHeight(16);
        int[][] nArrayArray = new int[this.mipmapLevels + 1][];
        nArrayArray[0] = nArray;
        this.missingImage.setFramesTextureData(Lists.newArrayList((Object[])new int[][][]{nArrayArray}));
    }

    @Override
    public void loadTexture(IResourceManager iResourceManager) {
        if (this.iconCreator != null) {
            this.loadSprites(iResourceManager, this.iconCreator);
        }
    }

    public void loadSprites(IResourceManager iResourceManager, IIconCreator iIconCreator) {
        this.mapRegisteredSprites.clear();
        iIconCreator.registerSprites(this);
        this.initMissingImage();
        this.deleteGlTexture();
        this.loadTextureAtlas(iResourceManager);
    }

    public void loadTextureAtlas(IResourceManager iResourceManager) {
        Object object;
        int n = Minecraft.getGLMaximumTextureSize();
        Stitcher stitcher = new Stitcher(n, n, true, 0, this.mipmapLevels);
        this.mapUploadedSprites.clear();
        this.listAnimatedSprites.clear();
        int n2 = Integer.MAX_VALUE;
        int n3 = 1 << this.mipmapLevels;
        for (ResourceLocation object22 : C03567_aQq.cXg) {
            TextureAtlasSprite textureAtlasSprite = this.registerSprite(object22);
            this.mapUploadedSprites.put(textureAtlasSprite.getIconName(), textureAtlasSprite);
        }
        try {
            if (this == Minecraft.getMinecraft().getTextureMapBlocks() && C03710_abr.arB().arz()) {
                C03710_abr.aUT = null;
                object = C03710_abr.arB().arA();
                TextureAtlasSprite textureAtlasSprite = new TextureAtlasSprite("pt_barrier_outline");
                this.mapUploadedSprites.put(textureAtlasSprite.getIconName(), textureAtlasSprite);
                BufferedImage[] bufferedImageArray = new BufferedImage[this.mipmapLevels + 1];
                bufferedImageArray[0] = object;
                textureAtlasSprite.loadSprite(bufferedImageArray, null);
                stitcher.addSprite(textureAtlasSprite);
                textureAtlasSprite.generateMipmaps(this.mipmapLevels);
            }
        }
        catch (Exception exception) {
            logger.throwing((Throwable)exception);
        }
        object = new CountDownLatch(this.mapRegisteredSprites.size());
        for (Map.Entry<String, TextureAtlasSprite> entry : this.mapRegisteredSprites.entrySet()) {
            C03772_ad.a(this, iResourceManager, entry, stitcher, (CountDownLatch)object);
        }
        try {
            ((CountDownLatch)object).await();
        }
        catch (InterruptedException interruptedException) {
            logger.error("Thread got interrupted");
            Thread.currentThread().interrupt();
        }
        for (Stitcher.Holder holder : stitcher.setStitchHolders) {
            TextureAtlasSprite textureAtlasSprite = holder.getAtlasSprite();
            n2 = Math.min(n2, Math.min(textureAtlasSprite.getIconWidth(), textureAtlasSprite.getIconHeight()));
            int n4 = Math.min(Integer.lowestOneBit(textureAtlasSprite.getIconWidth()), Integer.lowestOneBit(textureAtlasSprite.getIconHeight()));
            if (n4 >= n3) continue;
            logger.warn("Texture {} with size {}x{} limits mip level from {} to {}", new Object[]{textureAtlasSprite.getIconName(), textureAtlasSprite.getIconWidth(), textureAtlasSprite.getIconHeight(), MathHelper.calculateLogBaseTwo(n3), MathHelper.calculateLogBaseTwo(n4)});
            n3 = n4;
        }
        int n5 = Math.min(n2, n3);
        int n6 = MathHelper.calculateLogBaseTwo(n5);
        if (n6 < this.mipmapLevels) {
            logger.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", new Object[]{this.basePath, this.mipmapLevels, n6, n5});
            this.mipmapLevels = n6;
        }
        Phaser phaser = new Phaser(1);
        for (final TextureAtlasSprite textureAtlasSprite : this.mapRegisteredSprites.values()) {
            try {
                C02569_Y.generateMipmap(phaser, textureAtlasSprite, this.mipmapLevels);
            }
            catch (Throwable throwable) {
                CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Applying mipmap");
                CrashReportCategory crashReportCategory = crashReport.makeCategory("Sprite being mipmapped");
                crashReportCategory.addCrashSectionCallable("Sprite name", new Callable<String>(){

                    @Override
                    public String call() {
                        return textureAtlasSprite.getIconName();
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.call();
                    }
                });
                crashReportCategory.addCrashSectionCallable("Sprite size", new Callable<String>(){

                    @Override
                    public String call() {
                        return textureAtlasSprite.getIconWidth() + " x " + textureAtlasSprite.getIconHeight();
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.call();
                    }
                });
                crashReportCategory.addCrashSectionCallable("Sprite frames", new Callable<String>(){

                    @Override
                    public String call() {
                        return textureAtlasSprite.getFrameCount() + " frames";
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.call();
                    }
                });
                crashReportCategory.addCrashSection("Mipmap levels", this.mipmapLevels);
                throw new ReportedException(crashReport);
            }
        }
        phaser.arriveAndAwaitAdvance();
        this.missingImage.generateMipmaps(this.mipmapLevels);
        stitcher.addSprite(this.missingImage);
        stitcher.doStitch();
        logger.info("Created: {}x{} {}-atlas", new Object[]{stitcher.getCurrentWidth(), stitcher.getCurrentHeight(), this.basePath});
        TextureUtil.allocateTextureImpl(this.getGlTextureId(), this.mipmapLevels, stitcher.getCurrentWidth(), stitcher.getCurrentHeight());
        HashMap hashMap = Maps.newHashMap(this.mapRegisteredSprites);
        for (TextureAtlasSprite textureAtlasSprite : stitcher.getStichSlots()) {
            String string = textureAtlasSprite.getIconName();
            hashMap.remove(string);
            this.mapUploadedSprites.put(string, textureAtlasSprite);
            try {
                TextureUtil.uploadTextureMipmap(textureAtlasSprite.getFrameTextureData(0), textureAtlasSprite.getIconWidth(), textureAtlasSprite.getIconHeight(), textureAtlasSprite.getOriginX(), textureAtlasSprite.getOriginY(), false, false);
            }
            catch (Throwable throwable) {
                CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Stitching texture atlas");
                CrashReportCategory crashReportCategory = crashReport.makeCategory("Texture being stitched together");
                crashReportCategory.addCrashSection("Atlas path", this.basePath);
                crashReportCategory.addCrashSection("Sprite", textureAtlasSprite);
                throw new ReportedException(crashReport);
            }
            if (!textureAtlasSprite.hasAnimationMetadata()) continue;
            this.listAnimatedSprites.add(textureAtlasSprite);
        }
        for (TextureAtlasSprite textureAtlasSprite : hashMap.values()) {
            textureAtlasSprite.copyFrom(this.missingImage);
        }
    }

    public ResourceLocation completeResourceLocation(ResourceLocation resourceLocation, int n) {
        if (resourceLocation.getResourcePath().contains("textures/entity/bed/")) {
            return resourceLocation;
        }
        return C03772_ad.a(this.basePath, resourceLocation, n);
    }

    public TextureAtlasSprite getAtlasSprite(String string) {
        TextureAtlasSprite textureAtlasSprite = this.mapUploadedSprites.get(string);
        if (textureAtlasSprite == null) {
            textureAtlasSprite = this.missingImage;
        }
        return textureAtlasSprite;
    }

    public void updateAnimations() {
        TextureUtil.bindTexture(this.getGlTextureId());
        for (TextureAtlasSprite textureAtlasSprite : this.listAnimatedSprites) {
            textureAtlasSprite.updateAnimation();
        }
    }

    public TextureAtlasSprite registerSprite(ResourceLocation resourceLocation) {
        if (resourceLocation == null) {
            throw new IllegalArgumentException("Location cannot be null!");
        }
        TextureAtlasSprite textureAtlasSprite = this.mapRegisteredSprites.get(resourceLocation);
        if (textureAtlasSprite == null) {
            textureAtlasSprite = TextureAtlasSprite.makeAtlasSprite(resourceLocation);
            this.mapRegisteredSprites.put(resourceLocation.toString(), textureAtlasSprite);
        }
        return textureAtlasSprite;
    }

    @Override
    public void tick() {
        this.updateAnimations();
    }

    public void setMipmapLevels(int n) {
        C01961_Mb.Nb().bG(n);
        this.mipmapLevels = n;
    }

    public TextureAtlasSprite getMissingSprite() {
        return this.missingImage;
    }
}

