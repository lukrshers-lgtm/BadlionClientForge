/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05122_dY;
import net.badlion.a.C05123_dZ;
import net.badlion.a.C05177_ea;
import net.badlion.a.C05294_gl;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;

@C02744_aBO
public class C05121_dX
implements C05294_gl {
    private C02565_Xw.N03455_a loadKey = C02565_Xw.N03455_a.KEY_DIVIDE;
    private C02565_Xw.N03455_a moveKey = C02565_Xw.N03455_a.KEY_SUBTRACT;
    private C02565_Xw.N03455_a exportKey = C02565_Xw.N03455_a.KEY_MULTIPLY;
    private boolean migratedKeys = false;
    private C05295_gm loadKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_DIVIDE, false, false, false);
    private C05295_gm moveKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_SUBTRACT, false, false, false);
    private C05295_gm exportKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_MULTIPLY, false, false, false);

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.loadKeybind.b(this.loadKey);
            this.moveKeybind.b(this.moveKey);
            this.exportKeybind.b(this.exportKey);
            this.migratedKeys = true;
        }
        this.loadKeybind.c(C02565_Xw.N03455_a.KEY_DIVIDE);
        this.moveKeybind.c(C02565_Xw.N03455_a.KEY_SUBTRACT);
        this.exportKeybind.c(C02565_Xw.N03455_a.KEY_MULTIPLY);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Schematica", new Object[0]), C01883_LC.b("Load Menu", new Object[0]), this.loadKeybind, new C05122_dY(this)), new C05296_gn(C01883_LC.b("Schematica", new Object[0]), C01883_LC.b("Move Menu", new Object[0]), this.moveKeybind, new C05123_dZ(this)), new C05296_gn(C01883_LC.b("Schematica", new Object[0]), C01883_LC.b("Export Menu", new Object[0]), this.exportKeybind, new C05177_ea(this)));
    }

    public C05295_gm jB() {
        return this.loadKeybind;
    }

    public C05295_gm jC() {
        return this.moveKeybind;
    }

    public C05295_gm jD() {
        return this.exportKeybind;
    }
}

