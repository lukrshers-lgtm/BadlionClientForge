/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04377_aoV;
import net.badlion.a.C04523_arI;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06437_I;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07038_cm;
import net.badlion.clientcommon.util.C07045_ct;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04522_arH
extends C04084_aiu {
    private final transient MutableInt[] bFZ = new MutableInt[8];
    private final transient C04708_aui aUG;
    private final transient Map<C04377_aoV, N05729_a> bTW = new HashMap<C04377_aoV, N05729_a>();
    private transient C04377_aoV bTX = null;

    public C04522_arH() {
        super("SlayerTimer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 450.0f, 170.0f, 1920, 1080));
        this.aUG = new C04708_aui(this);
        for (int i = 0; i < this.bFZ.length; ++i) {
            this.bFZ[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void reset() {
        this.aZs();
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event.getEventType() == C06391_a.RENDER_GAME) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            this.eF(bl);
        }
    }

    @Override
    protected void eF(boolean bl) {
        Object object;
        int n;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (!this.isEnabled() && !bl) {
            return;
        }
        if (!bl && c04083_ait.enableSlayerTimerHUD.isFalse()) {
            return;
        }
        C06437_I c06437_I = C04083_ait.bhG;
        this.aDZ();
        boolean bl2 = c04083_ait.fancyFont.isTrue();
        boolean bl3 = this.graphicModeSettings.jp().booleanValue();
        C02489_WZ c02489_WZ = c04083_ait.slayerTimerTitleColor;
        C02489_WZ c02489_WZ2 = c04083_ait.slayerTimerPrefixColor;
        C02489_WZ c02489_WZ3 = c04083_ait.slayerTimerStatColor;
        int n2 = n = bl2 ? 1 : 2;
        int n3 = bl2 ? 11 : 10;
        int n4 = this.ayh();
        int n5 = this.ayg();
        this.aUG.c(0.0f, 0.0f, n4, n5, this.graphicModeSettings.jg());
        boolean bl4 = bl && c04083_ait.enableSlayerTimerHUD.isFalse();
        String string = C01883_LC.b("{0}Slayer Boss Timer {1}", (Object)((Object)c02489_WZ) + "" + (Object)((Object)C02489_WZ.BOLD), bl4 ? (Object)((Object)C02489_WZ.RED) + "(DISABLED)" : "");
        this.a(this.bFZ[0], (float)n, (float)n2, string, bl2, bl3, C02797_aCO.afV);
        n2 += n3;
        if (C04083_ait.bhG.aGW() != -1L) {
            if (c06437_I.aGZ() != -1L) {
                object = C01883_LC.b("{0}Slayer Boss: {1}", new Object[]{c02489_WZ2, (Object)((Object)c02489_WZ3) + C07045_ct.aO(c06437_I.aGZ())});
                this.a(this.bFZ[1], (float)n, (float)n2, (String)object, bl2, bl3, C02797_aCO.afV);
            } else {
                this.a(this.bFZ[1], (float)n, (float)n2, C01883_LC.b("{0}Slayer Quest Started", new Object[]{C02489_WZ.GREEN}), bl2, bl3, C02797_aCO.afV);
            }
        } else {
            this.a(this.bFZ[1], (float)n, (float)n2, C01883_LC.b("{0}No Active Slayer Quest", new Object[]{C02489_WZ.RED}), bl2, bl3, C02797_aCO.afV);
        }
        this.a(this.bFZ[2], (float)n, (float)(n2 += n3 + (bl2 ? 4 : 3)), C01883_LC.b("{0}Average Stats:", (Object)((Object)c02489_WZ) + "" + (Object)((Object)C02489_WZ.BOLD)), bl2, bl3, C02797_aCO.afV);
        n2 += n3;
        object = this.b(this.bTX);
        if (this.bTX != null && ((Optional)object).isPresent() && ((N05729_a)((Optional)object).get()).bUd > 0) {
            N05729_a n05729_a = (N05729_a)((Optional)object).get();
            this.a(this.bFZ[3], (float)n, (float)n2, C01883_LC.b("{0}Most Recent: {1}", new Object[]{c02489_WZ2, (Object)((Object)c02489_WZ3) + this.bTX.getDisplayName()}), bl2, bl3, C02797_aCO.afV);
            this.a(this.bFZ[4], (float)n, (float)(n2 += n3), C01883_LC.b("{0}Spawning Time: {1}s", new Object[]{c02489_WZ2, (Object)((Object)c02489_WZ3) + C07038_cm.O((double)n05729_a.bUa / 1000.0)}), bl2, bl3, C02797_aCO.afV);
            this.a(this.bFZ[5], (float)n, (float)(n2 += n3), C01883_LC.b("{0}Killing Time: {1}s", new Object[]{c02489_WZ2, (Object)((Object)c02489_WZ3) + C07038_cm.O((double)n05729_a.bUc / 1000.0)}), bl2, bl3, C02797_aCO.afV);
            double d2 = (double)n05729_a.bTY / 1000.0;
            int n6 = (int)(3600.0 / d2);
            this.a(this.bFZ[6], (float)n, (float)(n2 += n3), C01883_LC.b("{0}Kills / Hour: {1}", new Object[]{c02489_WZ2, (Object)((Object)c02489_WZ3) + "" + n6}), bl2, bl3, C02797_aCO.afV);
            int n7 = (int)((double)n6 * n05729_a.bUf);
            this.a(this.bFZ[7], (float)n, (float)(n2 += n3), C01883_LC.b("{0}Experience / Hour: {1}", new Object[]{c02489_WZ2, (Object)((Object)c02489_WZ3) + "" + n7}), bl2, bl3, C02797_aCO.afV);
        } else {
            this.a(this.bFZ[3], (float)n, (float)n2, C01883_LC.b("{0}No Previous Boss Recorded", new Object[]{C02489_WZ.RED}), bl2, bl3, C02797_aCO.afV);
        }
        this.aEa();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableSlayerTimer.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    public void setDisabled() {
        C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableSlayerTimerHUD.setFalse();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Slayer Boss Timer", new Object[0]);
    }

    public void a(C04377_aoV c04377_aoV, double d2) {
        this.bTX = c04377_aoV;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        C06437_I c06437_I = C04083_ait.bhG;
        long l = System.currentTimeMillis() - c06437_I.aGW();
        long l2 = l - c06437_I.aGZ();
        this.b(c04377_aoV).ifPresent(n05729_a -> n05729_a.a(l, l2, c06437_I.aGZ(), d2));
        if (this.isEnabled() && c04083_ait.sendSlayerTimerMessages.isTrue()) {
            C05125_db.minecraft.q(() -> {
                C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                c02374_UQ.f(C06942_ab.mp("  " + C01883_LC.b("{0}{1} Experience Gained: {2}", new Object[]{c04083_ait.slayerTimerPrefixColor, c04377_aoV.getDisplayName(), (Object)((Object)c04083_ait.slayerTimerStatColor) + C07038_cm.format(d2)})));
                c02374_UQ.f(C06942_ab.mp("  " + C01883_LC.b("{0}Boss Spawning Time: {1}s", new Object[]{c04083_ait.slayerTimerPrefixColor, (Object)((Object)c04083_ait.slayerTimerStatColor) + C07038_cm.O((double)l2 / 1000.0)})));
                c02374_UQ.f(C06942_ab.mp("  " + C01883_LC.b("{0}Boss Killing Time: {1}s", new Object[]{c04083_ait.slayerTimerPrefixColor, (Object)((Object)c04083_ait.slayerTimerStatColor) + C07038_cm.O((double)c06437_I.aGZ() / 1000.0)})));
                c02374_UQ.f(C06942_ab.mp("  " + C01883_LC.b("{0}Total Task Time: {1}s", new Object[]{c04083_ait.slayerTimerPrefixColor, (Object)((Object)c04083_ait.slayerTimerStatColor) + C07038_cm.O((double)l / 1000.0)})));
            });
        }
    }

    public void aZs() {
        this.bTW.clear();
    }

    private Optional<N05729_a> b(C04377_aoV c04377_aoV2) {
        if (c04377_aoV2 == null) {
            return Optional.empty();
        }
        return Optional.of(this.bTW.computeIfAbsent(c04377_aoV2, c04377_aoV -> new N05729_a(null)));
    }

    private static class N05729_a {
        private long mF = 0L;
        private long bTY = 0L;
        private long bTZ = 0L;
        private long bUa = 0L;
        private long bUb = 0L;
        private long bUc = 0L;
        private int bUd = 0;
        private double bUe = 0.0;
        private double bUf = 0.0;

        private N05729_a() {
        }

        public void a(long l, long l2, long l3, double d2) {
            ++this.bUd;
            this.bUe += d2;
            this.bUf = this.bUe / (double)this.bUd;
            this.mF += l;
            this.bTY = this.mF / (long)this.bUd;
            this.bTZ += l2;
            this.bUa = this.bTZ / (long)this.bUd;
            this.bUb += l3;
            this.bUc = this.bUb / (long)this.bUd;
        }

        /* synthetic */ N05729_a(C04523_arI c04523_arI) {
            this();
        }
    }
}

