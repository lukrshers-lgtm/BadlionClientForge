/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04115_ajY;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04602_asi;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05218_fO;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04518_arD
extends C04084_aiu {
    private final transient MutableInt[] bHM = new MutableInt[6];
    private final transient C04708_aui aUG = new C04708_aui(this);
    private transient C04115_ajY bTS = null;
    private transient double bTT = 0.0;

    public C04518_arD() {
        super("SkyblockSkillTracker", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.5f, 0.7f, 340.0f, 145.0f, 1920, 1080));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.SKYBLOCK_EXPERIENCE_UPDATE);
        this.registerEvent(C06391_a.WORLD_SWITCH);
    }

    @Override
    public void onEvent(Event event) {
        C05244_fo c05244_fo;
        C05218_fO c05218_fO;
        C04602_asi.N05844_a n05844_a;
        if (event.getEventType() == C06391_a.RENDER_GAME) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            this.eF(bl);
        }
        if (event.getEventType() == C06391_a.TICK_EVENT && C02524_XH.F((n05844_a = C04083_ait.bhg.g(this.bTS)).baB(), 0.0, 0.01)) {
            this.axJ();
        }
        if (event instanceof C05218_fO && (c05218_fO = (C05218_fO)event).lH()) {
            if (this.bTS != c05218_fO.lI().bav()) {
                return;
            }
            this.bTT += c05218_fO.lJ();
        }
        if (event instanceof C05244_fo && (c05244_fo = (C05244_fo)event).kw().lb()) {
            this.axJ();
        }
    }

    private void axJ() {
        this.bTS = null;
        this.bTT = 0.0;
    }

    @Override
    protected void eF(boolean bl) {
        String string;
        if (!C04083_ait.bhg.bau().isPresent()) {
            return;
        }
        C04602_asi.N05845_b n05845_b = C04083_ait.bhg.bau().get();
        if (this.bTS != n05845_b.bav()) {
            this.axJ();
            this.bTS = n05845_b.bav();
        }
        C04602_asi.N05844_a n05844_a = C04083_ait.bhg.g(this.bTS);
        if (this.bTS == null || C02524_XH.F(this.bTT, 0.0, 0.01)) {
            return;
        }
        this.aDZ();
        boolean bl2 = C04054_aiQ.getSkyblockAddons().fancyFont.isTrue();
        boolean bl3 = this.graphicModeSettings.jp().booleanValue();
        double d2 = n05844_a.baA() - n05844_a.baz();
        int n = (int)Math.ceil(d2 / n05845_b.baD());
        int n2 = 2;
        int n3 = n2 - (bl2 ? 2 : 0);
        int n4 = 11;
        int n5 = this.ayh();
        int n6 = this.ayg();
        this.aUG.c(0.0f, 0.0f, n5, n6, this.graphicModeSettings.jg());
        C06920_aF.glScaled(1.5, 1.5, 1.0);
        this.a(n05844_a.bav().getItem(), n2, n3 + 1);
        C06920_aF.glScaled(0.6666666666666666, 0.6666666666666666, 1.0);
        int n7 = 0;
        String string2 = C02489_WZ.GOLD.toString() + (Object)((Object)C02489_WZ.BOLD) + n05844_a.bav().getSkillName() + " " + n05844_a.getLevel();
        this.a(this.bHM[n7++], (float)(n2 + 13), (float)(n3 + 2), string2, bl2, bl3, C02797_aCO.afV);
        n3 += n4 + 3;
        String string3 = C01883_LC.b("{0}Exp:{1} {2} {3}/{4} {5}", new Object[]{C02489_WZ.GRAY, C02489_WZ.YELLOW, (int)n05844_a.baz(), C02489_WZ.GRAY, C02489_WZ.YELLOW, (int)n05844_a.baA()});
        if (n05844_a.baA() == 0.0) {
            string3 = C01883_LC.b("{0}Overflow:{1} {2}", new Object[]{C02489_WZ.GRAY, C02489_WZ.YELLOW, (int)n05844_a.baz()});
        }
        this.a(this.bHM[n7++], (float)n2, (float)n3, string3, bl2, bl3, C02797_aCO.afV);
        String string4 = C01883_LC.b("{0}Exp/hr:{1} {2}", new Object[]{C02489_WZ.GRAY, C02489_WZ.YELLOW, (int)(n05844_a.baB() * 60.0 * 60.0)});
        this.a(this.bHM[n7++], (float)n2, (float)(n3 += n4), string4, bl2, bl3, C02797_aCO.afV);
        n3 += n4;
        double d3 = (n05844_a.baA() - n05844_a.baz()) / n05844_a.baB();
        if (d3 >= 0.0) {
            string = C01883_LC.b("{0}In:{1} {2}", new Object[]{C02489_WZ.GRAY, C02489_WZ.AQUA, C04569_asB.an((long)(d3 * 1000.0))});
            this.a(this.bHM[n7++], (float)n2, (float)n3, string, bl2, bl3, C02797_aCO.afV);
            n3 += n4;
        }
        if (n >= 0) {
            string = C01883_LC.b("{0}Actions left:{1} {2}", new Object[]{C02489_WZ.GRAY, C02489_WZ.YELLOW, n});
            this.a(this.bHM[n7++], (float)n2, (float)n3, string, bl2, bl3, C02797_aCO.afV);
            n3 += n4;
        }
        string = C01883_LC.b("{0}Session Exp:{1} {2}", new Object[]{C02489_WZ.GRAY, C02489_WZ.YELLOW, (int)this.bTT});
        this.a(this.bHM[n7++], (float)n2, (float)n3, string, bl2, bl3, C02797_aCO.afV);
        this.aEa();
    }

    private C04083_ait getSkyblockAddons() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = this.getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableExpTracker.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public C02615_Yt getParentMod() {
        return this.getSkyblockAddons();
    }

    @Override
    public void setDisabled() {
        this.getSkyblockAddons().enableExpTracker.setFalse();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Skill XP Tracker", new Object[0]);
    }
}

