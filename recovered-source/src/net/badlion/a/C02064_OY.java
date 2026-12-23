/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 */
package net.badlion.a;

import net.badlion.a.C02062_OW;
import net.badlion.a.C02063_OX;
import net.badlion.a.C02130_Pl;
import net.badlion.a.C02131_Pm;
import net.badlion.a.C02136_Pr;
import net.badlion.a.C02139_Pu;
import net.badlion.a.C02142_Px;
import net.badlion.a.C02524_XH;
import net.badlion.a.C04861_axc;
import net.badlion.a.C05125_db;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class C02064_OY
extends C02063_OX {
    public C02064_OY() {
        super("blc/shaders/shaders/terrainshadowv.glsl", "blc/shaders/shaders/terrainshadowf.glsl");
    }

    @Override
    protected void RY() {
        this.a(new C02142_Px("blocks"));
        this.a(new C02136_Pr("modelViewMatrix"));
        this.a(new C02136_Pr("projectionMatrix"));
        this.a(new C02139_Pu("chunkOffset"));
        this.a(new C02131_Pm("time"));
        this.a(new C02130_Pl("waving"));
        this.a(new C02131_Pm("plantSpeed"));
        this.a(new C02139_Pu("cameraPosition"));
    }

    @Override
    public void a(C02062_OW c02062_OW, Vector3f vector3f) {
        C04861_axc c04861_axc = C05125_db.getInstance().getWrapper().getActiveModProfile().getShaders();
        this.enable();
        this.aEN.rewind();
        this.aEM.rewind();
        this.dr("modelViewMatrix").r(new Matrix4f(this.aEN));
        this.dr("projectionMatrix").r(new Matrix4f(this.aEM));
        this.dr("time").r(Float.valueOf(C05125_db.jx.RW()));
        this.dr("waving").r(c04861_axc.bkT() && c02062_OW == C02062_OW.CHUNK_SHADOW_CUTOUT);
        this.dr("plantSpeed").r(Float.valueOf(C02524_XH.e((c04861_axc.bkV() - 1.0f) / 10.0f, 1.0f, 1.5f)));
        this.dr("cameraPosition").r(vector3f);
        if (this.aql) {
            this.dr("blocks").r(C02063_OX.aEK);
            this.aql = false;
        }
    }
}

