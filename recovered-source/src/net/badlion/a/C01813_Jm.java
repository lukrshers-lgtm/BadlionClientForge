/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01953_MT;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;

@C02744_aBO
public class C01813_Jm
implements Cloneable {
    private C02797_aCO textColor;
    private boolean textShadow;
    private int fontSize;
    private C01953_MT guiFont;
    private boolean minecraftRendering;

    public C01813_Jm() {
        this(new C02797_aCO(-1));
    }

    public C01813_Jm(int n) {
        this(n, (C01953_MT)null);
    }

    public C01813_Jm(int n, C01953_MT c01953_MT) {
        this(new C02797_aCO(-1), c01953_MT, n);
    }

    public C01813_Jm(int n, C02797_aCO c02797_aCO) {
        this(c02797_aCO, null, n);
    }

    public C01813_Jm(C02797_aCO c02797_aCO) {
        this(c02797_aCO, null);
    }

    public C01813_Jm(C02797_aCO c02797_aCO, int n) {
        this(c02797_aCO, null, n);
    }

    public C01813_Jm(C02797_aCO c02797_aCO, int n, boolean bl) {
        this(c02797_aCO, bl, n, null);
    }

    public C01813_Jm(C02797_aCO c02797_aCO, C01953_MT c01953_MT) {
        this(c02797_aCO, c01953_MT, 18);
    }

    public C01813_Jm(C02797_aCO c02797_aCO, C01953_MT c01953_MT, int n) {
        this(c02797_aCO, false, n, c01953_MT);
    }

    public C01813_Jm(C02797_aCO c02797_aCO, boolean bl, int n, C01953_MT c01953_MT) {
        this.textColor = c02797_aCO;
        this.textShadow = bl;
        this.fontSize = n;
        this.guiFont = c01953_MT;
    }

    public C02797_aCO getTextColor() {
        return this.textColor;
    }

    public void p(C02797_aCO c02797_aCO) {
        this.textColor = c02797_aCO;
    }

    public boolean Jg() {
        return this.textShadow;
    }

    public float Jh() {
        return this.fontSize;
    }

    public float Ji() {
        return (float)this.fontSize * C05125_db.getInstance().fu().hy().getScaleFactor();
    }

    public C01813_Jm by(int n) {
        this.fontSize = n;
        return this;
    }

    public void b(C01953_MT c01953_MT) {
        this.guiFont = c01953_MT;
    }

    public C01953_MT Jj() {
        return this.guiFont != null ? this.guiFont : C01813_Jm.Jn();
    }

    public void cR(boolean bl) {
        this.textShadow = bl;
    }

    public C01813_Jm Jk() {
        this.minecraftRendering = true;
        return this;
    }

    public boolean Jl() {
        return this.minecraftRendering;
    }

    public C01813_Jm Jm() {
        C01813_Jm c01813_Jm = new C01813_Jm(this.textColor == null ? null : this.textColor.brl(), this.textShadow, this.fontSize, this.guiFont);
        if (this.minecraftRendering) {
            c01813_Jm.Jk();
        }
        return c01813_Jm;
    }

    private static C01953_MT Jn() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        return c02608_Ym != null ? c02608_Ym.getBetterframesConfig().getDefaultFont() : C01953_MT.ROBOTO_REGULAR;
    }

    public C01813_Jm Jo() {
        try {
            return this.Jm();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new RuntimeException(cloneNotSupportedException);
        }
    }

    public /* synthetic */ Object clone() {
        return this.Jm();
    }
}

