/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.regex.Pattern;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01532_EW;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03951_agT;
import net.badlion.a.C05946_tA;
import net.badlion.a.C05947_tB;
import net.badlion.a.C05948_tC;
import net.badlion.a.C05949_tD;
import net.badlion.a.C05997_tz;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C05996_ty
extends C06310_zu<C05996_ty> {
    private static final Pattern PATTERN = Pattern.compile("[0-9]{1,2}:[0-9]{1,2}");
    private static final C01532_EW Og = new C01532_EW(PATTERN.toString(), new C05997_tz());
    private final C03951_agT Oh;

    public C05996_ty(C03951_agT c03951_agT, String string) {
        this.Oh = c03951_agT;
        this.bT("replay-effects-effect-element");
        this.d(new C06310_zu[]{new C01331_Ah(string).bT("replay-effects-effect-text-title"), new C01331_Ah(C01883_LC.b("Start: ", new Object[0])).bT("replay-effects-effect-text"), ((C06310_zu)((C01518_EI)new C01518_EI(c03951_agT.start.toString(), Og).z(new C05946_tA(this))).ck(this.format(this.Oh.start.longValue()))).bT("replay-effects-effect-input"), new C01331_Ah(C01883_LC.b("End: ", new Object[0])).bT("replay-effects-effect-text"), ((C01518_EI)((C06310_zu)new C01518_EI(c03951_agT.end.toString(), Og).z(new C05947_tB(this))).bT("replay-effects-effect-input")).ck(this.format(this.Oh.end.longValue()))});
    }

    public C06309_zt a(String string, MutableDouble mutableDouble, float f2, float f3, float f4) {
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01331_Ah(string).bT("replay-effects-effect-slider-text");
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah(mutableDouble.toString()).bT("replay-effects-effect-slider-value-text");
        c06310_zuArray[1] = c01331_Ah;
        c06310_zuArray[2] = ((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw(mutableDouble).a(new C05948_tC(this, mutableDouble, c01331_Ah))).bT("replay-effects-effect-slider")).D(f2, f3)).aM(f4);
        return (C06309_zt)((C06309_zt)new C06309_zt().bT("replay-effects-effect-slider-container")).d(c06310_zuArray);
    }

    public C05996_ty wF() {
        this.d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Add Effect", new Object[0])).bT("replay-effects-effect-button")).f(new C05949_tD(this))});
        return this;
    }

    private long bt(String string) {
        String[] stringArray = string.split(":");
        String string2 = stringArray[0];
        String string3 = stringArray[1];
        long l = Long.parseLong(string2) * 60000L;
        long l2 = Long.parseLong(string3) * 1000L;
        return l + l2;
    }

    private String format(long l) {
        long l2 = l / 1000L / 60L;
        long l3 = l / 1000L % 60L;
        String string = Long.toString(l3);
        String string2 = string.length() >= 2 ? string.substring(0, 2) : "0" + string;
        return l2 + ":" + string2;
    }

    static /* synthetic */ Pattern wG() {
        return PATTERN;
    }

    static /* synthetic */ long a(C05996_ty c05996_ty, String string) {
        return c05996_ty.bt(string);
    }

    static /* synthetic */ C03951_agT a(C05996_ty c05996_ty) {
        return c05996_ty.Oh;
    }
}

