/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04585_asR;
import net.badlion.a.C04590_asW;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04589_asV
extends C06681_bF {
    @C02746_aBQ
    private final Map<String, Map<String, Integer>> deathTypesCountPerWorld = new HashMap<String, Map<String, Integer>>();
    private final transient C04708_aui aUG;
    private final transient Map<String, MutableInt> bYi = new HashMap<String, MutableInt>();
    private final transient MutableInt bYj = new MutableInt(-1);
    private final transient MutableInt bYk = new MutableInt(-1);
    private transient String bYl = "";

    public C04589_asV() {
        super("SurvivalDeathCounter", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 300.0f, 100.0f, 1920, 1080));
        this.aUG = new C04708_aui(this);
    }

    @Override
    public void init() {
        this.aqY();
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            int n;
            String string = C05125_db.minecraft.VL();
            if (string == null) {
                return;
            }
            if (!this.bYl.equals(string)) {
                this.bYl = string;
                this.aqY();
            }
            Map<String, Integer> map = this.deathTypesCountPerWorld.get(string);
            if (this.deathTypesCountPerWorld.get(string) == null) {
                map = new HashMap<String, Integer>();
                this.deathTypesCountPerWorld.put(string, map);
            }
            C04585_asR c04585_asR = C05125_db.getInstance().getWrapper().getActiveModProfile().getSurvival();
            boolean bl = this.graphicModeSettings.iG().booleanValue();
            boolean bl2 = this.graphicModeSettings.jp().booleanValue();
            this.aDZ();
            int n2 = n = bl ? 1 : 2;
            int n3 = bl ? 11 : 10;
            int n4 = this.ayh();
            int n5 = this.ayg();
            this.aUG.c(0.0f, 0.0f, n4, n5, this.graphicModeSettings.jg());
            this.a(this.bYj, (float)n, (float)n2, C01883_LC.b("{0}Death Counts:", new Object[]{C02489_WZ.BOLD}), bl, bl2, (C02797_aCO)c04585_asR.bbA());
            if (map.isEmpty() || C05125_db.getInstance().fD().isOpen()) {
                this.a(this.bYk, (float)n, (float)(n2 += n3), C01883_LC.b("{0}None", (Object)((Object)C02489_WZ.RED) + " "), bl, bl2, new C02797_aCO(-1));
            } else {
                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    n2 += n3;
                    String string2 = " " + entry.getKey() + ": " + entry.getValue();
                    MutableInt mutableInt = this.bYi.get(entry.getKey());
                    if (mutableInt == null) {
                        mutableInt = new MutableInt(-1);
                        this.bYi.put(entry.getKey(), mutableInt);
                    }
                    this.a(mutableInt, (float)n, (float)n2, string2, bl, bl2, (C02797_aCO)c04585_asR.bbB());
                }
            }
            this.aEa();
        }
        super.onEvent(event);
    }

    public Map<String, Map<String, Integer>> bbP() {
        return this.deathTypesCountPerWorld;
    }

    @Override
    public boolean isEnabled() {
        C04585_asR c04585_asR = C05125_db.getInstance().getWrapper().getActiveModProfile().getSurvival();
        return c04585_asR.a(C04590_asW.DEATH_COUNTER);
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSurvival();
    }

    public void aqY() {
        String string = C05125_db.minecraft.VL();
        if (string == null) {
            return;
        }
        Map<String, Integer> map = this.deathTypesCountPerWorld.get(string);
        int n = 100;
        int n2 = 1 + (map != null ? map.size() : 0);
        double d2 = this.getScaleX();
        this.aDT().setSize(300.0f, n += 10 * n2);
        C05203_f c05203_f = this.mz();
        if (c05203_f == null) {
            return;
        }
        if (c05203_f instanceof C05362_i) {
            C05307_gy.a((C05362_i)c05203_f);
            c05203_f = this.mz();
        }
        c05203_f.setSize((float)(300.0 * d2), (float)((double)n * d2));
    }
}

