/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04558_arr
extends C04084_aiu {
    private static final C02474_WK bSV = C05125_db.jd.n("skyblockaddons", "icons/jerry.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public C04558_arr() {
        super("JerryBoxCooldownTimer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.5f, 0.6f, 180.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        C04083_ait c04083_ait;
        if (event instanceof C05206_fC && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && c04083_ait.jerrySpawnCooldown.isTrue() && C04617_asx.isOnSkyblock() && "Jerry".equals(C04083_ait.bhM.aNi())) {
            this.aDZ();
            long l = C04083_ait.bhr.aFf().lastJerryBoxTime;
            long l2 = System.currentTimeMillis() - l;
            StringBuilder stringBuilder = new StringBuilder();
            if (l2 > 360000L) {
                stringBuilder.append("Box available");
            } else {
                l2 /= 1000L;
                l2 = 360L - l2;
                long l3 = l2 / 60L % 60L;
                long l4 = l2 % 60L;
                stringBuilder.append("0");
                stringBuilder.append(l3).append(":");
                if (l4 < 10L) {
                    stringBuilder.append("0");
                }
                stringBuilder.append(l4);
            }
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.jl.a(bSV);
            C05125_db.iY.b(0, 0, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            C06920_aF.glPopMatrix();
            String string = stringBuilder.toString();
            this.b(18, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.stringRenderId, string, 1.0f, C02797_aCO.afV));
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.jerrySpawnCooldown.isTrue() && C04617_asx.isOnSkyblock() && "Jerry".equals(C04083_ait.bhM.aNi());
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.jerrySpawnCooldown.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Jerry Mayor", new Object[0]);
    }
}

