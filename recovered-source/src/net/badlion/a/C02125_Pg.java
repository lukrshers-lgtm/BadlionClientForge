/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector4f
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import net.badlion.a.C02057_OR;
import net.badlion.a.C02126_Ph;
import net.badlion.a.C02127_Pi;
import net.badlion.a.C02128_Pj;
import net.badlion.a.C02130_Pl;
import net.badlion.a.C02131_Pm;
import net.badlion.a.C02133_Po;
import net.badlion.a.C02136_Pr;
import net.badlion.a.C02140_Pv;
import net.badlion.a.C05125_db;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class C02125_Pg
extends C02057_OR {
    private final C02126_Ph aFn = new C02126_Ph();

    public C02125_Pg() {
        super("blc/shaders/shaders/skyv.glsl", "blc/shaders/shaders/skyf.glsl");
        this.e(0, "position");
        this.RF();
        this.a(new C02136_Pr("projectionMatrix"));
        this.a(new C02136_Pr("modelViewMatrix"));
        this.a(new C02131_Pm("scale"));
        this.a(new C02133_Po("skyBox"));
        this.a(new C02140_Pv("skyColor"));
        this.a(new C02130_Pl("useTexture"));
        this.validate();
    }

    public void a(Matrix4f matrix4f, Matrix4f matrix4f2, Vector4f vector4f) {
        this.enable();
        GL30.glBindVertexArray((int)this.aFn.SF());
        this.dr("projectionMatrix").c(matrix4f, true);
        this.dr("modelViewMatrix").c(matrix4f2, true);
        this.dr("scale").c(Float.valueOf((float)C05125_db.minecraft.getGameSettings().agr() * 10.0f), true);
        this.dr("skyColor").c(vector4f, true);
        this.dr("useTexture").c(false, true);
        GL11.glDrawArrays((int)4, (int)0, (int)this.aFn.getVertexCount());
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        this.disable();
    }

    public void a(C02128_Pj c02128_Pj, Matrix4f matrix4f, Matrix4f matrix4f2, double d2, float f2, float f3) {
        this.enable();
        GL30.glBindVertexArray((int)this.aFn.SF());
        for (C02127_Pi c02127_Pi : c02128_Pj.SH()) {
            Matrix4f matrix4f3 = new Matrix4f((Matrix4fc)matrix4f2);
            c02127_Pi.a(matrix4f3, f3);
            Vector4f vector4f = c02127_Pi.c(d2, f2);
            this.dr("projectionMatrix").c(matrix4f, true);
            this.dr("modelViewMatrix").c(matrix4f3, true);
            this.dr("scale").c(Float.valueOf((float)C05125_db.minecraft.getGameSettings().agr() * 10.0f), true);
            this.dr("skyBox").c(0, true);
            this.dr("skyColor").c(vector4f, true);
            this.dr("useTexture").c(true, true);
            GL11.glDrawArrays((int)4, (int)0, (int)this.aFn.getVertexCount());
            c02127_Pi.finish();
        }
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        this.disable();
    }
}

