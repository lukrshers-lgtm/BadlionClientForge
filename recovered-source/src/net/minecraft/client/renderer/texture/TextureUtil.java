/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.texture;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.IntBuffer;
import net.badlion.clientcommon.hooks.C06407_o;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class TextureUtil {
    private static final Logger logger = LogManager.getLogger();
    private static final IntBuffer dataBuffer = C06407_o.ape;
    public static final DynamicTexture missingTexture = new DynamicTexture(16, 16);
    public static final int[] missingTextureData = missingTexture.getTextureData();
    private static final int[] mipmapBuffer;

    public static int glGenTextures() {
        return GlStateManager.generateTexture();
    }

    public static void deleteTexture(int n) {
        GlStateManager.deleteTexture(n);
    }

    public static int uploadTextureImage(int n, BufferedImage bufferedImage) {
        return TextureUtil.uploadTextureImageAllocate(n, bufferedImage, false, false);
    }

    public static void uploadTexture(int n, int[] nArray, int n2, int n3) {
        TextureUtil.bindTexture(n);
        TextureUtil.uploadTextureSub(0, nArray, n2, n3, 0, 0, false, false, false);
    }

    public static int[][] generateMipmapData(int n, int n2, int[][] nArray) {
        return C06407_o.generateMipmapData(n, n2, nArray);
    }

    private static int blendColors(int n, int n2, int n3, int n4, boolean bl) {
        int n5;
        if (!bl) {
            int n6 = TextureUtil.blendColorComponent(n, n2, n3, n4, 24);
            int n7 = TextureUtil.blendColorComponent(n, n2, n3, n4, 16);
            int n8 = TextureUtil.blendColorComponent(n, n2, n3, n4, 8);
            int n9 = TextureUtil.blendColorComponent(n, n2, n3, n4, 0);
            return n6 << 24 | n7 << 16 | n8 << 8 | n9;
        }
        TextureUtil.mipmapBuffer[0] = n;
        TextureUtil.mipmapBuffer[1] = n2;
        TextureUtil.mipmapBuffer[2] = n3;
        TextureUtil.mipmapBuffer[3] = n4;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        for (n5 = 0; n5 < 4; ++n5) {
            if (mipmapBuffer[n5] >> 24 == 0) continue;
            f2 += (float)Math.pow((float)(mipmapBuffer[n5] >> 24 & 0xFF) / 255.0f, 2.2);
            f3 += (float)Math.pow((float)(mipmapBuffer[n5] >> 16 & 0xFF) / 255.0f, 2.2);
            f4 += (float)Math.pow((float)(mipmapBuffer[n5] >> 8 & 0xFF) / 255.0f, 2.2);
            f5 += (float)Math.pow((float)(mipmapBuffer[n5] >> 0 & 0xFF) / 255.0f, 2.2);
        }
        n5 = (int)(Math.pow(f2 /= 4.0f, 0.45454545454545453) * 255.0);
        int n10 = (int)(Math.pow(f3 /= 4.0f, 0.45454545454545453) * 255.0);
        int n11 = (int)(Math.pow(f4 /= 4.0f, 0.45454545454545453) * 255.0);
        int n12 = (int)(Math.pow(f5 /= 4.0f, 0.45454545454545453) * 255.0);
        if (n5 < 96) {
            n5 = 0;
        }
        return n5 << 24 | n10 << 16 | n11 << 8 | n12;
    }

    private static int blendColorComponent(int n, int n2, int n3, int n4, int n5) {
        float f2 = (float)Math.pow((float)(n >> n5 & 0xFF) / 255.0f, 2.2);
        float f3 = (float)Math.pow((float)(n2 >> n5 & 0xFF) / 255.0f, 2.2);
        float f4 = (float)Math.pow((float)(n3 >> n5 & 0xFF) / 255.0f, 2.2);
        float f5 = (float)Math.pow((float)(n4 >> n5 & 0xFF) / 255.0f, 2.2);
        float f6 = (float)Math.pow((double)(f2 + f3 + f4 + f5) * 0.25, 0.45454545454545453);
        return (int)((double)f6 * 255.0);
    }

    public static void uploadTextureMipmap(int[][] nArray, int n, int n2, int n3, int n4, boolean bl, boolean bl2) {
        for (int i = 0; i < nArray.length; ++i) {
            int[] nArray2 = nArray[i];
            TextureUtil.uploadTextureSub(i, nArray2, n >> i, n2 >> i, n3 >> i, n4 >> i, bl, bl2, nArray.length > 1);
        }
    }

    private static void uploadTextureSub(int n, int[] nArray, int n2, int n3, int n4, int n5, boolean bl, boolean bl2, boolean bl3) {
        C06407_o.uploadTextureSub(n, nArray, n2, n3, n4, n5, bl, bl2, bl3);
    }

    public static int uploadTextureImageAllocate(int n, BufferedImage bufferedImage, boolean bl, boolean bl2) {
        TextureUtil.allocateTexture(n, bufferedImage.getWidth(), bufferedImage.getHeight());
        return TextureUtil.uploadTextureImageSub(n, bufferedImage, 0, 0, bl, bl2);
    }

    public static int uploadTextureImageAllocate(int n, int[] nArray, int n2, int n3, boolean bl, boolean bl2) {
        TextureUtil.allocateTexture(n, n2, n3);
        return TextureUtil.uploadTextureImageSub(n, nArray, n2, n3, 0, 0, bl, bl2);
    }

    public static void allocateTexture(int n, int n2, int n3) {
        TextureUtil.allocateTextureImpl(n, 0, n2, n3);
    }

    public static void allocateTextureImpl(int n, int n2, int n3, int n4) {
        TextureUtil.deleteTexture(n);
        TextureUtil.bindTexture(n);
        if (n2 >= 0) {
            GL11.glTexParameteri((int)3553, (int)33085, (int)n2);
            GL11.glTexParameterf((int)3553, (int)33082, (float)0.0f);
            GL11.glTexParameterf((int)3553, (int)33083, (float)n2);
            GL11.glTexParameterf((int)3553, (int)34049, (float)0.0f);
        }
        for (int i = 0; i <= n2; ++i) {
            GL11.glTexImage2D((int)3553, (int)i, (int)6408, (int)(n3 >> i), (int)(n4 >> i), (int)0, (int)32993, (int)33639, (IntBuffer)null);
        }
    }

    public static int uploadTextureImageSub(int n, BufferedImage bufferedImage, int n2, int n3, boolean bl, boolean bl2) {
        TextureUtil.bindTexture(n);
        TextureUtil.uploadTextureImageSubImpl(bufferedImage, n2, n3, bl, bl2);
        return n;
    }

    public static int uploadTextureImageSub(int n, int[] nArray, int n2, int n3, int n4, int n5, boolean bl, boolean bl2) {
        TextureUtil.bindTexture(n);
        TextureUtil.uploadTextureImageSubImpl(nArray, n2, n3, n4, n5, bl, bl2);
        return n;
    }

    private static void uploadTextureImageSubImpl(int[] nArray, int n, int n2, int n3, int n4, boolean bl, boolean bl2) {
        C06407_o.uploadTextureImageSubImpl(nArray, n, n2, n3, n4, bl, bl2);
    }

    private static void uploadTextureImageSubImpl(BufferedImage bufferedImage, int n, int n2, boolean bl, boolean bl2) {
        C06407_o.uploadTextureImageSubImpl(bufferedImage, n, n2, bl, bl2);
    }

    private static void setTextureClamped(boolean bl) {
        if (bl) {
            GL11.glTexParameteri((int)3553, (int)10242, (int)10496);
            GL11.glTexParameteri((int)3553, (int)10243, (int)10496);
        } else {
            GL11.glTexParameteri((int)3553, (int)10242, (int)10497);
            GL11.glTexParameteri((int)3553, (int)10243, (int)10497);
        }
    }

    private static void setTextureBlurred(boolean bl) {
        TextureUtil.setTextureBlurMipmap(bl, false);
    }

    private static void setTextureBlurMipmap(boolean bl, boolean bl2) {
        if (bl) {
            GL11.glTexParameteri((int)3553, (int)10241, (int)(bl2 ? 9987 : 9729));
            GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        } else {
            GL11.glTexParameteri((int)3553, (int)10241, (int)(bl2 ? 9986 : 9728));
            GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
        }
    }

    private static void copyToBuffer(int[] nArray, int n) {
        TextureUtil.copyToBufferPos(nArray, 0, n);
    }

    private static void copyToBufferPos(int[] nArray, int n, int n2) {
        int[] nArray2 = nArray;
        if (Minecraft.getMinecraft().gameSettings.anaglyph) {
            nArray2 = TextureUtil.updateAnaglyph(nArray);
        }
        dataBuffer.clear();
        dataBuffer.put(nArray2, n, n2);
        dataBuffer.position(0).limit(n2);
    }

    static void bindTexture(int n) {
        GlStateManager.bindTexture(n);
    }

    public static int[] readImageData(IResourceManager iResourceManager, ResourceLocation resourceLocation) {
        return iResourceManager.getResourceImage(resourceLocation).readImageData().bBM();
    }

    public static BufferedImage readBufferedImage(InputStream inputStream) {
        return C06407_o.readBufferedImage(inputStream);
    }

    public static int[] updateAnaglyph(int[] nArray) {
        int[] nArray2 = new int[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            nArray2[i] = TextureUtil.anaglyphColor(nArray[i]);
        }
        return nArray2;
    }

    public static int anaglyphColor(int n) {
        int n2 = n >> 24 & 0xFF;
        int n3 = n >> 16 & 0xFF;
        int n4 = n >> 8 & 0xFF;
        int n5 = n & 0xFF;
        int n6 = (n3 * 30 + n4 * 59 + n5 * 11) / 100;
        int n7 = (n3 * 30 + n4 * 70) / 100;
        int n8 = (n3 * 30 + n5 * 70) / 100;
        return n2 << 24 | n6 << 16 | n7 << 8 | n8;
    }

    public static void processPixelValues(int[] nArray, int n, int n2) {
        int[] nArray2 = new int[n];
        int n3 = n2 / 2;
        for (int i = 0; i < n3; ++i) {
            System.arraycopy(nArray, i * n, nArray2, 0, n);
            System.arraycopy(nArray, (n2 - 1 - i) * n, nArray, i * n, n);
            System.arraycopy(nArray2, 0, nArray, (n2 - 1 - i) * n, n);
        }
    }

    static {
        int n = -16777216;
        int n2 = -524040;
        int[] nArray = new int[]{-524040, -524040, -524040, -524040, -524040, -524040, -524040, -524040};
        int[] nArray2 = new int[]{-16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216};
        int n3 = nArray.length;
        for (int i = 0; i < 16; ++i) {
            System.arraycopy(i < n3 ? nArray : nArray2, 0, missingTextureData, 16 * i, n3);
            System.arraycopy(i < n3 ? nArray2 : nArray, 0, missingTextureData, 16 * i + n3, n3);
        }
        missingTexture.updateDynamicTexture();
        mipmapBuffer = new int[4];
    }
}

