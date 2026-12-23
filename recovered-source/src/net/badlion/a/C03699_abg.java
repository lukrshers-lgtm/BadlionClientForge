/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03079_aHf;
import net.badlion.a.C03700_abh;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

@C02754_aBY(bpX="4.4.2")
public class C03699_abg
extends C02615_Yt {
    @C02746_aBQ
    private final MutableBoolean autoPartyAccept = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean autoPartyRequireWhitelist = new MutableBoolean(true);
    @C02746_aBQ
    private final List<N04786_a> autoPartyWhitelist = new ArrayList<N04786_a>();
    private transient long aUE = -1L;

    public C03699_abg() {
        super(C01883_LC.cW("Hypixel Utils"), C01883_LC.cW("Various features which provide extra Quality of Life on Hypixel."), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(200, 200);
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        super.init();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        c02585_YP.a(C02580_YK.GENERAL).a((C02584_YO<?, ?>)new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Auto Party Accept", new Object[0]), this.autoPartyAccept, this.refreshSettingsPageCallback()), "sba_item_price", this::refreshSettingsPage).b(this.autoPartyAccept.isTrue(), new C02657_Zi(C01883_LC.b("Whitelisted Users Only", new Object[0]), this.autoPartyRequireWhitelist, this.refreshSettingsPageCallback())).b(this.autoPartyAccept.isTrue() && this.autoPartyRequireWhitelist.isTrue(), C01883_LC.b("Add Auto Party Whitelisted User", new Object[0]), () -> {
            N04786_a n04786_a = new N04786_a("XXXX", "XXXX", null);
            this.autoPartyWhitelist.add(n04786_a);
            this.refreshSettingsPage();
        }).a(this.autoPartyAccept.isTrue() && this.autoPartyRequireWhitelist.isTrue() && !this.autoPartyWhitelist.isEmpty(), "", new C01565_FC(this, f3 - (float)(C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? 20 : 16), this.autoPartyWhitelist, c03080_aHg -> {
            if (c03080_aHg instanceof N04786_a) {
                this.autoPartyWhitelist.remove(c03080_aHg);
            }
        }, (c03080_aHg, f2) -> {
            if (!(c03080_aHg instanceof N04786_a)) {
                return new ArrayList();
            }
            N04786_a n04786_a = (N04786_a)c03080_aHg;
            ArrayList arrayList = new ArrayList();
            arrayList.add(((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Name", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(string -> {
                n04786_a.value = string;
                n04786_a.setName((String)string);
            })).ck(n04786_a.value)}));
            return arrayList;
        })));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled() || !this.autoPartyAccept.isTrue()) {
            return;
        }
        if (event instanceof C05165_eO) {
            this.v(((C05165_eO)event).kE());
        }
        super.onEvent(event);
    }

    private void v(C02555_Xm c02555_Xm) {
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajp());
        if (string != null) {
            for (C02555_Xm c02555_Xm2 : c02555_Xm.ajs()) {
                if (c02555_Xm2.ajx().ajN() == null) continue;
                long l = System.currentTimeMillis();
                if (l - this.aUE < 1000L) {
                    return;
                }
                String string2 = c02555_Xm2.ajx().ajN().getValue();
                if (!this.autoPartyAccept.isTrue() || !string2.contains("/party accept")) continue;
                String string3 = string2.replace("/party accept ", "");
                boolean bl = false;
                if (this.autoPartyRequireWhitelist.isTrue()) {
                    bl = this.autoPartyWhitelist.stream().noneMatch(n04786_a -> n04786_a.isEnabled() && ((N04786_a)n04786_a).value.equalsIgnoreCase(string3));
                    for (N04786_a n04786_a2 : this.autoPartyWhitelist) {
                        if (!n04786_a2.isEnabled() || !n04786_a2.value.equalsIgnoreCase(string3)) continue;
                        bl = false;
                        break;
                    }
                }
                if (bl) continue;
                C05125_db.minecraft.UQ().dP("/party accept " + string3);
                this.aUE = l;
            }
        }
    }

    @Override
    public boolean isEnabled() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB() && super.isEnabled();
    }

    @Override
    public void reset() {
        this.autoPartyAccept.setFalse();
        this.autoPartyRequireWhitelist.setTrue();
        this.autoPartyWhitelist.clear();
        super.reset();
    }

    private static class N04786_a
    extends C03079_aHf {
        @C02746_aBQ
        private String value;

        private N04786_a(String string, String string2) {
            super(string, true);
            this.value = string2;
        }

        @Override
        public String apw() {
            return super.getName();
        }

        @Override
        public String getName() {
            return this.value;
        }

        /* synthetic */ N04786_a(String string, String string2, C03700_abh c03700_abh) {
            this(string, string2);
        }
    }
}

