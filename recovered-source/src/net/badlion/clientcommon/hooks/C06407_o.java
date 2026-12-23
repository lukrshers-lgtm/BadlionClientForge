/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.hooks;

import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.awt.image.WritableRaster;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import javax.imageio.ImageIO;
import net.badlion.a.C02745_aBP;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

@C02745_aBP
public class C06407_o {
    private static final Logger LOGGER = LogManager.getLogger(C06407_o.class);
    public static IntBuffer ape = ByteBuffer.allocateDirect(0x1000000).order(ByteOrder.nativeOrder()).asIntBuffer();

    public static int[][] generateMipmapData(int n, int n2, int[][] nArray) {
        int[][] nArrayArray = new int[n + 1][];
        nArrayArray[0] = nArray[0];
        if (n > 0) {
            for (int i = 1; i <= n; ++i) {
                if (nArray[i] != null) {
                    nArrayArray[i] = nArray[i];
                    continue;
                }
                int[] nArray2 = nArrayArray[i - 1];
                int[] nArray3 = new int[nArray2.length >> 2];
                int n3 = n2 >> i;
                int n4 = nArray3.length / n3;
                int n5 = n3 << 1;
                for (int j = 0; j < n3; ++j) {
                    for (int k = 0; k < n4; ++k) {
                        int n6 = 2 * (j + k * n5);
                        nArray3[j + k * n3] = C06407_o.blendLinear(nArray2[n6], nArray2[n6 + 1], nArray2[n6 + n5], nArray2[n6 + n5 + 1]);
                    }
                }
                nArrayArray[i] = nArray3;
            }
        }
        return nArrayArray;
    }

    private static int blendLinear(int n, int n2, int n3, int n4) {
        return C06407_o.blendColors(C06407_o.blendColors(n, n2), C06407_o.blendColors(n3, n4));
    }

    private static int blendColors(int n, int n2) {
        int n3 = n >>> 24 & 0xFF;
        int n4 = n2 >>> 24 & 0xFF;
        int n5 = n3 + n4 >>> 1;
        if (n3 == 0 && n4 == 0) {
            n3 = 1;
            n4 = 1;
        } else {
            if (n3 == 0) {
                n5 >>>= 1;
            }
            if (n4 == 0) {
                n5 >>>= 1;
            }
        }
        int n6 = (n >>> 16 & 0xFF) * n3;
        int n7 = (n >>> 8 & 0xFF) * n3;
        int n8 = (n & 0xFF) * n3;
        int n9 = (n2 >>> 16 & 0xFF) * n4;
        int n10 = (n2 >>> 8 & 0xFF) * n4;
        int n11 = (n2 & 0xFF) * n4;
        int n12 = n3 + n4;
        int n13 = (n6 + n9) / n12;
        int n14 = (n7 + n10) / n12;
        int n15 = (n8 + n11) / n12;
        return n5 << 24 | n13 << 16 | n14 << 8 | n15;
    }

