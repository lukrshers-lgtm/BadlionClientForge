/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05966_tU;
import net.badlion.a.C05970_tY;

public abstract class C05969_tX
extends C05966_tU {
    private boolean Fk;

    public C05969_tX(String string, String string2, String string3) {
        this(string, string2, string3, false);
    }

    public C05969_tX(String string, String string2, String string3, boolean bl) {
        super(string, string2, string3, bl);
        this.aK(false);
        this.aG(false);
        this.aH(false);
        this.aM(false);
        this.aI(false);
        this.aJ(false);
        this.aP(true);
    }

    @Override
    protected void setup() {
        super.setup();
        this.Oq.d(new C05970_tY(this));
    }

    @Override
    public void qr() {
    }

    @Override
    public void wK() {
        this.Fk = true;
        super.wK();
    }

    @Override
    public void wL() {
        this.Fk = true;
        super.wL();
    }

    @Override
    public void close(boolean bl) {
        if (this.Fk) {
            super.close(bl);
        }
    }

    public void az(boolean bl) {
        this.Fk = bl;
    }

    public boolean wM() {
        return this.Fk;
    }

    static /* synthetic */ boolean a(C05969_tX c05969_tX, boolean bl) {
        c05969_tX.Fk = bl;
        return c05969_tX.Fk;
    }
}

