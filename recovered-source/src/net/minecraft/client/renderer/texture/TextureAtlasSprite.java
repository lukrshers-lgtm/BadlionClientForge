/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import net.badlion.clientcommon.hooks.C06407_o;
import net.minecraft.client.renderer.texture.TextureClock;
import net.minecraft.client.renderer.texture.TextureCompass;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.data.AnimationFrame;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;

public class TextureAtlasSprite {
    private final String iconName;
    protected List<int[][]> framesTextureData = Lists.newArrayList();
    protected int[][] interpolatedFrameData;
    private AnimationMetadataSection animationMetadata;
    protected boolean rotated;
    protected int originX;
    protected int originY;
    protected int width;
    protected int height;
    private float minU;
    private float maxU;
    private float minV;
    private float maxV;
    protected int frameCounter;
    protected int tickCounter;
    private static String locationNameClock = "builtin/clock";
    private static String locationNameCompass = "builtin/compass";

    public TextureAtlasSprite(String string) {
        this.iconName = string;
    }

    protected static TextureAtlasSprite makeAtlasSprite(ResourceLocation resourceLocation) {
        String string = resourceLocation.toString();
        return locationNameClock.equals(string) ? new TextureClock(string) : (locationNameCompass.equals(string) ? new TextureCompass(string) : new TextureAtlasSprite(string));
    }

    public static void setLocationNameClock(String string) {
        locationNameClock = string;
    }

    public static void setLocationNameCompass(String string) {
        locationNameCompass = string;
    }

    public void initSprite(int n, int n2, int n3, int n4, boolean bl) {
        this.originX = n3;
        this.originY = n4;
        this.rotated = bl;
        float f2 = (float)((double)0.01f / (double)n);
        float f3 = (float)((double)0.01f / (double)n2);
        this.minU = (float)n3 / (float)((double)n) + f2;
        this.maxU = (float)(n3 + this.width) / (float)((double)n) - f2;
        this.minV = (float)n4 / (float)n2 + f3;
        this.maxV = (float)(n4 + this.height) / (float)n2 - f3;
    }

    public void copyFrom(TextureAtlasSprite textureAtlasSprite) {
        this.originX = textureAtlasSprite.originX;
        this.originY = textureAtlasSprite.originY;
        this.width = textureAtlasSprite.width;
        this.height = textureAtlasSprite.height;
        this.rotated = textureAtlasSprite.rotated;
        this.minU = textureAtlasSprite.minU;
        this.maxU = textureAtlasSprite.maxU;
        this.minV = textureAtlasSprite.minV;
        this.maxV = textureAtlasSprite.maxV;
    }

    public int getOriginX() {
        return this.originX;
    }

    public int getOriginY() {
        return this.originY;
    }

    public int getIconWidth() {
        return this.width;
    }

    public int getIconHeight() {
        return this.height;
    }

    public float getMinU() {
        return this.minU;
    }

    public float getMaxU() {
        return this.maxU;
    }

    public float getInterpolatedU(double d2) {
        float f2 = this.maxU - this.minU;
        return this.minU + f2 * (float)d2 / 16.0f;
    }

    public float getMinV() {
        return this.minV;
    }

    public float getMaxV() {
        return this.maxV;
    }

    public float getInterpolatedV(double d2) {
        float f2 = this.maxV - this.minV;
        return this.minV + f2 * ((float)d2 / 16.0f);
    }

    public String getIconName() {
        return this.iconName;
    }

    public void updateAnimation() {
        ++this.tickCounter;
        if (this.tickCounter >= this.animationMetadata.getFrameTimeSingle(this.frameCounter)) {
            int n = this.animationMetadata.getFrameIndex(this.frameCounter);
            int n2 = this.animationMetadata.getFrameCount() == 0 ? this.framesTextureData.size() : this.animationMetadata.getFrameCount();
            this.frameCounter = (this.frameCounter + 1) % n2;
            this.tickCounter = 0;
            int n3 = this.animationMetadata.getFrameIndex(this.frameCounter);
            if (n != n3 && n3 >= 0 && n3 < this.framesTextureData.size()) {
                TextureUtil.uploadTextureMipmap(this.framesTextureData.get(n3), this.width, this.height, this.originX, this.originY, false, false);
            }
        } else if (this.animationMetadata.isInterpolate()) {
            this.updateAnimationInterpolated();
        }
    }

