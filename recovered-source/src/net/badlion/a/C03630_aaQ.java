/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03631_aaR;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05521_l;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C03630_aaQ
extends C06681_bF {
    @C02746_aBQ
    private final MutableBoolean showBossBar = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showBossText = new MutableBoolean(true);
    @C02746_aBQ
    MutableBoolean customBar = new MutableBoolean(false);
    @C02746_aBQ
    private C02797_aCO barColor = new C02797_aCO(-9633582);
    @C02746_aBQ
    private C02797_aCO backgroundColor = new C02797_aCO(-13041620);
    @C02746_aBQ
    private C02797_aCO barOutlineColor = new C02797_aCO(-14811079);
    @C02746_aBQ
    private C02797_aCO textColor = new C02797_aCO(-1);
    @C02746_aBQ
    private MutableDouble textPos = new MutableDouble(0.5);
    private transient int aTO = 182;
    private transient List<Pair<C02555_Xm, Float>> aTP = null;
    private transient boolean aTQ;
    private final transient C07049_cx<MutableBoolean> aTR = new C03631_aaR(this);

    public C03630_aaQ() {
        super(C01883_LC.cW("Boss Bar"), C01883_LC.cW("Custom Ender Dragon/Wither boss bar"), true, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991599-BossBar-Mod");
        this.iconDimension = new C06935_aU(111, 78);
        this.names.addAll(Arrays.asList("Ender Dragon bar", "Countdown", "Timer"));
        this.h(new C04991_b(C05521_l.TOP_CENTER, 0.5f, 0.0f, 364.0f, 38.0f, 1920, 1080));
        this.a(C05284_gb.GRAPHICS);
        this.forceAddMod = true;
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Boss Bar", new Object[0]), this.showBossBar, this.aTR), new C02657_Zi(C01883_LC.b("Boss Text", new Object[0]), this.showBossText, this.aTR));
        c02585_YP.fg(C01883_LC.b("Custom", new Object[0])).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Custom Bar", new Object[0]), this.customBar, this.aTR)});
        if (this.customBar.isTrue()) {
            c02585_YP.fg(C01883_LC.b("Custom", new Object[0])).a(new C02668_Zt(C01883_LC.b("Text", new Object[0]), this.textColor), new C02659_Zk(C01883_LC.b("Background", new Object[0]), this.backgroundColor).aoL(), new C02659_Zk(C01883_LC.b("Outline", new Object[0]), this.barOutlineColor).aoL(), new C02659_Zk(C01883_LC.b("Bar", new Object[0]), this.barColor).aoL(), new C02661_Zm(C01883_LC.b("Text Position", new Object[0]), this.textPos, 0.0f, 1.0f, 0.1f));
        }
        return c02585_YP.r(this);
    }

    @Override
    protected void eF(boolean bl) {
        if (this.apK() && C05125_db.getInstance().fD().isOpen()) {
            this.apG();
        }
    }

    private void apG() {
        this.barOutlineColor.awr();
        this.barColor.awr();
        this.backgroundColor.awr();
        if (this.textColor.isEnabled()) {
            this.textColor.awr();
        }
        this.aDZ();
        C06920_aF.glScaled(2.0, 2.0, 1.0);
        int n = 0;
        int n2 = 0;
        if (C05125_db.getInstance().fD().isOpen()) {
            ArrayList<Pair<C02555_Xm, Float>> arrayList = new ArrayList<Pair<C02555_Xm, Float>>();
            arrayList.add(new Pair<C02555_Xm, Float>(C06942_ab.mp("Wither"), Float.valueOf(0.5f)));
            this.aTP = arrayList;
            if (this.apM()) {
                C02555_Xm c02555_Xm = C06942_ab.mp("Wither");
                int n3 = (int)((double)(this.aTO + 3 - C05125_db.minecraft.UP().g(c02555_Xm)) * 0.5);
                C05125_db.minecraft.UP().a(c02555_Xm, n + n3, n2 + 2, null, true);
                n2 += 10;
            }
            if (this.apL()) {
                C06930_aP.a(n, n2 + 1, n + this.aTO, n2 + 3 + 3, 2.0f, -14286818);
                C06930_aP.a(n + 1, n2 + 2, this.aTO - 1, n2 + 3 + 2, 2.0f, -11993031);
                C06930_aP.a(n + 1, n2 + 2, (int)((float)n + (float)this.aTO * 0.5f) - 1, n2 + 3 + 2, 2.0f, -11992948);
            }
        } else {
            Object object;
            if (this.aTP == null) {
                this.aTP = this.dr();
            }
            int n4 = this.aTP.size();
            this.aTP = this.dr();
            if (this.aTP.size() != n4 && ((object = C05125_db.getInstance().fI().r(C05656_nc.rb())) == null || C05656_nc.Gl == this)) {
                this.aTR.update(null);
            }
            for (Pair pair : this.aTP) {
                if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aDc().isEnabled() && C04617_asx.getCurrentLocation() != null && (C04617_asx.getCurrentLocation().isDwarvenMines() || C04617_asx.getCurrentLocation() == C04617_asx.GLACITE_MINESHAFT)) {
                    C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aDc().jI(((C02555_Xm)pair.getA()).ajr());
                }
                if (this.apM()) {
                    C02555_Xm c02555_Xm = (C02555_Xm)pair.getA();
                    if (this.textColor.isEnabled()) {
                        C02555_Xm c02555_Xm2 = C02489_WZ.getTextOnlyWithFormatting(c02555_Xm);
                        int n5 = (int)((double)(this.aTO - C05125_db.minecraft.UP().g(c02555_Xm)) * this.textPos.getValue());
                        C05125_db.minecraft.UP().a(c02555_Xm2, n + n5, n2 + 2, this.textColor, true);
                    } else {
                        int n6 = (int)((double)(this.aTO - C05125_db.minecraft.UP().g(c02555_Xm)) * this.textPos.getValue());
                        C05125_db.minecraft.UP().a(c02555_Xm, n + n6, n2 + 2, this.textColor, true);
                    }
                    n2 += C05125_db.minecraft.UP().h(c02555_Xm) + 1 + 2;
                }
                if (this.apL()) {
                    C06930_aP.a(n, n2 + 2, n + this.aTO, n2 + 3 + 4, 2.0f, this.barOutlineColor.brd());
                    C06930_aP.a(n + 1, n2 + 3, n + this.aTO - 1, n2 + 3 + 3, 2.0f, this.backgroundColor.brd());
                    if (((Float)pair.getB()).floatValue() != 0.0f) {
                        C06930_aP.a(n + 1, n2 + 3, (int)((float)n + (float)this.aTO * ((Float)pair.getB()).floatValue()) - 1, n2 + 3 + 3, 2.0f, this.barColor.brd());
                    }
                    n2 += 5;
                }
                n2 += 2;
            }
        }
        this.aEa();
    }

    private int apH() {
        int n;
        int n2 = 0;
        int n3 = n = this.aTP == null ? 0 : this.aTP.size();
        if (this.showBossText.isTrue()) {
            n2 += 22 * n;
        }
        if (this.showBossBar.isTrue()) {
            n2 += 14 * n;
        }
        return n2 == 0 ? 38 : n2;
    }

    @Override
    public void reset() {
        this.setEnabled(true);
        this.showBossBar.setValue(true);
        this.showBossText.setValue(true);
        this.customBar.setValue(false);
        this.barColor = new C02797_aCO(-9633582);
        this.backgroundColor = new C02797_aCO(-13041620);
        this.barOutlineColor = new C02797_aCO(-14811079);
        this.textColor = new C02797_aCO(-1);
        this.textPos = new MutableDouble(0.5);
        this.aTP = null;
        this.defaultBox.setSize(364.0f, 38.0f);
        this.apN();
        super.reset();
        this.aTR.update(null);
    }

    @Override
    public void init() {
        this.offsetX = -2;
        if (!this.customBar.getValue().booleanValue()) {
            this.bfs();
        }
        super.init();
        this.aTQ = false;
        this.aTR.update(new MutableBoolean(true));
    }

    @Override
    public boolean apI() {
        return this.customBar.booleanValue();
    }

    @Override
    public boolean apJ() {
        return false;
    }

    public List<Pair<C02555_Xm, Float>> dr() {
        return C05125_db.getInstance().fF().dr();
    }

    public boolean apK() {
        return this.customBar.isTrue();
    }

    public boolean apL() {
        return this.showBossBar.isTrue() && this.isEnabled();
    }

    public boolean apM() {
        return this.showBossText.isTrue() && this.isEnabled();
    }

    private void apN() {
        if (this.isEnabled()) {
            C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
            if (this.apI() && !c02608_Ym.isBoxRegistered(this.box)) {
                c02608_Ym.registerBox(this.box);
            } else if (!this.apI() && c02608_Ym.isBoxRegistered(this.box)) {
                c02608_Ym.unregisterBox(this.box);
            }
        }
    }

    public static boolean apO() {
        if (C05125_db.getInstance().fD().isOpen()) {
            return true;
        }
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym == null) {
            return false;
        }
        C03630_aaQ c03630_aaQ = c02608_Ym.getBossBar();
        if (!c03630_aaQ.apK()) {
            return false;
        }
        c03630_aaQ.apG();
        return true;
    }

    static /* synthetic */ void a(C03630_aaQ c03630_aaQ) {
        c03630_aaQ.apN();
    }

    static /* synthetic */ int b(C03630_aaQ c03630_aaQ) {
        return c03630_aaQ.apH();
    }
}

