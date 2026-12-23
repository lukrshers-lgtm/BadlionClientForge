/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05179_ec;
import net.badlion.a.C05294_gl;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableDouble;

@C02744_aBO
public class C05178_eb
implements C05294_gl {
    private C02565_Xw.N03455_a openKey = C02565_Xw.N03455_a.KEY_RSHIFT;
    private boolean migratedKeys = false;
    private C05295_gm openKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_RSHIFT, false, false, false);
    private C06966_az quickSlideout = new C06966_az(false);
    private MutableDouble slideoutOpacity = new MutableDouble(0.6);

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.openKeybind.b(this.openKey);
            this.migratedKeys = true;
        }
        this.openKeybind.c(C02565_Xw.N03455_a.KEY_RSHIFT);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Slideout", new Object[0]), C01883_LC.b("Toggle Slideout", new Object[0]), this.openKeybind, new C05179_ec(this)));
    }

    public C05295_gm jv() {
        return this.openKeybind;
    }

    public C06966_az jE() {
        return this.quickSlideout;
    }

    public MutableDouble jF() {
        return this.slideoutOpacity;
    }

    public static enum N06535_a {
        MODS,
        SETTINGS,
        PROFILES;

    }
}

