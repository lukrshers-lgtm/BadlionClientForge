/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;
import net.badlion.a.C03449_aOe;

@C03376_aNK
public class C03448_aOd {
    public static final C03448_aOd DEFAULT = new C03448_aOd();
    private C03449_aOe animationType = C03449_aOe.SINGLE;
    private float transitionTime = 0.2f;

    public C03449_aOe bIF() {
        return this.animationType;
    }

    public float bIG() {
        return this.transitionTime;
    }

    public void a(C03449_aOe c03449_aOe) {
        this.animationType = c03449_aOe;
    }

    public void ex(float f2) {
        this.transitionTime = f2;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03448_aOd)) {
            return false;
        }
        C03448_aOd c03448_aOd = (C03448_aOd)object;
        if (!c03448_aOd.G(this)) {
            return false;
        }
        if (Float.compare(this.bIG(), c03448_aOd.bIG()) != 0) {
            return false;
        }
        C03449_aOe c03449_aOe = this.bIF();
        C03449_aOe c03449_aOe2 = c03448_aOd.bIF();
        return !(c03449_aOe == null ? c03449_aOe2 != null : !((Object)((Object)c03449_aOe)).equals((Object)c03449_aOe2));
    }

    protected boolean G(Object object) {
        return object instanceof C03448_aOd;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + Float.floatToIntBits(this.bIG());
        C03449_aOe c03449_aOe = this.bIF();
        n2 = n2 * 59 + (c03449_aOe == null ? 43 : ((Object)((Object)c03449_aOe)).hashCode());
        return n2;
    }

    public String toString() {
        return "ModelAnimationProperties(animationType=" + (Object)((Object)this.bIF()) + ", transitionTime=" + this.bIG() + ")";
    }
}

