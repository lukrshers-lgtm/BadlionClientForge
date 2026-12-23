/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05239_fj;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

@C02754_aBY(bpX="3.9")
public class C03629_aaP
extends C02615_Yt {
    private static final String aTM = "/who";
    private static final String aTN = "/map";
    @C02746_aBQ
    private final MutableBoolean runAutoMap = new MutableBoolean(false);

    public C03629_aaP() {
        super(C01883_LC.cW("AutoWho"), C01883_LC.cW("Automatically type /who when joining Bedwars"), false, C02618_Yw.HYPIXEL);
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.HYPIXEL_CHANGE_LOCATION);
    }

    @Override
    public void reset() {
        super.reset();
        this.runAutoMap.setValue(false);
        this.refreshSettingsPage();
    }

    @Override
    public void onEvent(Event event) {
        if (!(this.isEnabled() && this.getActiveModProfile().getHypixelDetector().atB() && event instanceof C05239_fj)) {
            return;
        }
        C05239_fj c05239_fj = (C05239_fj)event;
        C03255_aKw.N04287_b n04287_b = c05239_fj.kQ();
        if (n04287_b == null || n04287_b.bEl() == null) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C02444_Vh c02444_Vh = c02374_UQ.YN().cJ(8);
        if (c02444_Vh.isEmpty() || c02444_Vh.kC() == null) {
            return;
        }
        if (c02444_Vh.kC().aaA() && n04287_b.bEl().equals("BEDWARS") && n04287_b.beM() != null) {
            this.fj(aTM);
            if (this.runAutoMap.isTrue()) {
                this.fj(aTN);
            }
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Auto Map", new Object[0]), C01883_LC.b("Run the command {0} when the game starts.", aTN), this.runAutoMap)});
        return c02585_YP.r(this);
    }

    private void fj(String string) {
        C05125_db.getInstance().fs().push(string);
    }
}

