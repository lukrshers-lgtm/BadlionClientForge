/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02104_PL;
import net.badlion.a.C02105_PM;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06407_o;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;
import net.badlion.clientcommon.util.C06910_W;
import org.lwjgl.opengl.GL11;

public class C02106_PN {
    private final Map<String, C02105_PM> aGy = new HashMap<String, C02105_PM>();
    private final C02104_PL aGz;
    private final int format;
    private final int aaS;
    private int textureWidth;
    private int textureHeight;
    private IntBuffer aGA = IntBuffer.allocate(0);

    public C02106_PN(int n, int n2) {
        this(n, n2, GL11.glGetInteger((int)3379));
    }

    public C02106_PN(int n, int n2, int n3) {
        this(n, n2, n3, 32993);
    }

    public C02106_PN(int n, int n2, int n3, int n4) {
        this.textureWidth = 1 << n;
        this.textureHeight = 1 << n2;
        this.aGz = new C02104_PL(this.textureWidth, this.textureHeight, n3, n3);
        this.format = n4;
        this.aaS = this.Tn();
        this.cw(this.aaS);
        this.Tl();
        this.Tm();
        this.aH(this.textureWidth, this.textureHeight);
        this.cw(0);
    }

    public C02105_PM b(String string, BufferedImage bufferedImage) {
        int n = bufferedImage.getWidth();
        int n2 = bufferedImage.getHeight();
        return this.b(string, C06407_o.getPixelData(bufferedImage), n, n2);
    }

    public C02105_PM b(String string, int[] nArray, int n, int n2) {
        if (n == 0 || n2 == 0) {
            throw new IllegalArgumentException();
        }
        if (this.aGy.containsKey(string)) {
            throw new IllegalArgumentException();
        }
        if (nArray.length != n * n2) {
            throw new IllegalArgumentException();
        }
        C02105_PM c02105_PM = this.aGz.aF(n, n2);
        if (c02105_PM == null) {
            throw new IllegalStateException();
        }
        this.aGy.put(string, c02105_PM);
        this.cw(this.aaS);
        this.Tk();
        this.aGA = this.a(this.aGA, nArray.length);
        this.aGA.clear();
        this.aGA.put(nArray);
        this.aGA.flip();
        this.Tm();
        this.a(c02105_PM.getX(), c02105_PM.getY(), n, n2, this.aGA);
        this.cw(0);
        return c02105_PM;
    }

    public C02105_PM dv(String string) {
        C02105_PM c02105_PM = this.aGy.get(string);
        if (c02105_PM == null) {
            return null;
        }
        return c02105_PM;
    }

    public C02105_PM a(String string, ByteBuffer byteBuffer, AVIFInfo aVIFInfo) {
        int n = aVIFInfo.getWidth();
        int n2 = aVIFInfo.getHeight();
        IntBuffer intBuffer = byteBuffer.order(ByteOrder.nativeOrder()).asIntBuffer();
        int[] nArray = new int[intBuffer.remaining()];
        if (this.format == 32993) {
            for (int i = 0; i < nArray.length; ++i) {
                nArray[i] = C06910_W.ik(intBuffer.get());
            }
        } else {
            intBuffer.get(nArray);
        }
        return this.b(string, nArray, n, n2);
    }

    public void Tj() {
        C05125_db.iW.aen();
        this.cw(this.aaS);
    }

    private void Tk() {
        int n = Integer.highestOneBit(this.aGz.getWidth() - 1) << 1;
        int n2 = Integer.highestOneBit(this.aGz.getHeight() - 1) << 1;
        boolean bl = false;
        if (this.textureWidth < n) {
            bl = true;
        } else {
            n = this.textureWidth;
        }
        if (this.textureHeight < n2) {
            bl = true;
        } else {
            n2 = this.textureHeight;
        }
        if (!bl) {
            return;
        }
        this.aGA = this.a(this.aGA, this.textureWidth * this.textureHeight);
        this.aGA.clear();
        this.a(this.aGA);
        this.Tm();
        this.aH(n, n2);
        this.a(0, 0, this.textureWidth, this.textureHeight, this.aGA);
        this.textureWidth = n;
        this.textureHeight = n2;
    }

    protected void aH(int n, int n2) {
        GL11.glTexImage2D((int)3553, (int)0, (int)6408, (int)n, (int)n2, (int)0, (int)this.format, (int)33639, (IntBuffer)null);
    }

    protected void a(int n, int n2, int n3, int n4, IntBuffer intBuffer) {
        GL11.glTexSubImage2D((int)3553, (int)0, (int)n, (int)n2, (int)n3, (int)n4, (int)this.format, (int)33639, (IntBuffer)intBuffer);
    }

    protected void a(IntBuffer intBuffer) {
        GL11.glGetTexImage((int)3553, (int)0, (int)this.format, (int)33639, (IntBuffer)intBuffer);
    }

    protected void Tl() {
        GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
    }

    protected void Tm() {
        GL11.glPixelStorei((int)3314, (int)0);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3317, (int)1);
    }

    protected int Tn() {
        return GL11.glGenTextures();
    }

    protected void cw(int n) {
        C05125_db.iW.cw(n);
    }

    protected IntBuffer a(IntBuffer intBuffer, int n) {
        if (intBuffer.capacity() < n) {
            IntBuffer intBuffer2 = C05125_db.je.db(Integer.highestOneBit(n - 1) << 1);
            intBuffer2.put(intBuffer);
            intBuffer2.position(0);
            intBuffer = intBuffer2;
        }
        return intBuffer;
    }

    public void reset() {
        this.aGy.clear();
        this.aGz.reset();
    }

    public int getTextureWidth() {
        return this.textureWidth;
    }

    public int getTextureHeight() {
        return this.textureHeight;
    }
}

