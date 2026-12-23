/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;

public abstract class C04490_aqc {
    protected int adj = 0;

    protected C04490_aqc() {
    }

    public abstract boolean p(C02508_Ws var1);

    public abstract void a(C02508_Ws var1, int var2, int var3, float var4);

    public void a(C02508_Ws c02508_Ws, int n, int n2, int n3) {
    }

    public void b(C02508_Ws c02508_Ws, int n, int n2, int n3) {
    }

    public void a(C02508_Ws c02508_Ws, int n) {
    }

    public void a(C02508_Ws c02508_Ws, int n, int n2, int n3, long l) {
    }

    public void KO() {
        ++this.adj;
    }

    public void aVO() {
    }

    public void aVP() {
    }

    public void uY() {
    }

    public boolean a(C02508_Ws c02508_Ws, int n, char c2, boolean bl) {
        return false;
    }

    public boolean C(Class<?> clazz) {
        return true;
    }

    public boolean aVQ() {
        return true;
    }

    public boolean aVR() {
        return true;
    }

    public boolean aVS() {
        return false;
    }

    protected void aVT() {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().isEnabled() || C05125_db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().beX()) {
            C05125_db.iY.f(0, 0, C05125_db.minecraft.UK(), C05125_db.minecraft.UL(), -804253680);
        }
    }
}

