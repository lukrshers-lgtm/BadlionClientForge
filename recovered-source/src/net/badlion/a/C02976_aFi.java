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
import net.badlion.a.C02804_aCV;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class C02976_aFi
extends C02000_NN {
    protected final Vector4f aCQ;

    public C02976_aFi(C02366_UI c02366_UI, C02804_aCV c02804_aCV) {
        super(c02366_UI, c02804_aCV);
        this.aCr = new Vector3f(0.0f, 1.0f, 0.0f);
        this.aCo.set(0.1f, 1.0f, 0.2f, 1.0f);
        this.aCQ = new Vector4f((Vector4fc)this.aCo);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        super.a(vector3fc);
        this.l(0.0f, -0.1f, 0.0f);
        this.setSize(0.2f);
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        this.aCo.lerp((Vector4fc)this.aCQ, f2);
        C01994_NH.a(C01996_NJ.dk("money"), this.aCn);
        this.Vh += 0.001f;
    }

    @Override
    public void tick() {
        super.tick();
        this.aCQ.w = Math.max(this.aCo.w - 0.02f, 0.0f);
    }
}

