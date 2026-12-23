/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04894_ayI
extends C02584_YO<C04894_ayI, MutableBoolean> {
    private final MutableBoolean aSo;
    private final C06310_zu<?> cod;
    private final Runnable coe;
    private final Runnable cof;

    public C04894_ayI(String string, MutableBoolean mutableBoolean, C06310_zu<?> c06310_zu, Runnable runnable, Runnable runnable2) {
        super(string);
        this.aSo = mutableBoolean;
        this.cod = c06310_zu;
        this.coe = runnable;
        this.cof = runnable2;
    }

    @Override
    public C06310_zu<?> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        C01570_FH c01570_FH = new C01570_FH(f2, this.getName(), this.getDescription(), new C01346_Aw(this.aSo, mutableBoolean -> this.coe.run()));
        if (this.cod != null) {
            c01570_FH.y(this.cod);
        }
        c01570_FH.y((C06310_zu<?>)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.yw).f(this.cof::run)).c(this.cod == null ? "waypoint-group-list-rendermode" : "", "waypoint-group-list-button-elm")).y(((C01730_II)((C01730_II)new C01730_II(C01883_LC.b("Click to reset to default!", new Object[0]), "modoption").a(C01731_IJ.N02504_a.MOUSE_RIGHT)).cI(true)).cB(true)));
        return c01570_FH;
    }
}

