/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;
import net.badlion.a.C03388_aNW;

@C03376_aNK
public class C03387_aNV {
    private C03388_aNW animationType;
    private int framesPerAnimation;

    public C03387_aNV(C03388_aNW c03388_aNW, int n) {
        this.animationType = c03388_aNW;
        this.framesPerAnimation = n;
    }

    public C03388_aNW bIo() {
        return this.animationType;
    }

    public int bIp() {
        return this.framesPerAnimation;
    }

    public void a(C03388_aNW c03388_aNW) {
        this.animationType = c03388_aNW;
    }

    public void jt(int n) {
        this.framesPerAnimation = n;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03387_aNV)) {
            return false;
        }
        C03387_aNV c03387_aNV = (C03387_aNV)object;
        if (!c03387_aNV.G(this)) {
            return false;
        }
        if (this.bIp() != c03387_aNV.bIp()) {
            return false;
        }
        C03388_aNW c03388_aNW = this.bIo();
        C03388_aNW c03388_aNW2 = c03387_aNV.bIo();
        return !(c03388_aNW == null ? c03388_aNW2 != null : !((Object)((Object)c03388_aNW)).equals((Object)c03388_aNW2));
    }

    protected boolean G(Object object) {
        return object instanceof C03387_aNV;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.bIp();
        C03388_aNW c03388_aNW = this.bIo();
        n2 = n2 * 59 + (c03388_aNW == null ? 43 : ((Object)((Object)c03388_aNW)).hashCode());
        return n2;
    }

    public String toString() {
        return "PetAnimationData(animationType=" + (Object)((Object)this.bIo()) + ", framesPerAnimation=" + this.bIp() + ")";
    }
}

