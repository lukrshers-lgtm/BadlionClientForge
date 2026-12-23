/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01576_FN;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04576_asI;
import net.badlion.a.C04577_asJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C04575_asH
extends C02615_Yt {
    private final transient C04577_asJ soundsMod;
    private transient C04576_asI bXq;
    private final transient List<String> bXr = new ArrayList<String>();
    private transient N05807_a bXs;

    public C04575_asH(C04577_asJ c04577_asJ) {
        super(C01883_LC.cW("Sounds Mod"), C01883_LC.cW("Sounds"), false, new C02618_Yw[0]);
        this.soundsMod = c04577_asJ;
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSoundsMod();
    }

    public void setName(String string) {
        this.name = string;
    }

    public void a(String string, C04576_asI c04576_asI) {
        this.name = string;
        this.bXq = c04576_asI;
    }

    @Override
    public void reset() {
        if (this.bXq != null) {
            this.bXq.subCategories.forEach(c04576_asI -> c04576_asI.volume.setValue(1.0));
            super.reset();
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares().getValue();
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.NONE);
        C01576_FN c01576_FN = new C01576_FN(this, c05656_nc, C01883_LC.b("Nested", new Object[0]), f2);
        C01576_FN c01576_FN2 = new C01576_FN(this, c05656_nc, C01883_LC.b("Sounds", new Object[0]), f2);
        boolean bl2 = false;
        for (C04576_asI c04576_asI : this.bXq.subCategories) {
            if (c04576_asI.subCategories != null && !c04576_asI.subCategories.isEmpty()) {
                bl2 = true;
                c01576_FN.a(c04576_asI.bXx, this.soundsMod.a(c05656_nc, c04576_asI, bl, false, () -> {
                    this.bXs = this.bXs == null ? new N05807_a(null, this.bXq.bXw) : new N05807_a(this.bXs, this.bXq.bXw);
                }));
                continue;
            }
            c01576_FN2.a(c04576_asI.bXx, this.c(c04576_asI));
        }
        if (bl2) {
            c02587_YR.K(c01576_FN);
        }
        c02587_YR.K(c01576_FN2);
        return c02585_YP.r(this);
    }

    private C06310_zu<?> b(C04576_asI c04576_asI) {
        C02474_WK c02474_WK = c04576_asI.getResourceLocation();
        return ((C01300_AC)new C01300_AC(C05272_gP.wh).f(() -> {
            C04577_asJ.bXB = true;
            if (C05125_db.minecraft.b(c02474_WK, c04576_asI.volume.floatValue())) {
                C05125_db.minecraft.q(() -> C05125_db.minecraft.c(c02474_WK, c04576_asI.volume.floatValue()));
            } else {
                C05125_db.minecraft.q(() -> C05125_db.minecraft.a(c02474_WK, c04576_asI.volume.floatValue()));
            }
        })).i(() -> {
            if (C05125_db.minecraft.b(c02474_WK, c04576_asI.volume.floatValue())) {
                return C05272_gP.xh;
            }
            return C05272_gP.wh;
        });
    }

    private C06310_zu<?> c(C04576_asI c04576_asI) {
        String string = c04576_asI.bbk();
        return ((C01325_Ab)new C01325_Ab().bT("sounds-mod-sound-element-container")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + c04576_asI.bbj()).bT("sounds-mod-sound-title"), ((C06309_zt)new C06309_zt().bT("sounds-mod-sound-slider-container")).d(new C06310_zu[]{this.b(c04576_asI), ((C01765_Ir)new C01765_Ir((c01764_Iq, f2) -> {
            c04576_asI.volume.setValue((double)f2);
            if (!this.bXr.contains(string)) {
                this.bXr.add(string);
            }
        }).D(0.0f, 1.0f)).aR(0.1f).aQ(c04576_asI.volume.floatValue()).bT("sounds-mod-sound-slider")})});
    }

    @Override
    public C01343_At.N02094_a getCustomBackButtonCallback() {
        if (!this.bXr.isEmpty()) {
            this.soundsMod.az(this.bXr);
            this.bXr.clear();
        }
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        return () -> {
            if (this.bXs != null) {
                this.a(this.bXs.bXu.bXx, this.bXs.bXu);
                c05656_nc.d(this);
                this.bXs = this.bXs.bXt;
            } else {
                c05656_nc.d(this.getParentMod());
            }
        };
    }

    @Override
    public boolean isEnabled() {
        return this.getParentMod().isEnabled();
    }

    @Override
    public void setEnabled(boolean bl) {
        this.getParentMod().setEnabled(bl);
    }

    public class N05807_a {
        public N05807_a bXt;
        public C04576_asI bXu;

        public N05807_a(N05807_a n05807_a, C04576_asI c04576_asI) {
            this.bXt = n05807_a;
            this.bXu = c04576_asI;
        }
    }
}

