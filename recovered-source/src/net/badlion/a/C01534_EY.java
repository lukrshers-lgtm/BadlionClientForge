/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01373_BW;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06314_zy;
import net.badlion.clientcommon.main.Launch;

public class C01534_EY
extends C01348_Ay<C01534_EY> {
    private final C02804_aCV Cf;
    private final C01325_Ab<?> aft;

    public C01534_EY(C02804_aCV c02804_aCV) {
        this.Cf = c02804_aCV;
        this.aft = new C01325_Ab();
        C01373_BW c01373_BW = new C01373_BW(0.0f, true).bQ(false).bP(true).ay(15.0f);
        c01373_BW.o(Collections.singletonList(c02804_aCV));
        c01373_BW.h(C05125_db.getInstance().fo().Q(Launch.BADLION_UUID));
        this.bU("button default-outline default-rounding");
        this.d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("premium-cloak-selection-container-element")).d(new C06310_zu[]{c01373_BW.bT("cloak-reward-selection-player-element"), ((C01325_Ab)this.aft.bT("cloak-reward-selection-bottom-part")).d(new C06310_zu[]{new C06314_zy(c02804_aCV.getName()).g(new C02797_aCO(-741078)).bT("cloak-reward-selection-bottom-text")})})});
    }

    public C02804_aCV Eq() {
        return this.Cf;
    }

    public void Er() {
        this.bT("premium-cloak-selection-container-element-selected");
        this.aft.bT("cloak-reward-selection-bottom-part-color");
    }

    public void Es() {
        this.bU("premium-cloak-selection-container-element-selected");
        this.aft.bU("cloak-reward-selection-bottom-part-color");
    }
}

