/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02944_aFC;
import net.badlion.a.C02946_aFE;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06924_aJ;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;

public class C02947_aFF
implements C02946_aFE {
    private final ExecutorService cyI = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("saturation-rgb-hsv-conversion-thread").build());
    private final C06924_aJ ask = new C06924_aJ();

    @Override
    public void a(int n, C02944_aFC c02944_aFC) {
        c02944_aFC.bwh();
        int n2 = c02944_aFC.getWidth() * c02944_aFC.getHeight() * 4;
        int n3 = GL15.glGenBuffers();
        GL15.glBindBuffer((int)35051, (int)n3);
        GL15.glBufferData((int)35051, (long)n2, (int)35041);
        GL11.glPixelStorei((int)3330, (int)0);
        GL11.glPixelStorei((int)3332, (int)0);
        GL11.glPixelStorei((int)3331, (int)0);
        GL11.glPixelStorei((int)3333, (int)4);
        C05125_db.iW.cw(n);
        GL11.glGetTexImage((int)3553, (int)0, (int)6408, (int)5121, (long)0L);
        ByteBuffer byteBuffer = GL15.glMapBuffer((int)35051, (int)35000, (long)n2, null);
        this.cyI.execute(() -> this.a(n3, byteBuffer, c02944_aFC));
        GL11.glPixelStorei((int)3330, (int)0);
        GL11.glPixelStorei((int)3332, (int)0);
        GL11.glPixelStorei((int)3331, (int)0);
        GL11.glPixelStorei((int)3333, (int)1);
        C05125_db.iW.cw(C05125_db.iW.aeQ());
        GL15.glBindBuffer((int)35051, (int)0);
    }

    @Override
    public void cleanUp() {
        this.ask.clear();
    }

    private void a(int n, ByteBuffer byteBuffer, C02944_aFC c02944_aFC) {
        int n2 = 0;
        byte[] byArray = new byte[c02944_aFC.getWidth() * c02944_aFC.getHeight() * 4];
        while (byteBuffer.hasRemaining()) {
            byte by = byteBuffer.get();
            byte by2 = byteBuffer.get();
            byte by3 = byteBuffer.get();
            byte by4 = byteBuffer.get();
            C06908_U c06908_U = new C06908_U(by, by2, by3, by4);
            float[] fArray = new float[3];
            fArray = c06908_U.toHSB(fArray);
            c06908_U.fromHSB(fArray[0], fArray[1] * c02944_aFC.Cv(), fArray[2]);
            byArray[n2++] = c06908_U.getRedByte();
            byArray[n2++] = c06908_U.getGreenByte();
            byArray[n2++] = c06908_U.getBlueByte();
            byArray[n2++] = c06908_U.getAlphaByte();
        }
        C05125_db.minecraft.q(() -> this.a(n, byArray, c02944_aFC));
    }

    private void a(int n, byte[] byArray, C02944_aFC c02944_aFC) {
        GL15.glBindBuffer((int)35051, (int)n);
        GL15.glUnmapBuffer((int)35051);
        GL15.glBindBuffer((int)35051, (int)0);
        GL15.glDeleteBuffers((int)n);
        this.ask.clear();
        this.ask.h(byArray);
        this.ask.flip();
        GL11.glPixelStorei((int)3314, (int)0);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3317, (int)4);
        C05125_db.iW.cw(c02944_aFC.Da());
        GL11.glTexSubImage2D((int)3553, (int)0, (int)0, (int)0, (int)c02944_aFC.getWidth(), (int)c02944_aFC.getHeight(), (int)6408, (int)5121, (ByteBuffer)this.ask.getByteBuffer());
        C05125_db.iW.cw(C05125_db.iW.aeQ());
        GL11.glPixelStorei((int)3314, (int)0);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3317, (int)1);
        c02944_aFC.complete();
    }
}

