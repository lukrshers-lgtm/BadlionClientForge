/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 */
package net.badlion.a;

import net.badlion.a.C03371_aNF;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;

public class C03369_aND
implements C03371_aNF<Quaternionf> {
    private float ale;
    private Quaternionf cTn;
    private Quaternionf cTo;
    private long tL = -1L;

    public C03369_aND(Quaternionf quaternionf, float f2) {
        this.cTn = quaternionf;
        this.cTo = quaternionf;
        this.ale = f2;
    }

    @Override
    public void update() {
        long l = System.nanoTime();
        float f2 = 0.0f;
        if (this.tL != -1L) {
            f2 = (float)(l - this.tL) / 1.0E9f;
        }
        this.tL = l;
        this.cTo.nlerp((Quaternionfc)this.cTn, Math.min(1.0f, f2 * this.ale));
    }

    public Quaternionf bHn() {
        return this.cTo;
    }

    public Quaternionf bHo() {
        return this.cTn;
    }

    public void b(Quaternionf quaternionf) {
        this.cTn = quaternionf;
    }

    @Override
    public void ej(float f2) {
        this.ale = f2;
    }

    public void c(Quaternionf quaternionf) {
        this.cTo = quaternionf;
    }

    @Override
    public boolean isFinished() {
        return this.cTo.equals((Object)this.cTn);
    }

    @Override
    public /* synthetic */ void ab(Object object) {
        this.c((Quaternionf)object);
    }

    @Override
    public /* synthetic */ void setTarget(Object object) {
        this.b((Quaternionf)object);
    }

    @Override
    public /* synthetic */ Object getTarget() {
        return this.bHo();
    }

    @Override
    public /* synthetic */ Object get() {
        return this.bHn();
    }
}

