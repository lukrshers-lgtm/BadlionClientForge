/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C06232_yV;
import net.badlion.a.C06310_zu;

public abstract class C06233_yW
implements C06232_yV {
    protected final long UV;
    protected final long UW;
    protected long UX = -1L;
    protected boolean finished = false;

    public C06233_yW(long l) {
        this(l, 0L);
    }

    public C06233_yW(long l, long l2) {
        this.UV = l;
        this.UW = l2;
    }

    @Override
    public void start() {
        this.finished = false;
        this.UX = System.currentTimeMillis();
    }

    @Override
    public boolean r(C06310_zu<?> c06310_zu) {
        return this.UX != -1L && this.Aq() >= this.getDuration();
    }

    @Override
    public void s(C06310_zu<?> c06310_zu) {
        this.finished = true;
    }

    @Override
    public boolean t(C06310_zu<?> c06310_zu) {
        return this.UX == -1L || this.finished;
    }

    @Override
    public boolean Ap() {
        return this.finished;
    }

    public long Aq() {
        return System.currentTimeMillis() - this.UX - this.UW;
    }

    public float Ar() {
        if (this.UX == -1L) {
            return 0.0f;
        }
        long l = this.Aq();
        if (l > 0L) {
            float f2 = (float)l / (float)this.getDuration();
            return C02524_XH.v(f2, 0.0f, 1.0f);
        }
        return 0.0f;
    }

    protected long getDuration() {
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        double d2 = c05102_dE.hL().doubleValue();
        return (long)((double)this.UV / d2);
    }
}

