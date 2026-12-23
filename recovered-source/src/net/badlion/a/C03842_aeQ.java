/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03054_aHG;
import net.badlion.a.C03843_aeR;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

@C02744_aBO
public class C03842_aeQ
extends C03054_aHG {
    private final UUID owner;
    private final C03843_aeR markerType;
    private final C02797_aCO actualColor;
    private transient C02554_Xl blockPos;
    private final transient Vector3f topLeft = new Vector3f();
    private final transient Vector3f bottomLeft = new Vector3f();
    private final transient Vector3f bottomRight = new Vector3f();
    private final transient Vector3f topRight = new Vector3f();

    public C03842_aeQ() {
        super(0.0, 0.0, 0.0, null);
        this.owner = null;
        this.markerType = C03843_aeR.LOCATION;
        this.actualColor = new C02797_aCO();
    }

    public C03842_aeQ(UUID uUID, C03843_aeR c03843_aeR, double d2, double d3, double d4, C02797_aCO c02797_aCO) {
        super(d2, d3, d4, null);
        this.owner = uUID;
        this.markerType = c03843_aeR;
        this.actualColor = c02797_aCO;
    }

    public UUID awm() {
        return this.owner;
    }

    public C03843_aeR awn() {
        return this.markerType;
    }

    @Override
    public C02554_Xl awo() {
        if (this.blockPos == null) {
            this.blockPos = C05125_db.minecraft.Vs().T((int)this.x, (int)this.y, (int)this.z);
        }
        return this.blockPos;
    }

    @Override
    public double getX() {
        return this.x;
    }

    @Override
    public double lg() {
        return this.z;
    }

    public boolean awp() {
        return this.owner == null || this.markerType == null || Double.isNaN(this.x) || Double.isNaN(this.y) || Double.isNaN(this.z);
    }

    @Override
    public void cO(float f2) {
        this.topLeft.set(f2 / 2.0f, f2 / 2.0f, 0.0f);
        this.bottomLeft.set(f2 / 2.0f, -f2 / 2.0f, 0.0f);
        this.bottomRight.set(-f2 / 2.0f, -f2 / 2.0f, 0.0f);
        this.topRight.set(-f2 / 2.0f, f2 / 2.0f, 0.0f);
        float f3 = 0.0f;
        float f4 = (float)Math.toRadians(-90.0);
        if (C05125_db.minecraft.kA() != null) {
            f3 = (float)Math.toRadians(-C05125_db.minecraft.getRenderManager().getPlayerViewY());
            f4 = (float)Math.toRadians(C05125_db.minecraft.getRenderManager().getPlayerViewX());
        }
        Quaternionf quaternionf = C07002_bi.a(C07002_bi.H(f3, 0.0f, 1.0f, 0.0f));
        Quaternionf quaternionf2 = C07002_bi.a(C07002_bi.H(f4, 1.0f, 0.0f, 0.0f));
        float f5 = (float)C05125_db.minecraft.getRenderManager().act();
        float f6 = (float)C05125_db.minecraft.getRenderManager().acu();
        float f7 = (float)C05125_db.minecraft.getRenderManager().acv();
        Vector3f vector3f = C07002_bi.N(f5, f6, f7);
        Vector3f vector3f2 = C07002_bi.N((float)this.x, (float)this.y, (float)this.z);
        this.topLeft.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f2).sub((Vector3fc)vector3f);
        this.bottomLeft.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f2).sub((Vector3fc)vector3f);
        this.bottomRight.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f2).sub((Vector3fc)vector3f);
        this.topRight.rotate((Quaternionfc)quaternionf2).rotate((Quaternionfc)quaternionf).add((Vector3fc)vector3f2).sub((Vector3fc)vector3f);
    }

    @Override
    public void cM(float f2) {
        C06908_U c06908_U = this.Ay();
        Vector4f vector4f = C07002_bi.G((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, f2);
        C05125_db.ja.A(this.topLeft.x, this.topLeft.y, this.topLeft.z).b(0.0, 0.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(this.bottomLeft.x, this.bottomLeft.y, this.bottomLeft.z).b(0.0, 1.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(this.bottomRight.x, this.bottomRight.y, this.bottomRight.z).b(1.0, 1.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(this.topRight.x, this.topRight.y, this.topRight.z).b(1.0, 0.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
    }

    @Override
    public String getTexture() {
        return this.markerType.getTextureKey();
    }

    @Override
    public C06908_U Ay() {
        return this.actualColor.Ay();
    }

    public C02797_aCO awq() {
        return this.actualColor;
    }

    public void awr() {
        this.actualColor.awr();
    }
}

