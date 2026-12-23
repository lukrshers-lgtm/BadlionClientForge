/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02581_YL;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04780_awA;
import net.badlion.a.C04782_awC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04831_awz
extends C06681_bF {
    @C02746_aBQ
    C02797_aCO textColor = new C02797_aCO(-1);
    @C02746_aBQ
    C04780_awA.N06077_a displayMode = C04780_awA.N06077_a.ICON;
    @C02746_aBQ
    @C02754_aBY(bpX="4.4.1")
    C02797_aCO hungerBarOverlayColor = new C02797_aCO(-1192156);
    @C02746_aBQ
    @C02754_aBY(bpX="4.4.1")
    MutableBoolean itemHoverStat = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.4.1")
    N06132_a mode = N06132_a.MODERN;
    private final transient C04782_awC ckP;
    private final transient C04780_awA ckQ;

    public C04831_awz() {
        super(C01883_LC.cW("Saturation"), C01883_LC.cW("Display your saturation level"), false, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991139-Saturation-Mod");
        this.iconDimension = new C06935_aU(114, 114);
        this.names.addAll(Arrays.asList("Food", "Hunger"));
        this.cdc = true;
        this.horizontalAlignment = null;
        this.verticalAlignment = null;
        this.ckQ = new C04780_awA(this);
        this.ckP = new C04782_awC(this);
    }

    @Override
    public Set<C02581_YL> getModTags() {
        HashSet<C02581_YL> hashSet = new HashSet<C02581_YL>();
        hashSet.add(C02581_YL.PVE);
        hashSet.add(C02581_YL.FACTIONS);
        hashSet.add(C02581_YL.UHC);
        return hashSet;
    }

    @Override
    public void init() {
        super.init();
        this.ckQ.init();
    }

    @Override
    public void reset() {
        this.mode = N06132_a.MODERN;
        this.ckQ.reset();
        this.ckP.reset();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.NONE).a(new C02584_YO[]{new C02654_Zf<N06132_a>(C01883_LC.b("Mode", new Object[0]), this.mode, N06132_a.values(), this::a, N06132_a::getDisplayName)});
        if (this.mode == N06132_a.LEGACY) {
            this.ckQ.b(c02585_YP);
        } else {
            this.ckP.b(c02585_YP);
        }
        return c02585_YP.r(this);
    }

    private void a(N06132_a n06132_a) {
        if (this.mode == n06132_a) {
            return;
        }
        this.mode = n06132_a;
        if (n06132_a == N06132_a.MODERN) {
            C05203_f c05203_f = this.mz();
            this.getActiveModProfile().unregisterBox(c05203_f);
            this.getActiveModProfile().removeBox(c05203_f);
        } else {
            this.getActiveModProfile().registerBox(this.mz());
        }
        this.refreshSettingsPage();
    }

    @Override
    public C05203_f aDT() {
        if (this.mode == N06132_a.MODERN) {
            return null;
        }
        return this.displayMode.defaultBox;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled() && this.mode == N06132_a.LEGACY) {
            this.ckQ.render();
        }
        super.onEvent(event);
    }

    void a(int n, int n2, C07042_cq c07042_cq) {
        this.a(0, 0, n, n2, c07042_cq);
    }

    public static C04782_awC bkK() {
        return C05125_db.getInstance().getActiveModProfile().getSaturation().ckP;
    }

    static enum N06132_a {
        LEGACY(C01883_LC.cW("Legacy")),
        MODERN(C01883_LC.cW("Modern"));

        private final String displayName;

        private N06132_a(String string2) {
            this.displayName = string2;
        }

        public String getDisplayName() {
            return C01883_LC.translate(this.displayName, new Object[0]);
        }
    }
}

