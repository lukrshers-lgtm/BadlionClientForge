/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.a;

import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class C02006_NT
extends C02000_NN {
    protected final Vector4f aCQ;
    private Vector3f aCU;

    public C02006_NT(C02366_UI c02366_UI, C02804_aCV c02804_aCV) {
        super(c02366_UI, c02804_aCV);
        C02797_aCO c02797_aCO = c02804_aCV.getModColor();
        this.aCo.set(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), 0.6f);
        this.aCQ = new Vector4f((Vector4fc)this.aCo);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        super.a(vector3fc);
        this.setSize(0.35f);
        this.b(vector3fc);
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        this.aCM.getModColor().awr();
        this.aCo.lerp((Vector4fc)this.aCQ, f2);
        C01994_NH.a(C01996_NJ.dk("blur"), this.aCn);
        if (this.aCO.WB() == null) {
            return;
        }
        Vector3f vector3f = this.aCO.WB().btL();
        if (this.aCU == null) {
            this.aCU = new Vector3f((Vector3fc)vector3f);
        } else {
            Vector3f vector3f2 = new Vector3f((Vector3fc)vector3f);
            Vector3f vector3f3 = new Vector3f();
            vector3f2.sub((Vector3fc)this.aCU, vector3f3);
            this.aCU = vector3f2;
            this.position.add(vector3f3.x, vector3f3.y, vector3f3.z);
            this.aCi.add(vector3f3.x, vector3f3.y, vector3f3.z);
        }
    }

    @Override
    public void tick() {
        super.tick();
        float f2 = (float)this.aCO.lO();
        float f3 = (float)this.aCO.lP();
        float f4 = (float)this.aCO.lQ();
        Vector3f vector3f = new Vector3f();
        this.aCj.normalize(vector3f);
        Vector3f vector3f2 = new Vector3f();
        Vector3f vector3f3 = new Vector3f(f2, f3, f4);
        vector3f3.sub((Vector3fc)this.position, vector3f2);
        this.aCj.x += vector3f2.x * 0.05f;
        this.aCj.z += vector3f2.z * 0.05f;
        this.aCQ.w = Math.max(this.aCo.w - 0.02f, 0.0f);
    }
}