    public static void uploadTextureSub(int n, int[] nArray, int n2, int n3, int n4, int n5, boolean bl, boolean bl2, boolean bl3) {
        if (nArray == null) {
            LOGGER.warn("Tried to load empty sub texture buffer!");
            return;
        }
        IntBuffer intBuffer = ape;
        if (nArray.length > intBuffer.limit()) {
            ape = intBuffer = ByteBuffer.allocateDirect(nArray.length * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
        }
        intBuffer.clear();
        C06407_o.setTextureBlurMipmap(bl, bl3);
        C06407_o.setTextureClamped(bl2);
        intBuffer.put(nArray);
        intBuffer.flip();
        GL11.glTexSubImage2D((int)3553, (int)n, (int)n4, (int)n5, (int)n2, (int)n3, (int)32993, (int)33639, (IntBuffer)intBuffer);
        intBuffer.clear();
    }

    public static void uploadTextureImageSubImpl(BufferedImage bufferedImage, int n, int n2, boolean bl, boolean bl2) {
        IntBuffer intBuffer = ape;
        if (intBuffer.limit() < bufferedImage.getWidth() * bufferedImage.getHeight()) {
            intBuffer = ByteBuffer.allocateDirect(bufferedImage.getWidth() * bufferedImage.getHeight() * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
        }
        intBuffer.clear();
        C06407_o.setTextureBlurred(bl);
        C06407_o.setTextureClamped(bl2);
        int n3 = bufferedImage.getWidth();
        int n4 = bufferedImage.getHeight();
        if (!C06407_o.extractPixelsDirect(bufferedImage, intBuffer)) {
            Object[] objectArray;
            WritableRaster writableRaster = bufferedImage.getRaster();
            ColorModel colorModel = bufferedImage.getColorModel();
            int n5 = 0;
            int n6 = writableRaster.getNumBands();
            int n7 = writableRaster.getDataBuffer().getDataType();
            switch (n7) {
                case 0: {
                    objectArray = new byte[n6];
                    break;
                }
                case 1: {
                    objectArray = new short[n6];
                    break;
                }
                case 3: {
                    objectArray = new int[n6];
                    break;
                }
                case 4: {
                    objectArray = new float[n6];
                    break;
                }
                case 5: {
                    objectArray = new double[n6];
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unknown data buffer type: " + n7);
                }
            }
            int n8 = 0;
            while (n8 < n4) {
                int n9 = n5;
                for (int i = 0; i < n3; ++i) {
                    intBuffer.put(n9++, colorModel.getRGB(writableRaster.getDataElements(i, n8, objectArray)));
                }
                ++n8;
                n5 += n3;
            }
        }
        intBuffer.flip();
        GL11.glTexSubImage2D((int)3553, (int)0, (int)n, (int)n2, (int)n3, (int)n4, (int)32993, (int)33639, (IntBuffer)intBuffer);
        intBuffer.clear();
    }

    public static void uploadTextureImageSubImpl(int[] nArray, int n, int n2, int n3, int n4, boolean bl, boolean bl2) {
        IntBuffer intBuffer = ape;
        if (intBuffer.limit() < nArray.length) {
            intBuffer = ByteBuffer.allocateDirect(nArray.length * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
        }
        intBuffer.clear();
        C06407_o.setTextureBlurred(bl);
        C06407_o.setTextureClamped(bl2);
        intBuffer.put(nArray);
        intBuffer.flip();
        GL11.glTexSubImage2D((int)3553, (int)0, (int)n3, (int)n4, (int)n, (int)n2, (int)32993, (int)33639, (IntBuffer)intBuffer);
        intBuffer.clear();
    }

    public static BufferedImage readBufferedImage(InputStream inputStream) {
        BufferedImage bufferedImage;
        try {
            bufferedImage = ImageIO.read(inputStream);
        }
        finally {
            IOUtils.closeQuietly((InputStream)inputStream);
        }
        return bufferedImage;
    }

    public static BufferedImage copyImage(BufferedImage bufferedImage) {
        ColorModel colorModel = bufferedImage.getColorModel();
        boolean bl = colorModel.isAlphaPremultiplied();
        WritableRaster writableRaster = bufferedImage.copyData(null);
        return new BufferedImage(colorModel, writableRaster, bl, null);
    }

    public static int[] getPixelData(BufferedImage bufferedImage) {
        DataBuffer dataBuffer = bufferedImage.getRaster().getDataBuffer();
        if (dataBuffer instanceof DataBufferInt) {
            return ((DataBufferInt)dataBuffer).getData();
        }
        switch (bufferedImage.getType()) {
            case 5: 
            case 6: {
                return C06407_o.extractBytePixels(((DataBufferByte)dataBuffer).getData(), bufferedImage.getWidth(), bufferedImage.getHeight(), bufferedImage.getColorModel().hasAlpha());
            }
        }
        int n = bufferedImage.getWidth();
        int n2 = bufferedImage.getHeight();
        int[] nArray = new int[n * n2];
        bufferedImage.getRGB(0, 0, n, n2, nArray, 0, n);
        return nArray;
    }

    private static void setTextureClamped(boolean bl) {
        int n = bl ? 10496 : 10497;
        GL11.glTexParameteri((int)3553, (int)10242, (int)n);
        GL11.glTexParameteri((int)3553, (int)10243, (int)n);
    }

    private static void setTextureBlurred(boolean bl) {
        C06407_o.setTextureBlurMipmap(bl, false);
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

    private static boolean extractPixelsDirect(BufferedImage bufferedImage, IntBuffer intBuffer) {
        DataBuffer dataBuffer = bufferedImage.getRaster().getDataBuffer();
        if (dataBuffer instanceof DataBufferInt) {
            int n = intBuffer.position();
            intBuffer.put(((DataBufferInt)dataBuffer).getData());
            intBuffer.position(n);
            return true;
        }
        switch (bufferedImage.getType()) {
            case 5: 
            case 6: {
                C06407_o.extractBytePixels(intBuffer, ((DataBufferByte)dataBuffer).getData(), bufferedImage.getWidth(), bufferedImage.getColorModel().hasAlpha());
                return true;
            }
        }
        return false;
    }

    private static void extractBytePixels(IntBuffer intBuffer, byte[] byArray, int n, boolean bl) {
        if (bl) {
            C06407_o.readAlphaImageARGB(intBuffer, byArray, n);
        } else {
            C06407_o.readNonAlphaImage(intBuffer, byArray, n);
        }
    }

    private static void readAlphaImageARGB(IntBuffer intBuffer, byte[] byArray, int n) {
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = byArray.length;
        while (n2 + 3 < n5) {
            intBuffer.put(n3 * n + n4, (byArray[n2] & 0xFF) << 24 | byArray[n2 + 1] & 0xFF | (byArray[n2 + 2] & 0xFF) << 8 | (byArray[n2 + 3] & 0xFF) << 16);
            if (++n4 == n) {
                n4 = 0;
                ++n3;
            }
            n2 += 4;
        }
    }

    private static void readNonAlphaImage(IntBuffer intBuffer, byte[] byArray, int n) {
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = byArray.length;
        while (n2 + 2 < n5) {
            intBuffer.put(n3 * n + n4, 0xFF000000 | byArray[n2] & 0xFF | (byArray[n2 + 1] & 0xFF) << 8 | (byArray[n2 + 2] & 0xFF) << 16);
            if (++n4 == n) {
                n4 = 0;
                ++n3;
            }
            n2 += 3;
        }
    }

    private static int[] extractBytePixels(byte[] byArray, int n, int n2, boolean bl) {
        int[] nArray = new int[n * n2];
        if (bl) {
            C06407_o.readAlphaImageARGB(nArray, byArray, n);
        } else {
            C06407_o.readNonAlphaImage(nArray, byArray, n);
        }
        return nArray;
    }

    private static void readAlphaImageARGB(int[] nArray, byte[] byArray, int n) {
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = byArray.length;
        while (n2 + 3 < n5) {
            nArray[n3 * n + n4] = (byArray[n2] & 0xFF) << 24 | byArray[n2 + 1] & 0xFF | (byArray[n2 + 2] & 0xFF) << 8 | (byArray[n2 + 3] & 0xFF) << 16;
            if (++n4 == n) {
                n4 = 0;
                ++n3;
            }
            n2 += 4;
        }
    }

    private static void readNonAlphaImage(int[] nArray, byte[] byArray, int n) {
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = byArray.length;
        while (n2 + 2 < n5) {
            nArray[n3 * n + n4] = 0xFF000000 | byArray[n2] & 0xFF | (byArray[n2 + 1] & 0xFF) << 8 | (byArray[n2 + 2] & 0xFF) << 16;
            if (++n4 == n) {
                n4 = 0;
                ++n3;
            }
            n2 += 3;
        }
    }

    public static void setDataBuffer(IntBuffer intBuffer) {
        ape = intBuffer;
    }
}

