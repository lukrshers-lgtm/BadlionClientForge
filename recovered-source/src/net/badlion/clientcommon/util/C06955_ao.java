/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.util;

import com.google.common.base.Function;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03919_afo;
import net.badlion.a.C03920_afp;
import net.badlion.a.C05125_db;

public class C06955_ao<T> {
    private final Function<T, C02555_Xm> cEV;
    private T cEW;
    private C02555_Xm cEX;
    private boolean state;
    private int counter;
    private int width = -1;
    private String cEY;
    private String cEZ;
    private boolean cFa;

    public C06955_ao(Function<T, C02555_Xm> function) {
        this.cEV = function;
    }

    public void set(T t) {
        if (this.cEW != t) {
            this.cEW = t;
            this.cEX = null;
        }
    }

    public boolean O(T t) {
        this.set(t);
        return this.bBj();
    }

    public T bBh() {
        C02555_Xm c02555_Xm = this.cEX;
        return (T)(c02555_Xm == null ? null : c02555_Xm.aju());
    }

    public C02555_Xm bBi() {
        return this.cEX;
    }

    public boolean bBj() {
        T t;
        boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().booleanValue();
        if (bl != this.cFa) {
            this.width = -1;
            this.cFa = bl;
        }
        C03920_afp c03920_afp = C03919_afo.nickManager;
        boolean bl2 = c03920_afp.isActive();
        boolean bl3 = false;
        if (this.state != bl2) {
            this.state = bl2;
            this.cEX = null;
            this.invalidate();
            bl3 = true;
        }
        if (!bl2) {
            if (this.cEX == null) {
                this.cEX = (C02555_Xm)this.cEV.apply(this.cEW);
                this.invalidate();
                bl3 = true;
            }
            return bl3;
        }
        int n = this.counter;
        int n2 = c03920_afp.axp();
        if (n != n2) {
            this.counter = n2;
            this.cEX = null;
            this.invalidate();
            bl3 = true;
        }
        if ((t = this.cEW) == null) {
            if (this.cEX != null) {
                this.cEX = null;
                this.invalidate();
                bl3 = true;
            }
        } else if (this.cEX == null) {
            this.cEX = c03920_afp.apply((C02555_Xm)this.cEV.apply(t));
            this.invalidate();
            bl3 = true;
        }
        return bl3;
    }

    public String bBk() {
        String string = this.cEY;
        if (string == null) {
            C02555_Xm c02555_Xm = this.cEX;
            this.cEY = c02555_Xm == null ? "" : c02555_Xm.ajq();
            return this.cEY;
        }
        return string;
    }

    public String bBl() {
        String string = this.cEZ;
        if (string == null) {
            C02555_Xm c02555_Xm = this.cEX;
            this.cEZ = c02555_Xm == null ? "" : c02555_Xm.ajr();
            return this.cEZ;
        }
        return string;
    }

    public int getWidth() {
        int n = this.width;
        if (n == -1) {
            this.width = C05125_db.minecraft.UP().cq(this.bBl());
            return this.width;
        }
        return n;
    }

    private void invalidate() {
        this.cEY = null;
        this.cEZ = null;
        this.width = -1;
    }
}

