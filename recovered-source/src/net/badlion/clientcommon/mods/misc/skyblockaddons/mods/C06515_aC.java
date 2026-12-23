/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06437_I;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06516_aD;
import net.badlion.clientcommon.util.C07022_cB;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06515_aC
extends C04084_aiu {
    private final transient MutableInt[] bHM = new MutableInt[5];
    private final transient C07049_cx bLJ = new C06516_aD(this);
    private transient int adj = 0;
    private transient C02367_UJ bLK = null;
    private transient C02367_UJ bLL = null;
    private transient String bLM = null;
    private transient boolean bLN = false;
    private transient boolean bLO = false;
    private transient C06437_I.N07874_c bLP = null;
    private transient boolean bLQ = false;
    private transient int bGH;
    private transient int bGI;
    private transient int bGJ = 0;
    private transient int bLR;

    public C06515_aC() {
        super("VoidgloomInfo", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.23125f, 0.33333334f, 220.0f, 154.0f, 1920, 1080));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        int n;
        C04083_ait c04083_ait;
        if (event instanceof C05206_fC && (c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons()).isEnabled() && c04083_ait.showVoidgloomInfo.isTrue()) {
            this.aDZ();
            int n2 = 3;
            double d2 = 0.0;
            for (String string : this.aSz()) {
                this.a(this.bHM[this.bGJ++], 0.0f, (float)n2, string, c04083_ait.fancyFont.booleanValue(), C07022_cB.bIr);
                double d3 = this.iJ(string);
                if (d3 > d2) {
                    d2 = d3;
                }
                n2 += 11;
            }
            int n3 = (int)(d2 * 2.0) + 10;
            n = n2 * 2 + 10;
            this.aEa();
            if (this.bGH == 0 && this.bGI == 0) {
                this.bGH = n3;
                this.bGI = n;
                this.bLJ.update("init");
            } else if (n3 != this.bGH || n != this.bGI) {
                this.bGH = n3;
                this.bGI = n;
                this.bLJ.update(null);
            }
            this.bGJ = 0;
        }
        if (event instanceof C05223_fT) {
            c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (c04083_ait.isEnabled() && c04083_ait.showVoidgloomInfo.isTrue()) {
                C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
                C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                if (c02599_Yd != null && c02374_UQ != null) {
                    if (this.adj == 0) {
                        double d4 = 100.0;
                        n = 0;
                        Object object = c02599_Yd.getEntities().iterator();
                        block1: while (object.hasNext()) {
                            C02367_UJ c02367_UJ = object.next();
                            double d5 = c02367_UJ.f(c02374_UQ);
                            if (!c02367_UJ.Xo() || !(d5 < d4)) continue;
                            double d6 = c02367_UJ.lO();
                            double d7 = c02367_UJ.lP();
                            double d8 = c02367_UJ.lQ();
                            List<C02367_UJ> list = c02599_Yd.e(d6 - 0.5, d7 + 2.5, d8 - 0.5, d6 + 0.5, d7 + 3.5, d8 + 0.5);
                            for (C02367_UJ c02367_UJ2 : list) {
                                if (!c02367_UJ2.WP() || !c02367_UJ2.WQ() || !c02367_UJ2.WR().contains("Voidgloom Seraph")) continue;
                                this.bLK = c02367_UJ2;
                                this.bLL = c02367_UJ;
                                d4 = d5;
                                n = 1;
                                this.bLR = 0;
                                continue block1;
                            }
                        }
                        if (n == 0) {
                            ++this.bLR;
                            if (this.bLR > 5) {
                                this.bLK = null;
                                this.bLL = null;
                            }
                        }
                        if (this.bLK != null) {
                            this.bLM = this.bLK.WR();
                            this.bLO = false;
                            if (this.bLK instanceof C02373_UP && (object = ((C02373_UP)this.bLL).Yp()) != null && object.alX().aay()) {
                                this.bLO = true;
                            }
                        } else {
                            this.bLM = null;
                            this.bLO = false;
                        }
                    }
                    this.bLN = C04083_ait.bhp.gF("SOUL_CRY") != 0L;
                    this.bLP = C04083_ait.bhG.I(c02374_UQ.lO(), c02374_UQ.lP(), c02374_UQ.lQ());
                    this.bLQ = C04083_ait.bhG.aGO();
                    this.adj = (this.adj + 1) % 10;
                } else {
                    this.adj = 0;
                }
            } else {
                this.adj = 0;
            }
        }
        super.onEvent(event);
    }

    public List<String> aSz() {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(this.bLM == null ? (Object)((Object)C02489_WZ.RED) + C01883_LC.b("No boss nearby", new Object[0]) : this.bLM);
        arrayList.add((Object)((Object)C02489_WZ.DARK_RED) + C01883_LC.b("Use Ferocity: {0}", this.bLN ? (Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("YES", new Object[0]) : (Object)((Object)C02489_WZ.RED) + C01883_LC.b("NO", new Object[0])));
        arrayList.add((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Holding Beacon: {0}", this.bLO ? (Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("YES", new Object[0]) : (Object)((Object)C02489_WZ.RED) + C01883_LC.b("NO", new Object[0])));
        arrayList.add((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Beacon Placed: {0}", this.bLP != null ? C02489_WZ.GOLD.toString() + this.bLP.aHb().x + " " + this.bLP.aHb().y + " " + this.bLP.aHb().z : (Object)((Object)C02489_WZ.RED) + C01883_LC.b("NO", new Object[0])));
        arrayList.add((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Skulls Nearby: {0}", this.bLQ ? (Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("YES", new Object[0]) : (Object)((Object)C02489_WZ.RED) + C01883_LC.b("NO", new Object[0])));
        return arrayList;
    }

    public double iJ(String string) {
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.booleanValue()) {
            float f2 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
            return (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2, string);
        }
        return C05125_db.minecraft.UP().cq(string);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showVoidgloomInfo.isTrue() && C04617_asx.isOnSkyblock() && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInEnd();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showVoidgloomInfo.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Voidgloom Info", new Object[0]);
    }

    static /* synthetic */ int a(C06515_aC c06515_aC) {
        return c06515_aC.bGH;
    }

    static /* synthetic */ int b(C06515_aC c06515_aC) {
        return c06515_aC.bGI;
    }

    static /* synthetic */ C05203_f c(C06515_aC c06515_aC) {
        return c06515_aC.defaultBox;
    }

    static /* synthetic */ C05203_f d(C06515_aC c06515_aC) {
        return c06515_aC.defaultBox;
    }
}

