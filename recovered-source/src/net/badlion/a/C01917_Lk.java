/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.IntBuffer;
import net.badlion.a.C01918_Ll;
import net.badlion.a.C01919_Lm;
import net.badlion.a.C01920_Ln;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C02094_PB;
import net.badlion.a.C02144_Pz;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import org.joml.Vector2f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class C01917_Lk {
    public static final C02797_aCO ard = new C02797_aCO(0);
    private static IntBuffer are = BufferUtils.createIntBuffer((int)2);
    private final float arf;
    private C02016_Nd arg;
    private C02016_Nd arh;
    private C02016_Nd ari;
    private C02144_Pz arj;
    private C02144_Pz ark;
    private C02094_PB arl;
    private boolean arm = false;
    private boolean arn = false;
    private boolean aro = false;

    public C01917_Lk(float f2) {
        this.arf = f2;
        if (!C02018_Nf.isSupported()) {
            return;
        }
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        this.arg = C05125_db.jm.a(n, n2, new C01918_Ll(this));
        this.arh = C05125_db.jm.a(n, n2, new C01919_Lm(this));
        this.ari = C05125_db.jm.a(n, n2, new C01920_Ln(this));
        this.arj = new C02144_Pz(this.arf, new Vector2f(1.0f, 0.0f));
        this.ark = new C02144_Pz(this.arf, new Vector2f(0.0f, 1.0f));
        this.arl = new C02094_PB();
    }

    private void resize(int n, int n2) {
        if (!this.isSupported()) {
            return;
        }
        this.arg.as(n, n2);
        this.arh.as((int)((float)n / this.arf), (int)((float)n2 / this.arf));
        this.ari.as(n, n2);
    }

    public void LK() {
        if (!this.isSupported() || this.arm) {
            return;
        }
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        this.resize(n, n2);
        C02018_Nf.at(C02018_Nf.GL_READ_FRAMEBUFFER, C05125_db.minecraft.Vw().getId());
        C02018_Nf.at(C02018_Nf.GL_DRAW_FRAMEBUFFER, this.arg.getId());
        GL11.glDrawBuffer((int)C02018_Nf.GL_COLOR_ATTACHMENT0);
        GL11.glClear((int)16640);
        C02018_Nf.b(0, 0, n, n2, 0, 0, n, n2, 16640, 9728);
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, this.arg.getId());
        C05125_db.minecraft.Vb().adL();
        this.arm = true;
    }

    public void LL() {
        this.cZ(false);
    }

    public void cZ(boolean bl) {
        if (!this.isSupported() || this.aro) {
            return;
        }
        if (bl) {
            GL11.glDrawBuffer((int)C02018_Nf.GL_COLOR_ATTACHMENT1);
        } else {
            GL20.glDrawBuffers((IntBuffer)are);
        }
        this.aro = true;
        this.arn = true;
    }

    public void LM() {
        if (!this.isSupported() || !this.aro) {
            return;
        }
        GL11.glDrawBuffer((int)C02018_Nf.GL_COLOR_ATTACHMENT0);
        this.aro = false;
    }

    public void LN() {
        if (!this.isSupported() || !this.arm) {
            return;
        }
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        this.LM();
        C02018_Nf.at(C02018_Nf.GL_READ_FRAMEBUFFER, this.arg.getId());
        C02018_Nf.at(C02018_Nf.GL_DRAW_FRAMEBUFFER, C05125_db.minecraft.Vw().getId());
        C02018_Nf.b(0, 0, n, n2, 0, 0, n, n2, 16640, 9728);
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, C05125_db.minecraft.Vw().getId());
        this.aro = false;
        this.arm = false;
    }

    public void G(float f2, float f3) {
        this.a(C05125_db.minecraft.Vw().getId(), f2, f3, ard);
    }

    public void a(float f2, float f3, C02797_aCO c02797_aCO) {
        this.a(C05125_db.minecraft.Vw().getId(), f2, f3, c02797_aCO);
    }

    public void a(int n, float f2, float f3, C02797_aCO c02797_aCO) {
        if (!this.isSupported() || !this.arn) {
            return;
        }
        int n2 = C05125_db.minecraft.UI();
        int n3 = C05125_db.minecraft.UJ();
        C05125_db.iW.i(516, 0.0f);
        C05125_db.iW.adY();
        C05125_db.iW.aea();
        C05125_db.iW.dM(false);
        GL11.glClearColor((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f);
        int n4 = (int)((float)n2 / this.arf);
        int n5 = (int)((float)n3 / this.arf);
        C02018_Nf.at(C02018_Nf.GL_READ_FRAMEBUFFER, this.arg.getId());
        C02018_Nf.at(C02018_Nf.GL_DRAW_FRAMEBUFFER, this.arh.getId());
        GL11.glReadBuffer((int)C02018_Nf.GL_COLOR_ATTACHMENT1);
        C02018_Nf.b(0, 0, n2, n3, 0, 0, n4, n5, 16384, 9729);
        GL11.glReadBuffer((int)C02018_Nf.GL_COLOR_ATTACHMENT0);
        this.arj.d(this.arh.cd(0).getId(), f2);
        this.ark.d(this.arj.SJ(), f2);
        GL11.glViewport((int)0, (int)0, (int)n2, (int)n3);
        C02018_Nf.at(C02018_Nf.GL_READ_FRAMEBUFFER, n);
        C02018_Nf.at(C02018_Nf.GL_DRAW_FRAMEBUFFER, this.ari.getId());
        GL11.glClear((int)16384);
        C02018_Nf.b(0, 0, n2, n3, 0, 0, n2, n3, 16384, 9728);
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, n);
        this.arl.a(this.ari.cd(0).getId(), this.ark.SJ(), f3, c02797_aCO);
        C02018_Nf.at(C02018_Nf.GL_DRAW_FRAMEBUFFER, this.arg.getId());
        GL20.glDrawBuffers((IntBuffer)are);
        GL11.glClearColor((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f);
        GL11.glClear((int)16640);
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, n);
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.minecraft.Vb().adL();
        C05125_db.iW.i(516, 0.1f);
        this.arn = false;
    }

    public boolean isSupported() {
        return !C02470_WG.aid() && !C02470_WG.aig() && C02018_Nf.isSupported();
    }

    static {
        are.put(C02018_Nf.GL_COLOR_ATTACHMENT0);
        are.put(C02018_Nf.GL_COLOR_ATTACHMENT1);
        are.flip();
    }
}

