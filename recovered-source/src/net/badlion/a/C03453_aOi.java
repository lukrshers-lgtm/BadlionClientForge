/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C03376_aNK;
import net.badlion.a.C03454_aOj;
import net.badlion.a.C03455_aOk;
import net.badlion.a.C03456_aOl;

@C03376_aNK
public class C03453_aOi {
    private final List<String> particles;
    private final boolean hasGlow;
    private final boolean moveDown;
    private final int maxAge;
    private final float spawnRate;
    private final C03455_aOk moveType;
    private final boolean colorFromSetting;
    private final List<C03454_aOj> colors;
    private final List<C03456_aOl> minecraftParticles;

    public C03453_aOi(List<String> list, boolean bl, boolean bl2, int n, float f2, C03455_aOk c03455_aOk, boolean bl3, List<C03454_aOj> list2, List<C03456_aOl> list3) {
        this.particles = list;
        this.hasGlow = bl;
        this.moveDown = bl2;
        this.maxAge = n;
        this.spawnRate = f2;
        this.moveType = c03455_aOk;
        this.colorFromSetting = bl3;
        this.colors = list2;
        this.minecraftParticles = list3;
    }

    public C03455_aOk bIT() {
        if (this.moveType == null) {
            return C03455_aOk.NORMAL;
        }
        return this.moveType;
    }

    public boolean bIU() {
        return this.minecraftParticles != null && !this.minecraftParticles.isEmpty();
    }

    public List<String> bIV() {
        return this.particles;
    }

    public boolean bIW() {
        return this.hasGlow;
    }

    public boolean bIX() {
        return this.moveDown;
    }

    public int bIY() {
        return this.maxAge;
    }

    public float bIZ() {
        return this.spawnRate;
    }

    public boolean bJa() {
        return this.colorFromSetting;
    }

    public List<C03454_aOj> bJb() {
        return this.colors;
    }

    public List<C03456_aOl> bJc() {
        return this.minecraftParticles;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03453_aOi)) {
            return false;
        }
        C03453_aOi c03453_aOi = (C03453_aOi)object;
        if (!c03453_aOi.G(this)) {
            return false;
        }
        if (this.bIW() != c03453_aOi.bIW()) {
            return false;
        }
        if (this.bIX() != c03453_aOi.bIX()) {
            return false;
        }
        if (this.bIY() != c03453_aOi.bIY()) {
            return false;
        }
        if (Float.compare(this.bIZ(), c03453_aOi.bIZ()) != 0) {
            return false;
        }
        if (this.bJa() != c03453_aOi.bJa()) {
            return false;
        }
        List<String> list = this.bIV();
        List<String> list2 = c03453_aOi.bIV();
        if (list == null ? list2 != null : !((Object)list).equals(list2)) {
            return false;
        }
        C03455_aOk c03455_aOk = this.bIT();
        C03455_aOk c03455_aOk2 = c03453_aOi.bIT();
        if (c03455_aOk == null ? c03455_aOk2 != null : !((Object)((Object)c03455_aOk)).equals((Object)c03455_aOk2)) {
            return false;
        }
        List<C03454_aOj> list3 = this.bJb();
        List<C03454_aOj> list4 = c03453_aOi.bJb();
        if (list3 == null ? list4 != null : !((Object)list3).equals(list4)) {
            return false;
        }
        List<C03456_aOl> list5 = this.bJc();
        List<C03456_aOl> list6 = c03453_aOi.bJc();
        return !(list5 == null ? list6 != null : !((Object)list5).equals(list6));
    }

    protected boolean G(Object object) {
        return object instanceof C03453_aOi;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + (this.bIW() ? 79 : 97);
        n2 = n2 * 59 + (this.bIX() ? 79 : 97);
        n2 = n2 * 59 + this.bIY();
        n2 = n2 * 59 + Float.floatToIntBits(this.bIZ());
        n2 = n2 * 59 + (this.bJa() ? 79 : 97);
        List<String> list = this.bIV();
        n2 = n2 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        C03455_aOk c03455_aOk = this.bIT();
        n2 = n2 * 59 + (c03455_aOk == null ? 43 : ((Object)((Object)c03455_aOk)).hashCode());
        List<C03454_aOj> list2 = this.bJb();
        n2 = n2 * 59 + (list2 == null ? 43 : ((Object)list2).hashCode());
        List<C03456_aOl> list3 = this.bJc();
        n2 = n2 * 59 + (list3 == null ? 43 : ((Object)list3).hashCode());
        return n2;
    }

    public String toString() {
        return "CloakParticleData(particles=" + this.bIV() + ", hasGlow=" + this.bIW() + ", moveDown=" + this.bIX() + ", maxAge=" + this.bIY() + ", spawnRate=" + this.bIZ() + ", moveType=" + (Object)((Object)this.bIT()) + ", colorFromSetting=" + this.bJa() + ", colors=" + this.bJb() + ", minecraftParticles=" + this.bJc() + ")";
    }
}

