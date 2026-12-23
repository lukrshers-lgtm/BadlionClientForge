/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector3f
 *  org.lwjgl.BufferUtils
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02061_OV;
import net.badlion.a.C02065_OZ;
import net.badlion.a.C02120_Pb;
import net.badlion.a.C02121_Pc;
import net.badlion.a.C04861_axc;
import net.badlion.a.C05125_db;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;

public class C02122_Pd {
    private final C02061_OV aFd;
    private final int Wf;
    private final Matrix4f aFe = new Matrix4f();
    private final Matrix4f aFf = new Matrix4f();
    private final Matrix4f aFg = new Matrix4f();
    private C02065_OZ aFh;
    private float aFi;
    private float aFj;

    public C02122_Pd(C02061_OV c02061_OV, int n, int n2, int n3) {
        this.aFd = c02061_OV;
        this.Wf = n2;
        this.aFh = new C02065_OZ(n, n2, n3, n3);
    }

    public void Sv() {
        this.aFh.Sc();
    }

    public void Sw() {
        this.aFh.Sd();
    }

    public void H(int n, int n2, int n3) {
        this.aFh.cleanUp();
        this.aFh = new C02065_OZ(n, n2, n3, n3);
    }

    public void So() {
        Matrix4f matrix4f = C05125_db.jx.RP();
        C02120_Pb c02120_Pb = new C02120_Pb(matrix4f);
        Vector3f vector3f = C05125_db.jx.RR();
        C04861_axc c04861_axc = C05125_db.getInstance().getWrapper().getActiveModProfile().getShaders();
        double d2 = c04861_axc.bkS();
        float f2 = 16.0f * (float)d2;
        float f3 = c02120_Pb.bQ(f2);
        C02121_Pc c02121_Pc = new C02121_Pc(vector3f, c02120_Pb, this.aFi * f3, this.aFj * f3);
        this.aFe.set((Matrix4fc)c02121_Pc.St());
        this.aFf.set((Matrix4fc)c02121_Pc.Su());
        c02121_Pc.St().mul((Matrix4fc)c02121_Pc.Su(), this.aFg);
    }

    public void J(float f2, float f3) {
        this.aFi = f2;
        this.aFj = f3;
    }

    private void Sx() {
        this.aFe.mul((Matrix4fc)this.aFf, this.aFg);
    }

    public int getLayer() {
        return this.Wf;
    }

    public Matrix4f Sy() {
        return this.aFe;
    }

    public Matrix4f Sz() {
        return this.aFf;
    }

    public Matrix4f SA() {
        return this.aFg;
    }

    public FloatBuffer SB() {
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)16);
        this.aFe.get(floatBuffer);
        floatBuffer.rewind();
        return floatBuffer;
    }

    public FloatBuffer SC() {
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)16);
        this.aFf.get(floatBuffer);
        floatBuffer.rewind();
        return floatBuffer;
    }

    public void b(FloatBuffer floatBuffer) {
        this.aFg.get(floatBuffer);
        floatBuffer.position(floatBuffer.position() + 16);
    }
}