    private void updateAnimationInterpolated() {
        int n;
        int n2;
        double d2 = 1.0 - (double)this.tickCounter / (double)this.animationMetadata.getFrameTimeSingle(this.frameCounter);
        int n3 = this.animationMetadata.getFrameIndex(this.frameCounter);
        if (n3 != (n2 = this.animationMetadata.getFrameIndex((this.frameCounter + 1) % (n = this.animationMetadata.getFrameCount() == 0 ? this.framesTextureData.size() : this.animationMetadata.getFrameCount()))) && n2 >= 0 && n2 < this.framesTextureData.size()) {
            int[][] nArray = this.framesTextureData.get(n3);
            int[][] nArray2 = this.framesTextureData.get(n2);
            if (this.interpolatedFrameData == null || this.interpolatedFrameData.length != nArray.length) {
                this.interpolatedFrameData = new int[nArray.length][];
            }
            for (int i = 0; i < nArray.length; ++i) {
                if (this.interpolatedFrameData[i] == null) {
                    this.interpolatedFrameData[i] = new int[nArray[i].length];
                }
                if (i >= nArray2.length || nArray2[i].length != nArray[i].length) continue;
                for (int j = 0; j < nArray[i].length; ++j) {
                    int n4 = nArray[i][j];
                    int n5 = nArray2[i][j];
                    int n6 = (int)((double)((n4 & 0xFF0000) >> 16) * d2 + (double)((n5 & 0xFF0000) >> 16) * (1.0 - d2));
                    int n7 = (int)((double)((n4 & 0xFF00) >> 8) * d2 + (double)((n5 & 0xFF00) >> 8) * (1.0 - d2));
                    int n8 = (int)((double)(n4 & 0xFF) * d2 + (double)(n5 & 0xFF) * (1.0 - d2));
                    this.interpolatedFrameData[i][j] = n4 & 0xFF000000 | n6 << 16 | n7 << 8 | n8;
                }
            }
            TextureUtil.uploadTextureMipmap(this.interpolatedFrameData, this.width, this.height, this.originX, this.originY, false, false);
        }
    }

    public int[][] getFrameTextureData(int n) {
        return this.framesTextureData.get(n);
    }

    public int getFrameCount() {
        return this.framesTextureData.size();
    }

    public void setIconWidth(int n) {
        this.width = n;
    }

    public void setIconHeight(int n) {
        this.height = n;
    }

    public void loadSprite(BufferedImage[] bufferedImageArray, AnimationMetadataSection animationMetadataSection) {
        int n;
        this.resetSprite();
        int n2 = bufferedImageArray[0].getWidth();
        int n3 = bufferedImageArray[0].getHeight();
        this.width = n2;
        this.height = n3;
        int[][] nArrayArray = new int[bufferedImageArray.length][];
        for (n = 0; n < bufferedImageArray.length; ++n) {
            BufferedImage bufferedImage = bufferedImageArray[n];
            if (bufferedImage == null) continue;
            if (n > 0 && (bufferedImage.getWidth() != n2 >> n || bufferedImage.getHeight() != n3 >> n)) {
                throw new RuntimeException(String.format("Unable to load miplevel: %d, image is size: %dx%d, expected %dx%d", n, bufferedImage.getWidth(), bufferedImage.getHeight(), n2 >> n, n3 >> n));
            }
            nArrayArray[n] = C06407_o.getPixelData(bufferedImage);
        }
        if (animationMetadataSection == null) {
            if (n3 != n2) {
                throw new RuntimeException("broken aspect ratio and not an animation");
            }
            this.framesTextureData.add(nArrayArray);
        } else {
            n = n3 / n2;
            int n4 = n2;
            int n5 = n2;
            this.height = this.width;
            if (animationMetadataSection.getFrameCount() > 0) {
                for (int n6 : animationMetadataSection.getFrameIndexSet()) {
                    if (n6 >= n) {
                        throw new RuntimeException("invalid frameindex " + n6);
                    }
                    this.allocateFrameTextureData(n6);
                    this.framesTextureData.set(n6, TextureAtlasSprite.getFrameTextureData(nArrayArray, n4, n5, n6));
                }
                this.animationMetadata = animationMetadataSection;
            } else {
                if (n == 0) {
                    throw new RuntimeException("animation frames must be vertical");
                }
                ArrayList arrayList = Lists.newArrayList();
                for (int i = 0; i < n; ++i) {
                    this.framesTextureData.add(TextureAtlasSprite.getFrameTextureData(nArrayArray, n4, n5, i));
                    arrayList.add(new AnimationFrame(i, -1));
                }
                this.animationMetadata = new AnimationMetadataSection(arrayList, this.width, this.height, animationMetadataSection.getFrameTime(), animationMetadataSection.isInterpolate());
            }
        }
    }

