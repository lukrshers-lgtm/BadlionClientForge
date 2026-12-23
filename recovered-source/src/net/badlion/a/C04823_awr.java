/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02015_Nc;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02500_Wk;
import net.badlion.a.C02524_XH;
import net.badlion.a.C04824_aws;
import net.badlion.a.C04825_awt;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C04823_awr {
    private final C02016_Nd ckm;
    private final C02016_Nd ckn;
    private final C02016_Nd cko;
    private final C02016_Nd ckp;
    private final C02500_Wk ckq;
    private final int lG;
    private long ckr = -1L;

    public C04823_awr() {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        this.ckm = C05125_db.jm.aw(n, n2);
        this.ckn = C05125_db.jm.aw(n, n2);
        this.cko = this.bK(n, n2);
        this.ckp = this.bK(n, n2);
        this.lG = GL30.glGenVertexArrays();
        int n3 = GL15.glGenBuffers();
        float[] fArray = new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f};
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)fArray.length);
        floatBuffer.put(fArray);
        floatBuffer.flip();
        GL30.glBindVertexArray((int)this.lG);
        GL15.glBindBuffer((int)34962, (int)n3);
        GL15.glBufferData((int)34962, (FloatBuffer)floatBuffer, (int)35044);
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)2, (int)5126, (boolean)false, (int)0, (long)0L);
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)34962, (int)0);
        this.ckq = new C02500_Wk().dR(false).dQ(false).dP(false).dO(false).dN(false).q(770, 771, 770, 771);
    }

    private C02016_Nd bK(int n, int n2) {
        return C05125_db.jm.a(n, n2, c02016_Nd -> C05125_db.jm.a((C02016_Nd)c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.COLOR_FLOAT, new C02015_Nc.N02855_a(), 0));
    }

    public void bkd() {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        if (this.ckm.getWidth() != n || this.ckm.getHeight() != n2) {
            this.ckm.as(n, n2);
            this.ckn.as(n, n2);
            this.cko.as(n, n2);
            this.ckp.as(n, n2);
        }
        int n3 = this.bkg();
        GL30.glBindFramebuffer((int)36008, (int)n3);
        GL30.glBindFramebuffer((int)36009, (int)this.ckm.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n, (int)n2, (int)0, (int)0, (int)n, (int)n2, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36008, (int)C05125_db.minecraft.VZ());
        GL30.glBindFramebuffer((int)36009, (int)n3);
    }

    public void dA(float f2) {
        int n = C05125_db.iW.aeO();
        int n2 = C05125_db.minecraft.UI();
        int n3 = C05125_db.minecraft.UJ();
        int n4 = this.bkg();
        this.bke();
        this.ckq.setup();
        this.bkf();
        GL30.glBindFramebuffer((int)36008, (int)n4);
        GL30.glBindFramebuffer((int)36009, (int)this.ckn.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n2, (int)n3, (int)0, (int)0, (int)n2, (int)n3, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36008, (int)C05125_db.minecraft.VZ());
        long l = System.nanoTime() / 1000L;
        long l2 = this.ckr == -1L ? 33L : l - this.ckr;
        this.ckr = l;
        GL30.glBindFramebuffer((int)36009, (int)this.ckp.getId());
        this.dB((float)this.ap((long)((float)l2 * C02524_XH.e(f2, 40.0f, 5.0f))));
        GL30.glBindFramebuffer((int)36008, (int)this.ckp.getId());
        GL30.glBindFramebuffer((int)36009, (int)this.cko.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n2, (int)n3, (int)0, (int)0, (int)n2, (int)n3, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36008, (int)C05125_db.minecraft.VZ());
        GL30.glBindFramebuffer((int)36009, (int)this.ckm.getId());
        C06920_aF.matrixMode(5889);
        C06920_aF.glPushMatrix();
        C06920_aF.identity();
        C06920_aF.matrixMode(5888);
        C06920_aF.glPushMatrix();
        C06920_aF.identity();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.cw(this.cko.cd(0).getId());
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        c02496_Wg.A(-1.0, 1.0, 0.0).b(0.0, 1.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        c02496_Wg.A(-1.0, -1.0, 0.0).b(0.0, 0.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        c02496_Wg.A(1.0, -1.0, 0.0).b(1.0, 0.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        c02496_Wg.A(1.0, 1.0, 0.0).b(1.0, 1.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        c02496_Wg.RI();
        C06920_aF.glPopMatrix();
        C06920_aF.matrixMode(5889);
        C06920_aF.glPopMatrix();
        C06920_aF.matrixMode(5888);
        GL30.glBindFramebuffer((int)36008, (int)this.ckm.getId());
        GL30.glBindFramebuffer((int)36009, (int)n4);
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n2, (int)n3, (int)0, (int)0, (int)n2, (int)n3, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36008, (int)n);
        C05125_db.iW.cw(0);
        this.ckq.clear();
    }

    private void bke() {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        int n3 = this.bkg();
        GL30.glBindFramebuffer((int)36008, (int)n3);
        GL30.glBindFramebuffer((int)36009, (int)this.ckn.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n, (int)n2, (int)0, (int)0, (int)n, (int)n2, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36008, (int)C05125_db.minecraft.VZ());
        GL30.glBindFramebuffer((int)36009, (int)n3);
    }

    private void bkf() {
        C02055_OP c02055_OP = C04825_awt.bkj();
        c02055_OP.enable();
        C05125_db.iW.dh(33989);
        C05125_db.iW.cw(this.ckm.cd(0).getId());
        C05125_db.iW.dh(33990);
        C05125_db.iW.cw(this.ckn.cd(0).getId());
        GL30.glBindVertexArray((int)this.lG);
        GL11.glDrawArrays((int)4, (int)0, (int)6);
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        c02055_OP.disable();
        C05125_db.iW.cw(0);
        C05125_db.iW.dh(33989);
        C05125_db.iW.cw(0);
        C05125_db.iW.dh(33984);
    }

    private void dB(float f2) {
        C02055_OP c02055_OP = C04824_aws.bkj();
        c02055_OP.enable();
        GL20.glUniform1f((int)c02055_OP.dq("dim"), (float)f2);
        C05125_db.iW.dh(33989);
        C05125_db.iW.cw(this.cko.cd(0).getId());
        C05125_db.iW.dh(33990);
        C05125_db.iW.cw(this.ckn.cd(0).getId());
        GL30.glBindVertexArray((int)this.lG);
        GL11.glDrawArrays((int)4, (int)0, (int)6);
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        c02055_OP.disable();
        C05125_db.iW.cw(0);
        C05125_db.iW.dh(33989);
        C05125_db.iW.cw(0);
        C05125_db.iW.dh(33984);
    }

    private double ap(long l) {
        double d2 = 0.1;
        int n = Math.round(1000000.0f / (float)l);
        return Math.max(Math.pow(d2, 1.0 / (double)n), 0.1);
    }

    public int bkg() {
        int n = C05125_db.minecraft.Vw().getId();
        if (n == -1) {
            return 0;
        }
        return n;
    }
}

