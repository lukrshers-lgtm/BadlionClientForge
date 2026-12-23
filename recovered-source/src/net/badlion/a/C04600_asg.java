/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04151_akH;
import net.badlion.a.C04342_ann;
import net.badlion.a.C04356_aoA;
import net.badlion.a.C04361_aoF;
import net.badlion.a.C04598_ase;
import net.badlion.a.C04601_ash;
import net.badlion.a.C04614_asu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05230_fa;
import net.badlion.a.C05243_fn;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.util.C06988_bU;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04600_asg
extends C04084_aiu {
    private static final C02797_aCO bIr = new C02797_aCO(-1);
    private final transient C06988_bU bRp = new C06988_bU(50);
    private final transient C04708_aui bFN = new C04708_aui(this);
    private transient int bGJ = 0;
    private transient int bGH;
    private transient int bGI;
    private transient boolean bWc = false;
    private transient double bWd = 0.0;
    private final transient C07049_cx bLJ = new C04601_ash(this);
    @C02746_aBQ
    private final MutableBoolean showStatsDisplay = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean autoDetectArea = new MutableBoolean(true);
    @C02746_aBQ
    private N05841_a currentDisplayOption = N05841_a.FLOOR_I;
    @C02746_aBQ
    private final MutableBoolean currentSessionOnly = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean splitDisplay = new MutableBoolean(true);

    public C04600_asg() {
        super("Skyblock Stats Display", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.5f, 0.5f, 640.0f, 360.0f, 1920, 1080));
    }

    @Override
    public boolean isEnabled() {
        return this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.showStatsDisplay.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        this.showStatsDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Enable Stats Showcase", new Object[0]);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.GUI_CLICK_MOUSE);
        this.registerEvent(C06391_a.ITEM_TOOLTIP_RENDER);
    }

    private void bal() {
        this.defaultBox.setSize(this.bGH, this.bGI);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05230_fa || event instanceof C05243_fn && C04617_asx.isInDungeon()) {
            if (C05125_db.minecraft.UQ() == null) {
                return;
            }
            C02438_Vb c02438_Vb = C05125_db.minecraft.UQ().Zi();
            if (!(c02438_Vb instanceof C02437_Va) || ((C02437_Va)c02438_Vb).ZS() < 31) {
                if (this.bWc) {
                    this.bWc = false;
                    this.bWd = 0.0;
                }
                return;
            }
            if (event instanceof C05243_fn) {
                C05243_fn c05243_fn = (C05243_fn)event;
                C02444_Vh c02444_Vh = c02438_Vb.cJ(c05243_fn.kX());
                if (!c02444_Vh.isEmpty() && c02444_Vh.aaN() && c02444_Vh.aaO().ej("display") && c02444_Vh.getDisplayName().equals("\u00a7aOpen Reward Chest")) {
                    C02425_VO c02425_VO = c02444_Vh.aaO().en("display");
                    if (c02425_VO.ej("Lore")) {
                        C02426_VP c02426_VP = c02425_VO.n("Lore", 8);
                        for (int i = 0; i < c02426_VP.adB(); ++i) {
                            String string = c02426_VP.cZ(i);
                            if (string.contains("FREE")) {
                                this.bWc = false;
                                this.bWd = 0.0;
                                return;
                            }
                            if (!string.contains(" Coins")) continue;
                            double d2 = Double.parseDouble(C02489_WZ.getTextWithoutFormattingCodes(string.substring(0, string.indexOf(" ")).replace(",", "")));
                            this.bWc = true;
                            this.bWd = d2;
                            break;
                        }
                    }
                } else {
                    this.bWc = false;
                    this.bWd = 0.0;
                }
            } else if (this.bWc && this.bWd > 0.0) {
                C04083_ait.bhE.I(this.bWd);
                C04151_akH.N05290_a n05290_a = C04600_asg.aRU().aRP().a(C04083_ait.bhE.aJf());
                n05290_a.I(n05290_a.aJs() + this.bWd);
                C04083_ait.bhr.save();
                if (C04600_asg.bat()) {
                    C04151_akH.N05290_a n05290_a2 = C04600_asg.aRU().fJ(true).a(C04083_ait.bhE.aJf());
                    n05290_a2.I(n05290_a2.aJs() + this.bWd);
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        N05841_a n05841_a;
        if (C04083_ait.bhB.getProfileName() == null) {
            return;
        }
        if (this.graphicModeSettings.jp().isFalse()) {
            this.graphicModeSettings.jp().setValue(true);
        }
        boolean bl2 = (n05841_a = this.bam()) != null && n05841_a.name().startsWith("FLOOR");
        boolean bl3 = false;
        List<Pair<String, String>> list = this.QG();
        if (list == null) {
            return;
        }
        int n = 0;
        if (bl2) {
            bl3 = true;
        }
        if (!bl2 && list.size() >= 15) {
            n = list.size() / 2;
            bl3 = true;
        }
        int n2 = 3;
        int n3 = 3;
        int n4 = 0;
        int n5 = 0;
        this.bn(this.bGH, this.bGI);
        boolean bl4 = false;
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        double d5 = 0.0;
        for (Pair<String, String> pair : list) {
            String string = pair.getA();
            String string2 = pair.getB();
            boolean bl5 = false;
            if (this.getActiveModProfile().getSkyblockAddons().aDb().baj().isTrue()) {
                boolean bl6 = bl5 = string.contains(C01883_LC.b("Dungeon Stats", new Object[0])) || string.contains(C01883_LC.b("Your Dungeon Stats", new Object[0]));
            }
            if (this.splitDisplay.isTrue() && bl3 && (!bl2 && n5 == n || bl2 && bl5)) {
                n3 = (int)((double)n3 + (d2 + d4 + 5.0));
                n2 = 3;
                bl4 = true;
            }
            double d6 = this.a(this.bRp.iC(this.bGJ++), (float)n3, (float)n2, string, bIr);
            if (!bl4) {
                if (d6 > d2) {
                    d2 = d6;
                }
            } else if (d6 > d3) {
                d3 = d6;
            }
            if (!string2.isEmpty()) {
                double d7 = bl4 ? d3 : d2;
                double d8 = this.a(this.bRp.iC(this.bGJ++), (float)((double)n3 + d7), (float)n2, string2, bIr);
                if (!bl4) {
                    if (d8 > d4) {
                        d4 = d8;
                    }
                } else if (d8 > d5) {
                    d5 = d8;
                }
            }
            if ((n2 += 10) > n4) {
                n4 = n2;
            }
            ++n5;
        }
        double d9 = d2 + d3 + d4 + d5 + 15.0;
        int n6 = n4 * 2 + 10;
        int n7 = (int)(d9 * 2.0);
        if (this.graphicModeSettings.jg().isEnabled()) {
            this.bFN.c(0.0f, 0.0f, n7, n6, this.graphicModeSettings.jg());
        }
        this.aEa();
        if (this.bGH == 0 && this.bGI == 0) {
            this.bGH = n7;
            this.bGI = n6;
            this.bLJ.update("init");
        } else if (n7 != this.bGH || n6 != this.bGI) {
            this.bGH = n7;
            this.bGI = n6;
            this.bLJ.update(null);
        }
        this.bGJ = 0;
    }

    public N05841_a bam() {
        N05841_a n05841_a = this.autoDetectArea.isTrue() ? this.ban() : this.baq();
        return n05841_a;
    }

    private List<Pair<String, String>> QG() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<Pair<String, String>>();
        N05841_a n05841_a = this.bam();
        if (n05841_a == null) {
            return null;
        }
        boolean bl = this.currentSessionOnly.booleanValue();
        if (n05841_a.name().startsWith("FLOOR")) {
            C04146_akC c04146_akC;
            C04151_akH c04151_akH = C04600_asg.aRU().fJ(bl);
            boolean bl2 = false;
            if (C04083_ait.bhE.aJf() != null) {
                bl2 = true;
                c04146_akC = this.autoDetectArea.isTrue() ? C04083_ait.bhE.aJf() : this.a(n05841_a);
            } else {
                c04146_akC = this.a(n05841_a);
            }
            if (c04146_akC == null) {
                return null;
            }
            C04151_akH.N05290_a n05290_a = c04151_akH.a(c04146_akC);
            String string = C01883_LC.b("Session", new Object[0]);
            this.a(arrayList, "\u00a7c\u00a7l" + C01883_LC.b("{0} Stats", c04146_akC.getNameTranslated()) + (bl ? " " + string : ""), "");
            for (C04614_asu c04614_asu : c04146_akC.getDrops()) {
                this.a(arrayList, (Object)((Object)c04614_asu.getRarity().getColorCode()) + c04614_asu.getDisplayName() + ": ", (Object)((Object)c04614_asu.getRarity().getColorCode()) + String.valueOf(n05290_a.a(c04614_asu)));
            }
            long l = bl2 ? n05290_a.aJN() + C04083_ait.bhE.aJm() : n05290_a.aJN();
            this.a(arrayList, (Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Time Spent", new Object[0]) + ": ", "\u00a7b" + C04600_asg.formatTime(l));
            this.a(arrayList, (Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Coins Spent", new Object[0]) + ": ", "\u00a7b" + C06431_C.format(n05290_a.aJs()));
            C04598_ase c04598_ase = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDb();
            if (c04598_ase.bak().isFalse() && c04598_ase.baj().isTrue()) {
                arrayList.addAll(C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDb().gc(C05125_db.getInstance().fD().isOpen()));
            }
        } else if (n05841_a == N05841_a.MYTHOLOGICAL) {
            C04342_ann c04342_ann = C04600_asg.aRU().fL(bl);
            this.a(arrayList, (Object)((Object)C02489_WZ.RED) + "\u00a7l" + C01883_LC.b("Mythological Stats", new Object[0]) + (bl ? " " + C01883_LC.b("Session", new Object[0]) : ""), "");
            this.a(arrayList, (Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Coins Obtained", new Object[0]) + ": ", "\u00a76" + C06431_C.format(c04342_ann.aPB()));
            this.a(arrayList, (Object)((Object)C02489_WZ.GOLD) + "Crown of Greeds: ", "\u00a76" + c04342_ann.aPD());
            this.a(arrayList, (Object)((Object)C02489_WZ.AQUA) + "Washed Up Souvenirs: ", "\u00a7b" + c04342_ann.aPF());
            this.a(arrayList, "Griffin Feathers: ", "\u00a7f" + c04342_ann.aPC());
            this.a(arrayList, (Object)((Object)C02489_WZ.RED) + "Minotaurs: ", "\u00a7c" + c04342_ann.aPI());
            this.a(arrayList, (Object)((Object)C02489_WZ.RED) + "Minos Hunters: ", "\u00a7c" + c04342_ann.aPG());
            this.a(arrayList, (Object)((Object)C02489_WZ.RED) + "Minos Champions: ", "\u00a7c" + c04342_ann.aPJ());
            this.a(arrayList, (Object)((Object)C02489_WZ.GOLD) + "Minos Inquisitors: ", "\u00a76" + c04342_ann.aPK());
            this.a(arrayList, (Object)((Object)C02489_WZ.GRAY) + "Siamese Lynxes: ", "\u00a77" + c04342_ann.aPH());
            this.a(arrayList, (Object)((Object)C02489_WZ.DARK_GREEN) + "Gaia Constructs: ", "\u00a72" + c04342_ann.aPE());
        } else if (n05841_a.name().startsWith("FISHING")) {
            FishingData.Event event;
            FishingData fishingData = C04600_asg.aRU().fK(bl);
            if (this.autoDetectArea.isTrue()) {
                event = n05841_a == N05841_a.FISHING_CRIMSON_ISLE ? FishingData.Event.CRIMSON_ISLE : C04083_ait.bhL.aOh();
                if (!C04083_ait.bhL.aOf()) {
                    return null;
                }
            } else {
                FishingData.Event event2 = this.currentDisplayOption == N05841_a.FISHING_WINTER ? FishingData.Event.WINTER : (this.currentDisplayOption == N05841_a.FISHING_FESTIVAL ? FishingData.Event.FESTIVAL : (this.currentDisplayOption == N05841_a.FISHING_SPOOKY ? FishingData.Event.SPOOKY : (this.currentDisplayOption == N05841_a.FISHING_CRIMSON_ISLE ? FishingData.Event.CRIMSON_ISLE : (this.currentDisplayOption == N05841_a.CRYSTAL_HOLLOWS ? FishingData.Event.CRYSTAL_HOLLOWS : (event = this.currentDisplayOption == N05841_a.FISHING_OASIS ? FishingData.Event.OASIS : FishingData.Event.NORMAL)))));
            }
            if (event == null) {
                return null;
            }
            FishingData.a a2 = fishingData.a(event);
            this.a(arrayList, (Object)((Object)event.getColor()) + "\u00a7l" + C01883_LC.b("{0} Fishing", event.getName()) + (bl ? " " + C01883_LC.b("Session", new Object[0]) : ""), "");
            this.a(arrayList, (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Creatures Caught", new Object[0]) + ": ", "\u00a7a" + a2.aNX());
            this.a(arrayList, (Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Good Catches", new Object[0]) + ": ", "\u00a76" + a2.aNZ());
            this.a(arrayList, (Object)((Object)C02489_WZ.DARK_PURPLE) + C01883_LC.b("Great Catches", new Object[0]) + ": ", "\u00a75" + a2.aOa());
            Object object = event.getSeaCreatures().iterator();
            while (object.hasNext()) {
                C04356_aoA c04356_aoA = object.next();
                this.a(arrayList, (Object)((Object)c04356_aoA.getRarity().getColorCode()) + c04356_aoA.getName() + ": ", (Object)((Object)c04356_aoA.getRarity().getColorCode()) + String.valueOf(a2.a(c04356_aoA)));
            }
            Object object2 = event == FishingData.Event.WINTER ? "Yeti" : (event == FishingData.Event.NORMAL ? "Emperor" : (object = event == FishingData.Event.CRIMSON_ISLE ? "Jawbus" : null));
            if (object != null) {
                this.a(arrayList, (Object)((Object)C02489_WZ.GRAY) + "Last " + (String)object + ": ", (Object)((Object)C02489_WZ.GRAY) + (a2.aOb() <= 0L ? "None" : C04600_asg.formatTime(System.currentTimeMillis() - a2.aOb()) + " ago"));
                this.a(arrayList, (Object)((Object)C02489_WZ.GRAY) + "Sea Cr. Since " + (String)object + ": ", (Object)((Object)C02489_WZ.GRAY) + String.valueOf(a2.aOc()));
            }
        } else if (n05841_a == N05841_a.THE_MIST) {
            DwarvenMinesData dwarvenMinesData = C04600_asg.aRU().fM(bl);
            this.a(arrayList, (Object)((Object)C02489_WZ.GRAY) + "\u00a7l" + C01883_LC.b("The Mist", new Object[0]) + (bl ? " " + C01883_LC.b("Session", new Object[0]) : ""), "");
            this.a(arrayList, (Object)((Object)C02489_WZ.GOLD) + "Bags of Coins: ", (Object)((Object)C02489_WZ.GOLD) + String.valueOf(dwarvenMinesData.aOP()));
            this.a(arrayList, (Object)((Object)C02489_WZ.BLUE) + "Voltas: ", (Object)((Object)C02489_WZ.BLUE) + String.valueOf(dwarvenMinesData.aOL()));
            this.a(arrayList, (Object)((Object)C02489_WZ.BLUE) + "Sorrows: ", (Object)((Object)C02489_WZ.BLUE) + String.valueOf(dwarvenMinesData.aOM()));
            this.a(arrayList, (Object)((Object)C02489_WZ.GOLD) + "Plasmas: ", (Object)((Object)C02489_WZ.GOLD) + String.valueOf(dwarvenMinesData.aON()));
            this.a(arrayList, (Object)((Object)C02489_WZ.LIGHT_PURPLE) + "Ghostly Boots: ", (Object)((Object)C02489_WZ.LIGHT_PURPLE) + String.valueOf(dwarvenMinesData.aOO()));
        } else if (n05841_a == N05841_a.CRYSTAL_HOLLOWS) {
            DwarvenMinesData dwarvenMinesData = C04600_asg.aRU().fM(bl);
            this.a(arrayList, (Object)((Object)C02489_WZ.GOLD) + "\u00a7l" + C01883_LC.b("Crystal Hollows", new Object[0]) + (bl ? " " + C01883_LC.b("Session", new Object[0]) : ""), "");
            int n = 0;
            for (C04614_asu c04614_asu : DwarvenMinesData.CRYSTAL_HOLLOW_GEMSTONES) {
                n += dwarvenMinesData.a(c04614_asu);
            }
            this.a(arrayList, (Object)((Object)C02489_WZ.DARK_GREEN) + "Rough Gemstones: ", (Object)((Object)C02489_WZ.DARK_GREEN) + String.valueOf(n));
            this.a(arrayList, (Object)((Object)C02489_WZ.GREEN) + "Gemstone Powder: ", (Object)((Object)C02489_WZ.GREEN) + String.valueOf(dwarvenMinesData.aOT()));
            this.a(arrayList, (Object)((Object)C02489_WZ.YELLOW) + "Mithril Powder: ", (Object)((Object)C02489_WZ.YELLOW) + String.valueOf(dwarvenMinesData.aOU()));
        }
        return arrayList;
    }

    private void a(List<Pair<String, String>> list, String string, String string2) {
        list.add(Pair.of(string, string2));
    }

    @Override
    public void reset() {
        this.showStatsDisplay.setValue(false);
        this.autoDetectArea.setValue(true);
        this.currentDisplayOption = N05841_a.FLOOR_I;
        this.currentSessionOnly.setValue(false);
        this.splitDisplay.setValue(true);
        super.reset();
        this.graphicModeSettings.jh().setEnabled(false);
        this.graphicModeSettings.jg().setEnabled(false);
    }

    public N05841_a ban() {
        if (!C04617_asx.isOnSkyblock()) {
            return null;
        }
        if (C04617_asx.isInDungeon()) {
            return this.c(C04083_ait.bhE.aJf());
        }
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        FishingData.Event event = C04083_ait.bhL.aOh();
        if (event != null && C04083_ait.bhL.aOf()) {
            return event == FishingData.Event.WINTER ? N05841_a.FISHING_WINTER : (event == FishingData.Event.CRIMSON_ISLE ? N05841_a.FISHING_CRIMSON_ISLE : (event == FishingData.Event.CRYSTAL_HOLLOWS ? N05841_a.FISHING_CRYSTAL_HOLLOWS : (event == FishingData.Event.OASIS ? N05841_a.FISHING_OASIS : (event == FishingData.Event.FESTIVAL ? N05841_a.FISHING_FESTIVAL : (event == FishingData.Event.SPOOKY ? N05841_a.FISHING_SPOOKY : (event == FishingData.Event.NORMAL ? N05841_a.FISHING : null))))));
        }
        if (c04617_asx == C04617_asx.THE_MIST) {
            return N05841_a.THE_MIST;
        }
        if (c04617_asx != null && c04617_asx.isCrystalHollows()) {
            return N05841_a.CRYSTAL_HOLLOWS;
        }
        if (c04617_asx != null && c04617_asx.isInNether()) {
            return N05841_a.FISHING_CRIMSON_ISLE;
        }
        C02446_Vj c02446_Vj = C05125_db.minecraft.UQ().YN();
        for (int i = 0; i < 8; ++i) {
            String string;
            C02444_Vh c02444_Vh = c02446_Vj.getContents().get(i);
            if (c02444_Vh.isEmpty() || !(string = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName())).equalsIgnoreCase("Ancestral Spade")) continue;
            return N05841_a.MYTHOLOGICAL;
        }
        return null;
    }

    public N05841_a c(C04146_akC c04146_akC) {
        return c04146_akC == C04146_akC.FLOOR_0 ? N05841_a.FLOOR_0 : (c04146_akC == C04146_akC.FLOOR_I ? N05841_a.FLOOR_I : (c04146_akC == C04146_akC.FLOOR_II ? N05841_a.FLOOR_II : (c04146_akC == C04146_akC.FLOOR_III ? N05841_a.FLOOR_III : (c04146_akC == C04146_akC.FLOOR_IV ? N05841_a.FLOOR_IV : (c04146_akC == C04146_akC.FLOOR_V ? N05841_a.FLOOR_V : (c04146_akC == C04146_akC.FLOOR_VI ? N05841_a.FLOOR_VI : (c04146_akC == C04146_akC.FLOOR_VII ? N05841_a.FLOOR_VII : null)))))));
    }

    public C04146_akC a(N05841_a n05841_a) {
        return n05841_a == N05841_a.FLOOR_0 ? C04146_akC.FLOOR_0 : (n05841_a == N05841_a.FLOOR_I ? C04146_akC.FLOOR_I : (n05841_a == N05841_a.FLOOR_II ? C04146_akC.FLOOR_II : (n05841_a == N05841_a.FLOOR_III ? C04146_akC.FLOOR_III : (n05841_a == N05841_a.FLOOR_IV ? C04146_akC.FLOOR_IV : (n05841_a == N05841_a.FLOOR_V ? C04146_akC.FLOOR_V : (n05841_a == N05841_a.FLOOR_VI ? C04146_akC.FLOOR_VI : (n05841_a == N05841_a.FLOOR_VII ? C04146_akC.FLOOR_VII : null)))))));
    }

    public static String formatTime(long l) {
        String string;
        if (l <= 0L) {
            return C01883_LC.b("None", new Object[0]);
        }
        long l2 = l / 1000L % 60L;
        long l3 = l / 60000L % 60L;
        long l4 = l / 3600000L % 24L;
        long l5 = l / 86400000L;
        StringBuilder stringBuilder = new StringBuilder();
        if (l5 > 0L) {
            stringBuilder.append(l5).append("d");
        }
        if (l4 > 0L) {
            stringBuilder.append(l4).append("h");
        }
        if (l5 == 0L && l3 > 0L) {
            stringBuilder.append(l3).append("m");
        }
        if (l5 == 0L && l2 > 0L) {
            stringBuilder.append(l2).append("s");
        }
        if ((string = stringBuilder.toString()).isEmpty()) {
            return C01883_LC.b("Now", new Object[0]);
        }
        return string;
    }

    public MutableBoolean bao() {
        return this.showStatsDisplay;
    }

    public MutableBoolean bap() {
        return this.autoDetectArea;
    }

    public N05841_a baq() {
        return this.currentDisplayOption;
    }

    public void b(N05841_a n05841_a) {
        this.currentDisplayOption = n05841_a;
    }

    public MutableBoolean bar() {
        return this.currentSessionOnly;
    }

    public MutableBoolean bas() {
        return this.splitDisplay;
    }

    public static C04361_aoF aRU() {
        return C04083_ait.bhr.aFf().aFg().ir(C04083_ait.bhB.getProfileName());
    }

    public static boolean bat() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCZ().bar().isTrue();
    }

    static /* synthetic */ void a(C04600_asg c04600_asg) {
        c04600_asg.bal();
    }

    public static enum N05841_a {
        FISHING("Fishing"),
        FISHING_WINTER("Fishing (Winter)"),
        FISHING_FESTIVAL("Fishing (Festival)"),
        FISHING_SPOOKY("Fishing (Spooky)"),
        FISHING_CRIMSON_ISLE("Fishing (Crimson Isle)"),
        FISHING_CRYSTAL_HOLLOWS("Fishing (Crystal Hollows)"),
        FISHING_OASIS("Fishing (Oasis)"),
        MYTHOLOGICAL("Mythological"),
        FLOOR_0("Dungeon Floor Entrance"),
        FLOOR_I("Dungeon Floor I"),
        FLOOR_II("Dungeon Floor II"),
        FLOOR_III("Dungeon Floor III"),
        FLOOR_IV("Dungeon Floor IV"),
        FLOOR_V("Dungeon Floor V"),
        FLOOR_VI("Dungeon Floor VI"),
        FLOOR_VII("Dungeon Floor VII"),
        THE_MIST("The Mist"),
        CRYSTAL_HOLLOWS("Crystal Hollows");

        private final String niceName;

        private N05841_a(String string2) {
            this.niceName = string2;
        }

        public String getNiceName() {
            return this.niceName;
        }
    }
}