    public void generateMipmaps(int n) {
        ArrayList arrayList = Lists.newArrayList();
        for (int i = 0; i < this.framesTextureData.size(); ++i) {
            final int[][] nArray = this.framesTextureData.get(i);
            if (nArray == null) continue;
            try {
                arrayList.add(TextureUtil.generateMipmapData(n, this.width, nArray));
                continue;
            }
            catch (Throwable throwable) {
                CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Generating mipmaps for frame");
                CrashReportCategory crashReportCategory = crashReport.makeCategory("Frame being iterated");
                crashReportCategory.addCrashSection("Frame index", i);
                crashReportCategory.addCrashSectionCallable("Frame sizes", new Callable<String>(){

                    @Override
                    public String call() {
                        StringBuilder stringBuilder = new StringBuilder();
                        for (int[] nArray2 : nArray) {
                            if (stringBuilder.length() > 0) {
                                stringBuilder.append(", ");
                            }
                            stringBuilder.append(nArray2 == null ? "null" : Integer.valueOf(nArray2.length));
                        }
                        return stringBuilder.toString();
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.call();
                    }
                });
                throw new ReportedException(crashReport);
            }
        }
        this.setFramesTextureData(arrayList);
    }

    private void allocateFrameTextureData(int n) {
        if (this.framesTextureData.size() <= n) {
            for (int i = this.framesTextureData.size(); i <= n; ++i) {
                this.framesTextureData.add(null);
            }
        }
    }

    private static int[][] getFrameTextureData(int[][] nArray, int n, int n2, int n3) {
        int[][] nArrayArray = new int[nArray.length][];
        for (int i = 0; i < nArray.length; ++i) {
            int[] nArray2 = nArray[i];
            if (nArray2 == null) continue;
            nArrayArray[i] = new int[(n >> i) * (n2 >> i)];
            System.arraycopy(nArray2, n3 * nArrayArray[i].length, nArrayArray[i], 0, nArrayArray[i].length);
        }
        return nArrayArray;
    }

    public void clearFramesTextureData() {
        this.framesTextureData.clear();
    }

    public boolean hasAnimationMetadata() {
        return this.animationMetadata != null;
    }

    public void setFramesTextureData(List<int[][]> list) {
        this.framesTextureData = list;
    }

    private void resetSprite() {
        this.animationMetadata = null;
        this.setFramesTextureData(Lists.newArrayList());
        this.frameCounter = 0;
        this.tickCounter = 0;
    }

    public String toString() {
        return "TextureAtlasSprite{name='" + this.iconName + '\'' + ", frameCount=" + this.framesTextureData.size() + ", rotated=" + this.rotated + ", x=" + this.originX + ", y=" + this.originY + ", height=" + this.height + ", width=" + this.width + ", u0=" + this.minU + ", u1=" + this.maxU + ", v0=" + this.minV + ", v1=" + this.maxV + '}';
    }
}

