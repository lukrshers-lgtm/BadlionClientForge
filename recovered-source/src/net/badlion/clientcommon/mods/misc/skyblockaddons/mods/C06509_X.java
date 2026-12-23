/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Calendar;
import java.util.TimeZone;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02618_Yw;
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

public class C06509_X
extends C04084_aiu {
    private static final C02474_WK bJd = C05125_db.jd.n("skyblockaddons", "icons/jacob.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public C06509_X() {
        super("JacobsContestTimer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_CENTER, 0.9f, 0.2f, 147.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        C04083_ait c04083_ait;
        if (event instanceof C05206_fC && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && c04083_ait.showJacobContestTimer.isTrue() && (C04617_asx.isOnSkyblock() || c04083_ait.showJacobContestTimerInOtherGames.isTrue())) {
            this.aDZ();
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("EST"));
            if (calendar.get(12) >= 15) {
                calendar.add(11, 1);
            }
            calendar.set(12, 15);
            calendar.set(13, 0);
            int n = (int)Math.round((double)(calendar.getTimeInMillis() - System.currentTimeMillis()) / 1000.0);
            int n2 = n / 3600;
            int n3 = n / 60 % 60;
            int n4 = n % 60;
            StringBuilder stringBuilder = new StringBuilder();
            if (n2 > 0) {
                stringBuilder.append(n2).append(":");
            }
            if (n3 < 10) {
                stringBuilder.append("0");
            }
            stringBuilder.append(n3).append(":");
            if (n4 < 10) {
                stringBuilder.append("0");
            }
            stringBuilder.append(n4);
            String string = stringBuilder.toString();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.jl.a(bJd);
            C05125_db.iY.b(0, 0, 16.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            C06920_aF.glPopMatrix();
            this.b(18, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.stringRenderId, string, 1.0f, c04083_ait.jacobsContestTimerColor));
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showJacobContestTimer.isTrue() && (C04617_asx.isOnSkyblock() || c04083_ait.showJacobContestTimerInOtherGames.isTrue());
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!C04617_asx.isOnSkyblock()) {
            c04083_ait.showJacobContestTimerInOtherGames.setValue(false);
        } else {
            c04083_ait.showJacobContestTimer.setValue(false);
        }
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Jacob's Farming Contest Timer", new Object[0]);
    }
}

