/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04147_akD;
import net.badlion.a.C04151_akH;
import net.badlion.a.C04599_asf;
import net.badlion.a.C04600_asg;
import net.badlion.a.C04614_asu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05214_fK;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04598_ase
extends C04084_aiu {
    private static final C02797_aCO bIr = new C02797_aCO(-1);
    private final transient MutableInt[] bHM = new MutableInt[20];
    private final transient C04708_aui bFN = new C04708_aui(this);
    private final transient C07049_cx bLJ = new C04599_asf(this);
    private transient int bGJ = 0;
    private transient int bGH;
    private transient int bGI;
    private transient C04600_asg bWa;
    @C02746_aBQ
    private final MutableBoolean showDungeonStats = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showSeparateBox = new MutableBoolean(false);

    public C04598_ase() {
        super("Floor Stats Display", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.5f, 0.5f, 375.0f, 205.0f, 1920, 1080));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public boolean isEnabled() {
        if (this.bWa == null) {
            this.bWa = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCZ();
        }
        return this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.showDungeonStats.isTrue() && this.showSeparateBox.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        if (this.showSeparateBox.booleanValue()) {
            this.showDungeonStats.setValue(false);
            super.setDisabled();
        }
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Stats Showcase - Separate Dungeon Stats", new Object[0]);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.SERVER_SET_SLOT);
    }

    @Override
    public void reset() {
        super.reset();
        this.graphicModeSettings.jh().setEnabled(false);
        this.graphicModeSettings.jg().setEnabled(false);
        this.showDungeonStats.setValue(false);
        this.showSeparateBox.setValue(false);
    }

    @Override
    public void onEvent(Event event) {
        if (C04617_asx.isInDungeon() && event instanceof C05214_fK) {
            C04146_akC c04146_akC = C04083_ait.bhE.aJf();
            if (c04146_akC == null) {
                return;
            }
            C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
            if (c02508_Ws != null && !c02508_Ws.afV()) {
                return;
            }
            C05214_fK c05214_fK = (C05214_fK)event;
            C02444_Vh c02444_Vh = c05214_fK.lA();
            C02444_Vh c02444_Vh2 = c05214_fK.lB();
            if (c02444_Vh.isEmpty() && !c02444_Vh2.isEmpty() || !c02444_Vh.isEmpty() && !c02444_Vh2.isEmpty() && c02444_Vh2.getStackSize() > c02444_Vh.getStackSize()) {
                Optional<C02425_VO> optional = c02444_Vh2.aaP();
                if (!optional.isPresent()) {
                    return;
                }
                C02425_VO c02425_VO = optional.get();
                String string = c02425_VO.getString("id");
                for (C04614_asu c04614_asu : c04146_akC.getDrops()) {
                    if (!c04614_asu.getSkyblockID().equals(string) || C04598_ase.a(c02425_VO, string, c04614_asu)) continue;
                    C04600_asg.aRU().aRP().a(c04146_akC).b(c04614_asu);
                    if (!C04600_asg.bat()) break;
                    C04600_asg.aRU().fJ(true).a(c04146_akC).b(c04614_asu);
                    break;
                }
            }
        }
        super.onEvent(event);
    }

    private static boolean a(C02425_VO c02425_VO, String string, C04614_asu c04614_asu) {
        if (c04614_asu.getExtraId() != null) {
            switch (string) {
                case "RUNE": {
                    C02425_VO c02425_VO2 = c02425_VO.en("runes");
                    Set<String> set = c02425_VO2.adz();
                    if (!set.isEmpty() && c04614_asu.getExtraId().equals(set.iterator().next())) break;
                    return true;
                }
                case "ENCHANTED_BOOK": {
                    Set<String> set;
                    C02425_VO c02425_VO3 = c02425_VO.en("enchantments");
                    if (c02425_VO3 == null || (set = c02425_VO3.adz()).size() != 1) break;
                    String string2 = set.iterator().next();
                    if ((string2 = string2 + ";" + c02425_VO3.ek(string2)).equals(c04614_asu.getExtraId())) break;
                    return true;
                }
                case "POTION": {
                    C02425_VO c02425_VO4;
                    String string3;
                    C02426_VP c02426_VP = c02425_VO.n("effects", 10);
                    if (c02426_VP == null || c02426_VP.adB() != 1 || (string3 = (c02425_VO4 = c02426_VP.cY(0)).getString("effect") + ";" + c02425_VO4.ek("level")).equals(c04614_asu.getExtraId())) break;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    protected void eF(boolean bl) {
        if (C04083_ait.bhB.getProfileName() == null || this.showSeparateBox.isFalse()) {
            return;
        }
        if (this.graphicModeSettings.jp().isFalse()) {
            this.graphicModeSettings.jp().setValue(true);
        }
        C04600_asg.N05841_a n05841_a = this.bWa.bam();
        boolean bl2 = C05125_db.getInstance().fD().isOpen();
        if (bl2) {
            n05841_a = C04600_asg.N05841_a.FLOOR_I;
        }
        if (n05841_a == null || !n05841_a.name().startsWith("FLOOR")) {
            return;
        }
        List<Pair<String, String>> list = this.gc(bl2);
        int n = 3;
        int n2 = 3;
        double d2 = 0.0;
        double d3 = 0.0;
        boolean bl3 = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
        this.bn(this.bGH, this.bGI);
        for (Pair<String, String> pair : list) {
            String string = pair.getA();
            String string2 = pair.getB();
            int n3 = this.bGJ++;
            double d4 = this.a(this.bHM[n3], (float)n, (float)n2, string, bl3, bIr);
            if (d4 > d2) {
                d2 = d4;
            }
            if (!string2.isEmpty()) {
                int n4 = this.bGJ++;
                double d5 = this.a(this.bHM[n4], (float)((double)n + d2), (float)n2, string2, bl3, bIr);
                if (d5 > d3) {
                    d3 = d5;
                }
            }
            n2 += 10;
        }
        double d6 = (double)n + d2 + d3 + 5.0;
        int n5 = n2 * 2 + 10;
        int n6 = (int)(d6 * 2.0);
        if (this.graphicModeSettings.jg().isEnabled()) {
            this.bFN.c(0.0f, 0.0f, n6, n5, this.graphicModeSettings.jg());
        }
        if (this.bGH == 0 && this.bGI == 0) {
            this.bGH = n6;
            this.bGI = n5;
            this.bLJ.update("init");
        } else if (n6 != this.bGH || n5 != this.bGI) {
            this.bGH = n6;
            this.bGI = n5;
            this.bLJ.update(null);
        }
        this.bGJ = 0;
        this.aEa();
    }

    public List<Pair<String, String>> gc(boolean bl) {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<Pair<String, String>>();
        boolean bl2 = this.bWa.bar().booleanValue();
        C04151_akH c04151_akH = C04600_asg.aRU().fJ(bl2);
        boolean bl3 = C04083_ait.bhE.aJf() != null;
        C04147_akD c04147_akD = C04083_ait.bhE;
        this.a(arrayList, "\u00a7c\u00a7l" + (bl3 ? C01883_LC.b("Dungeon Stats", new Object[0]) : C01883_LC.b("Your Dungeon Stats", new Object[0])), "");
        if (bl3) {
            this.a(arrayList, (Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("Wither Doors Opened", new Object[0]) + ": ", "\u00a77" + (bl ? "Preview" : Integer.valueOf(c04147_akD.aJo())));
            this.a(arrayList, (Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Time Elapsed", new Object[0]) + ": ", "\u00a76" + (bl ? "Preview" : C04600_asg.formatTime(c04147_akD.aJm())));
            this.a(arrayList, (Object)((Object)C02489_WZ.DARK_RED) + C01883_LC.b("Blood Room Opened", new Object[0]) + ": ", "\u00a74" + (bl ? "Preview" : (c04147_akD.aJg() <= 0L ? C01883_LC.b("No", new Object[0]) : C04600_asg.formatTime(c04147_akD.aJg() - c04147_akD.aJt()))));
            String string = bl ? "Preview" : (c04147_akD.aJg() <= 0L ? C01883_LC.b("No", new Object[0]) : C04600_asg.formatTime(c04147_akD.aJh() - c04147_akD.aJg()));
            this.a(arrayList, (Object)((Object)C02489_WZ.DARK_RED) + C01883_LC.b("Blood Room Cleared", new Object[0]) + ": ", "\u00a74" + string);
            if (c04147_akD.aJf() != null && c04147_akD.aJf() != C04146_akC.FLOOR_0) {
                String string2 = bl ? "Preview" : (c04147_akD.aJi() == -1L || c04147_akD.aJk() == -1L ? C01883_LC.b("No", new Object[0]) : C04600_asg.formatTime(c04147_akD.aJk() - c04147_akD.aJi()));
                this.a(arrayList, (Object)((Object)C02489_WZ.DARK_RED) + C01883_LC.b("Boss Clear Time", new Object[0]) + ": ", "\u00a74" + string2);
            }
        } else {
            this.a(arrayList, (Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("Wither Doors Opened", new Object[0]) + ": ", "\u00a77" + (bl ? "Preview" : Integer.valueOf(c04151_akH.aJo())));
            this.a(arrayList, (Object)((Object)C02489_WZ.DARK_RED) + C01883_LC.b("Blood Rooms Opened", new Object[0]) + ": ", "\u00a74" + (bl ? "Preview" : Integer.valueOf(c04151_akH.aJI())));
        }
        this.a(arrayList, (Object)((Object)C02489_WZ.RED) + C01883_LC.b("Puzzle Fails", new Object[0]) + ": ", "\u00a7c" + (bl ? "Preview" : Integer.valueOf(bl3 ? c04147_akD.aJp() : c04151_akH.aJp())));
        this.a(arrayList, (Object)((Object)C02489_WZ.RED) + C01883_LC.b("Deaths", new Object[0]) + ": ", "\u00a7c" + (bl ? "Preview" : Integer.valueOf(bl3 ? c04147_akD.aIK() : c04151_akH.aJK())));
        return arrayList;
    }

    private void a(List<Pair<String, String>> list, String string, String string2) {
        list.add(Pair.of(string, string2));
    }

    public MutableBoolean baj() {
        return this.showDungeonStats;
    }

    public MutableBoolean bak() {
        return this.showSeparateBox;
    }

    static /* synthetic */ int a(C04598_ase c04598_ase) {
        return c04598_ase.bGH;
    }

    static /* synthetic */ int b(C04598_ase c04598_ase) {
        return c04598_ase.bGI;
    }

    static /* synthetic */ C05203_f c(C04598_ase c04598_ase) {
        return c04598_ase.defaultBox;
    }

    static /* synthetic */ C05203_f d(C04598_ase c04598_ase) {
        return c04598_ase.defaultBox;
    }
}

