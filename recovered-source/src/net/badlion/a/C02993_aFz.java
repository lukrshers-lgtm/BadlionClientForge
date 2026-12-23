/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02988_aFu;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05156_eF;
import net.badlion.a.C05158_eH;
import net.badlion.a.C05193_eq;
import org.joml.Vector4f;

public class C02993_aFz
implements C05158_eH {
    private final C02988_aFu cyn;

    public C02993_aFz(C02988_aFu c02988_aFu) {
        this.cyn = c02988_aFu;
    }

    @Override
    public Vector4f a(C05152_eB c05152_eB, float f2, float f3, float f4, float f5) {
        return this.cyn.a(c05152_eB, f2, f3, f4, f5);
    }

    @Override
    public C05193_eq q(String string) {
        return this.cyn.cr.meshes.get(string);
    }

    @Override
    public C05156_eF.N06506_a cE() {
        return this.cyn.cm.oY;
    }

    @Override
    public void a(C05152_eB c05152_eB) {
        this.cyn.a(c05152_eB);
    }

    @Override
    public C02367_UJ cF() {
        return null;
    }

    @Override
    public void a(C02444_Vh c02444_Vh) {
    }

    @Override
    public void o(float f2) {
    }

    @Override
    public void l(boolean bl) {
    }

    @Override
    public void a(C03456_aOl c03456_aOl, double d2, double d3, double d4, double d5, double d6, double d7) {
    }

    @Override
    public void a(C02444_Vh c02444_Vh, double d2, double d3, double d4, double d5, double d6, double d7) {
    }

    @Override
    public void b(C02444_Vh c02444_Vh) {
    }

    @Override
    public void b(double d2, double d3, double d4, double d5, double d6, double d7) {
    }

    @Override
    public void a(double d2, double d3, double d4, double d5, double d6, double d7, C02425_VO c02425_VO) {
    }
}

