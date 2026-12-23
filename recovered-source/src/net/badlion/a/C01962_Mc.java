/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Matrix4f
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01901_LU;
import net.badlion.a.C01902_LV;
import net.badlion.a.C01903_LW;
import net.badlion.a.C02037_Ny;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02470_WG;
import net.badlion.a.C04785_awF;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C01962_Mc {
    private C02055_OP dS;
    private final FloatBuffer aua = C02037_Ny.createDirectFloatBuffer(16);
    private final C01901_LU aub = new C01903_LW();
    private Boolean auc = null;
    private Boolean aud = null;
    private N02777_a aue = null;
    public static boolean enabled = true;
    private boolean atO;
    private int auf;
    private float atQ;
    private float atR = 0.0f;
    private float atS = 0.0f;
    private float aug;
    private float auh;
    private float aui;
    private float auj;

    public C01962_Mc() {
        this.Nc();
    }

    public void Nc() {
        this.aue = this.Nh();
        if (this.dS != null) {
            return;
        }
        if (!C05125_db.iW.aeE()) {
            this.dS = null;
            return;
        }
        this.dS = new C02055_OP(C01902_LV.getVertexShader(), C01902_LV.MW(), false);
        if (this.dS.getProgram() == -1) {
            return;
        }
        this.dS.enable();
        this.dS.dp("projectionMatrix");
        this.dS.dp("modelViewMatrix");
        this.dS.dp("defaultSampler");
        this.dS.dp("lightmapSampler");
        this.dS.dp("fogStart");
        this.dS.dp("fogEnd");
        this.dS.dp("fogColor");
        this.dS.dp("fogType");
        this.dS.dp("fogDensity");
        this.dS.dp("bedColor");
        this.dS.dp("override");
        this.dS.dp("skip");
        this.dS.dp("uv");
        GL20.glUniform1i((int)this.dS.dq("defaultSampler"), (int)0);
        GL20.glUniform1i((int)this.dS.dq("lightmapSampler"), (int)1);
        this.dS.disable();
    }

    public void dispose() {
        C01903_LW c01903_LW = (C01903_LW)this.aub;
        c01903_LW.MT();
        C02055_OP c02055_OP = c01903_LW.getShaderProgram();
        if (c02055_OP != null) {
            c02055_OP.disable();
            c02055_OP.delete();
        }
        if (this.dS != null) {
            this.dS.disable();
            this.dS.delete();
        }
    }

    public void a(MutableInt mutableInt, Matrix4f matrix4f) {
        this.aua.position(0);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("modelViewMatrix"), false, matrix4f.get(this.aua));
        if (mutableInt.intValue() == -1) {
            mutableInt.setValue(GL30.glGenVertexArrays());
            GL30.glBindVertexArray((int)mutableInt.intValue());
            this.MX();
        } else {
            GL30.glBindVertexArray((int)mutableInt.intValue());
        }
    }

    public void MX() {
        int n = 20;
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)4, (int)5122, (boolean)false, (int)n, (long)0L);
        GL20.glEnableVertexAttribArray((int)1);
        GL20.glVertexAttribPointer((int)1, (int)4, (int)5121, (boolean)true, (int)n, (long)8L);
        GL20.glEnableVertexAttribArray((int)2);
        GL20.glVertexAttribPointer((int)2, (int)2, (int)5123, (boolean)true, (int)n, (long)12L);
        GL20.glEnableVertexAttribArray((int)3);
        GL20.glVertexAttribPointer((int)3, (int)4, (int)5121, (boolean)true, (int)n, (long)16L);
    }

    public void Nd() {
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        C05125_db.getInstance().fS().RE();
    }

    public boolean Ne() {
        if (C05125_db.getInstance().fr().is1_21_5AndUp()) {
            return false;
        }
        if (C04785_awF.bkM()) {
            return false;
        }
        if ((this.dS != null || C05125_db.getInstance().fr().is1_18AndUp()) && C05125_db.minecraft.getGameSettings().ahv() && enabled) {
            return C05125_db.getInstance().getWrapper().getActiveModProfile() != null && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWorldOptimization().booleanValue() && !this.aue.Nj();
        }
        return false;
    }

    public List<String> Nf() {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWorldOptimization().booleanValue()) {
            return null;
        }
        if (C05125_db.getInstance().fr().is1_12AndUp() && !C05125_db.getInstance().fr().is1_18AndUp()) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        boolean bl = C05125_db.iW.aeE();
        if (!C05125_db.minecraft.getGameSettings().ahv()) {
            arrayList.add(C01883_LC.b("VBOs must be enabled", new Object[0]));
        }
        if (!bl) {
            arrayList.add(C01883_LC.b("Computer does not support OpenGL 3.3", new Object[0]));
        }
        if (!C05125_db.getInstance().fr().is1_18AndUp() && bl && this.dS == null) {
            arrayList.add(C01883_LC.b("Failed to compile shader", new Object[0]));
        }
        N02777_a n02777_a = this.aue;
        if (n02777_a.isRenderRegions) {
            arrayList.add(C01883_LC.b("Render Regions is active", new Object[0]));
        }
        if (n02777_a.auk) {
            arrayList.add(C01883_LC.b("Shaders is active", new Object[0]));
        }
        if (n02777_a.aul) {
            arrayList.add(C01883_LC.b("Antialiasing is active", new Object[0]));
        }
        if (n02777_a.aum) {
            arrayList.add(C01883_LC.b("Anisotropic Filtering is active", new Object[0]));
        }
        return arrayList;
    }

    public void Ng() {
        N02777_a n02777_a;
        C06966_az c06966_az = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWorldOptimization();
        if (this.auc == null) {
            this.auc = c06966_az.booleanValue();
            return;
        }
        boolean bl = false;
        if (!this.auc.equals(c06966_az.booleanValue())) {
            this.auc = c06966_az.booleanValue();
            bl = true;
        }
        if (!this.aue.equals(n02777_a = this.Nh())) {
            this.aue = n02777_a;
            bl = true;
        }
        if (this.Ni() != null && this.Ni() instanceof C01903_LW) {
            if (this.aud == null) {
                this.aud = true;
            } else if (!this.aud.booleanValue()) {
                this.aud = true;
                bl = true;
            }
        }
        if (bl) {
            C05125_db.minecraft.Vh();
        }
    }

    private N02777_a Nh() {
        return new N02777_a(C02470_WG.aie(), C02470_WG.aig(), C02470_WG.aif(), C02470_WG.aii());
    }

    public C01901_LU Ni() {
        return this.aub;
    }

    public static class N02777_a {
        boolean isRenderRegions;
        boolean auk;
        boolean aul;
        boolean aum;

        public N02777_a(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
            this.isRenderRegions = bl;
            this.auk = bl2;
            this.aul = bl3;
            this.aum = bl4;
        }

        public boolean Nj() {
            return this.isRenderRegions || this.auk || this.aul || this.aum;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof N02777_a)) {
                return false;
            }
            N02777_a n02777_a = (N02777_a)object;
            if (this.isRenderRegions != n02777_a.isRenderRegions) {
                return false;
            }
            if (this.auk != n02777_a.auk) {
                return false;
            }
            if (this.aul != n02777_a.aul) {
                return false;
            }
            return this.aum == n02777_a.aum;
        }
    }
}

