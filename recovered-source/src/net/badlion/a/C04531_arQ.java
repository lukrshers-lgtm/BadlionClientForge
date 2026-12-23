/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04179_akj;
import net.badlion.a.C04532_arR;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05231_fb;
import net.badlion.a.C05233_fd;
import net.badlion.a.C05234_fe;
import net.badlion.a.C05243_fn;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07004_bk;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04531_arQ
extends C04084_aiu {
    private static C02442_Vf bUz = C05125_db.minecraft.UX().b(C02382_UY.STAINED_GLASS_PANE).kC();
    private static final List<String> bUA = Arrays.asList("Chronomatron", "Ultrasequencer", "Superpairs", "Experimentation Table");
    private static final C02797_aCO baU = new C02797_aCO();
    private static final short bUB = 49;
    private static final short bUC = 4;
    private final transient List<MutableInt> XI = new ArrayList<MutableInt>();
    private transient C02437_Va bUD;
    private transient N05743_a bUE;
    private transient int bUF = 1;
    private final transient int bUG = 10;
    private transient int bUH = 0;
    private transient int bUI = 0;
    private transient List<String> bUJ;
    private final transient List<String> bUK = new C04532_arR(this);
    private transient int[] bUL;
    private transient int bUM = 0;
    private transient boolean bUN = false;
    private transient C02444_Vh bUO;
    private transient int bUP = -1;
    private transient C02444_Vh[] bUQ;
    private transient boolean bUR = false;
    private transient boolean bUS = false;
    private transient boolean bUT = false;
    private transient List<Integer> bUU = new ArrayList<Integer>();

    public C04531_arQ() {
        super("Experimentation Solver", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.5f, 0.5f, 170.0f, 405.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.ITEM_TOOLTIP_RENDER);
        this.registerEvent(C06391_a.GUI_OPEN_CONTAINER);
        this.registerEvent(C06391_a.GUI_CLOSE_CONTAINER);
        this.registerEvent(C06391_a.GUI_CONTAINER_POST_RENDER);
        this.bUS = C05125_db.getInstance().fr().is1_15AndUp();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableExperimentationSolver.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableExperimentationSolver.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Experimentation Table Solver", new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled() || !C04617_asx.isOnSkyblock()) {
            return;
        }
        if (event instanceof C05231_fb) {
            this.aUN();
        }
        if (event instanceof C05233_fd) {
            this.aUM();
        }
        if (event instanceof C05243_fn) {
            this.gJ(((C05243_fn)event).kX());
        }
        if (event instanceof C05223_fT) {
            this.KO();
        }
        if (event instanceof C05206_fC || event instanceof C05234_fe) {
            boolean bl;
            if (event instanceof C05234_fe) {
                this.aZK();
            }
            if ((bl = C05125_db.getInstance().fD().isOpen()) && (this.bUJ == null || this.bUJ.isEmpty())) {
                this.XI.clear();
                this.bUE = N05743_a.CHRONOMATRON;
                this.bUJ = new ArrayList<String>();
                this.bUJ.addAll(this.bUK);
                this.bUF = 3;
            } else if (this.bUE != null && !bl && this.bUD == null) {
                this.bUE = null;
                this.bUJ.clear();
                return;
            }
            if (this.bUE == null) {
                return;
            }
            switch (this.bUE) {
                case CHRONOMATRON: {
                    boolean bl2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
                    float f2 = !bl2 ? (float)C05125_db.minecraft.UP().abV() : 11.0f;
                    this.aDZ();
                    C07004_bk.N08588_b n08588_b = bl ? C07004_bk.N08588_b.GUI_INGAME : C07004_bk.N08588_b.CONTAINER;
                    C06920_aF.glScaled(2.0, 2.0, 0.0);
                    C06920_aF.glTranslatef(0.0f, 0.0f, -1000.0f);
                    if (this.XI.isEmpty()) {
                        this.XI.add(new MutableInt(-1));
                    }
                    this.a(n08588_b, this.XI.get(0), 0.0f, 0.0f, "Pattern: ", bl2, baU);
                    int n = Math.min(this.bUJ.size(), (this.bUH + 1) * this.bUG);
                    for (int i = this.bUH * this.bUG; i < n; ++i) {
                        String string = this.bUJ.get(i);
                        if (this.bUF == i) {
                            string = "> " + string;
                        }
                        if (i % this.bUG == this.bUG - 1) {
                            string = string + " \u00bb";
                        }
                        if (this.XI.size() < this.bUJ.size() + 1) {
                            this.XI.add(new MutableInt(-1));
                        }
                        this.a(n08588_b, this.XI.get(i + 1), 0.0f, (float)(i - this.bUH * this.bUG + 1) * f2, string, bl2, true, baU);
                    }
                    this.aEa();
                    break;
                }
                case SUPER_PAIRS: {
                    this.bUT = true;
                    break;
                }
                case ULTRA_SEQUENCER: {
                    this.aZH();
                }
            }
        }
    }

    public void aUN() {
        this.bUJ = null;
        this.bUE = null;
        this.bUD = null;
        this.bUQ = null;
        this.bUT = false;
        this.bUR = false;
        this.bUU.clear();
    }

    public void KO() {
        if (this.bUD != null && this.bUE != null) {
            String string = C02489_WZ.getTextWithoutFormattingCodes(this.bUD.ZR());
            if (string != null && (string.equals("Experiment Over") || string.contains("Rewards"))) {
                this.aUN();
                return;
            }
            block0 : switch (this.bUE) {
                case CHRONOMATRON: {
                    this.aZG();
                    break;
                }
                case ULTRA_SEQUENCER: {
                    C02444_Vh c02444_Vh = this.bUD.cJ(49);
                    if (c02444_Vh.isEmpty() || !C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).equals("Remember the pattern!")) break;
                    for (int i = 9; i < 45; ++i) {
                        C02444_Vh c02444_Vh2 = this.bUD.cJ(i);
                        if (c02444_Vh2.isEmpty() || !C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh2.getDisplayName()).matches("\\d+")) continue;
                        this.bUL[c02444_Vh2.getStackSize()] = i;
                    }
                    break;
                }
                case SUPER_PAIRS: {
                    C02444_Vh c02444_Vh;
                    if (this.bUP != -1 && this.bUO != null && this.bUQ != null && !(c02444_Vh = this.bUD.cJ(this.bUP)).isEmpty() && !c02444_Vh.kC().a(this.bUO.kC())) {
                        this.bUQ[this.bUP] = c02444_Vh;
                        if (c02444_Vh.aaH() && "Instant Find".equals(C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()))) {
                            this.bUR = true;
                        } else {
                            this.bUP = -1;
                        }
                    }
                    if (!this.bUR || this.bUQ == null) break;
                    for (int i = 9; i < this.bUQ.length; ++i) {
                        C02444_Vh c02444_Vh3 = this.bUD.cJ(i);
                        if (!this.bUQ[i].isEmpty() || c02444_Vh3.isEmpty() || c02444_Vh3.aaZ() || bUz.a(c02444_Vh3.kC())) continue;
                        this.bUQ[i] = c02444_Vh3;
                        this.bUR = false;
                        break block0;
                    }
                    break;
                }
            }
        }
    }

    public void aUM() {
        if (this.aZJ() && this.bUD != null) {
            switch (this.bUE) {
                case CHRONOMATRON: {
                    this.bUF = 0;
                    this.aZG();
                    break;
                }
                case ULTRA_SEQUENCER: {
                    this.aZH();
                    break;
                }
                case SUPER_PAIRS: {
                    this.aZI();
                }
            }
        }
    }

    private void aZG() {
        C02444_Vh c02444_Vh = this.bUD.cJ(49);
        if (c02444_Vh.isEmpty()) {
            return;
        }
        C02444_Vh c02444_Vh2 = this.bUD.cJ(4);
        if (c02444_Vh2.isEmpty()) {
            return;
        }
        int n = c02444_Vh2.getStackSize();
        int n2 = c02444_Vh.getStackSize();
        if (this.bUI != n && n2 == n + 2) {
            this.bUI = n;
            for (int i = 9; i <= 45; ++i) {
                C02444_Vh c02444_Vh3 = this.bUD.cJ(i);
                if (c02444_Vh3.isEmpty() || !c02444_Vh3.aaS()) continue;
                this.bUJ.add(c02444_Vh3.getDisplayName());
                break;
            }
        }
    }

    private void aZH() {
        C02444_Vh c02444_Vh = this.bUD.cJ(49);
        if (c02444_Vh.isEmpty()) {
            return;
        }
        if (!C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).startsWith("Timer")) {
            this.bUN = false;
            this.bUM = 1;
        } else {
            this.bUN = true;
        }
    }

    private void aZI() {
        if (this.bUQ != null && this.bUQ.length > 0) {
            for (C02444_Vh c02444_Vh : this.bUQ) {
                if (c02444_Vh.isEmpty()) continue;
                this.aDZ();
                C06920_aF.glScaled(2.0, 2.0, 1.0);
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05125_db.iW.adZ();
                this.a(c02444_Vh, 0, 0);
                C05125_db.iW.adZ();
                this.aEa();
            }
        }
    }

    public void gJ(int n) {
        String string;
        if (this.bUE != N05743_a.SUPER_PAIRS || this.bUD == null || this.bUP != -1) {
            return;
        }
        C02444_Vh c02444_Vh = this.bUD.cJ(n);
        if (!c02444_Vh.isEmpty() && c02444_Vh.aaH() && ((string = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName())).contains("Click any button") || string.contains("Click a second button") || string.contains("Next button is instantly rewarded") || string.contains("Stained Glass"))) {
            this.bUO = c02444_Vh;
        }
    }

    public C02444_Vh b(boolean bl, C02444_Vh c02444_Vh, List<String> list) {
        if (this.bUE != N05743_a.SUPER_PAIRS || this.bUD == null || this.bUP != -1) {
            return c02444_Vh;
        }
        if (bl || list.isEmpty() || c02444_Vh.isEmpty()) {
            return c02444_Vh;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName());
        if (!(string.contains("Click any button") || string.contains("Click a second button") || string.contains("Next button is instantly rewarded") || string.contains("Stained Glass"))) {
            return c02444_Vh;
        }
        int n = -1;
        for (int i = 0; i < this.bUD.ZS(); ++i) {
            if (this.bUD.cJ(i).aaW() != c02444_Vh.aaW()) continue;
            n = i;
            break;
        }
        if (n == -1) {
            return c02444_Vh;
        }
        if (n >= this.bUQ.length) {
            return c02444_Vh;
        }
        C02444_Vh c02444_Vh2 = this.bUQ[n];
        if (c02444_Vh2.isEmpty()) {
            return c02444_Vh;
        }
        list.clear();
        list.addAll(c02444_Vh2.dB(false));
        return c02444_Vh2;
    }

    public void gK(int n) {
        if (n == -999 || this.bUE == null || this.bUD == null) {
            return;
        }
        switch (this.bUE) {
            case CHRONOMATRON: {
                boolean bl;
                C02444_Vh c02444_Vh = this.bUD.cJ(49);
                C02444_Vh c02444_Vh2 = this.bUD.cJ(n);
                if (c02444_Vh.isEmpty() || !c02444_Vh.aaH() || c02444_Vh2.isEmpty() || !c02444_Vh2.aaH() || this.bUJ == null || this.bUF >= this.bUJ.size()) break;
                boolean bl2 = bl = c02444_Vh.getDisplayName().contains("Timer: ") || c02444_Vh.getDisplayName().contains("Remember ");
                if (bl && this.bUJ.get(this.bUF).equals(c02444_Vh2.getDisplayName())) {
                    if (++this.bUF < this.bUG * (this.bUH + 1)) break;
                    ++this.bUH;
                    break;
                }
                C04179_akj.bqX = true;
                break;
            }
            case SUPER_PAIRS: {
                C02444_Vh c02444_Vh = this.bUD.cJ(n);
                if (this.bUO == null || c02444_Vh.isEmpty() || !c02444_Vh.kC().a(this.bUO.kC())) break;
                this.bUP = n;
                this.bUU.add(n);
                break;
            }
            case ULTRA_SEQUENCER: {
                if (n == this.bUL[this.bUM]) {
                    ++this.bUM;
                    break;
                }
                C04179_akj.bqX = true;
            }
        }
    }

    private boolean aZJ() {
        String string;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        C02438_Vb c02438_Vb = c02374_UQ.Zi();
        if (!(c02438_Vb instanceof C02437_Va)) {
            return false;
        }
        C02437_Va c02437_Va = (C02437_Va)c02438_Vb;
        if (this.bUD != null && this.bUD.equals(c02437_Va)) {
            return true;
        }
        if (c02437_Va.ZS() > 48 && !Strings.isNullOrEmpty((String)(string = c02437_Va.ZR()))) {
            if (string.contains("Chronomatron")) {
                this.XI.clear();
                this.bUF = 0;
                this.bUI = 0;
                this.bUJ = new ArrayList<String>();
                this.bUE = N05743_a.CHRONOMATRON;
                this.bUD = c02437_Va;
            } else if (string.contains("Ultrasequencer")) {
                this.bUM = 1;
                this.bUL = new int[44];
                this.bUE = N05743_a.ULTRA_SEQUENCER;
                this.bUD = c02437_Va;
            } else if (string.contains("Superpairs")) {
                this.bUO = null;
                this.bUP = -1;
                this.bUQ = C02450_Vn.cT(44);
                this.bUE = N05743_a.SUPER_PAIRS;
                this.bUD = c02437_Va;
            } else {
                this.bUE = null;
            }
        }
        return this.bUE != null;
    }

    public static boolean c(C02437_Va c02437_Va) {
        if (c02437_Va == null) {
            return false;
        }
        String string = c02437_Va.ZR();
        if (string == null) {
            return false;
        }
        for (String string2 : bUA) {
            if (!string.contains(string2)) continue;
            return true;
        }
        return false;
    }

    public void aZK() {
        Object object;
        C02448_Vl c02448_Vl;
        Object object2;
        int n;
        boolean bl = !C05125_db.getInstance().fr().is1_12AndUp() || C05125_db.getInstance().fr().is1_17AndUp();
        int n2 = bl ? C05125_db.minecraft.UT().getGuiLeft() : 0;
        int n3 = n = bl ? C05125_db.minecraft.UT().afU() : 0;
        if (this.bUE == N05743_a.SUPER_PAIRS) {
            object2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().experimentationSolverColor;
            C02797_aCO c02797_aCO = new C02797_aCO(0xFFFFFF ^ ((C02797_aCO)object2).brd());
            for (int i = 0; i < this.bUQ.length; ++i) {
                if (this.bUQ[i].isEmpty()) continue;
                c02448_Vl = this.bUD.cK(i);
                C05125_db.iW.aet();
                C05125_db.iW.adY();
                C05125_db.iW.aea();
                object = this.bUD.cJ(i);
                if (!object.isEmpty() && object.kC().a(this.bUQ[i].kC())) {
                    this.a(c02448_Vl.getX() + n2, c02448_Vl.getY() + n, "", false, c02797_aCO);
                } else {
                    this.a(c02448_Vl.getX() + n2, c02448_Vl.getY() + n, "", false, (C02797_aCO)object2);
                }
                int n4 = 140;
                C05125_db.iW.s(0.0f, 0.0f, n4);
                this.e(this.bUQ[i], c02448_Vl.getX() + n2, c02448_Vl.getY() + n);
                C05125_db.iW.s(0.0f, 0.0f, -n4);
                C05125_db.iW.adZ();
                C05125_db.iW.aeb();
                C05125_db.iW.aeu();
            }
        }
        if (this.bUE == N05743_a.CHRONOMATRON) {
            object2 = this.bUD.cJ(49);
            if (!object2.isEmpty() && C02489_WZ.getTextWithoutFormattingCodes(object2.getDisplayName()).equals("Remember the pattern!")) {
                this.bUF = 0;
                this.bUH = 0;
            } else if (this.bUF < this.bUJ.size()) {
                for (int i = 9; i <= 45; ++i) {
                    C02444_Vh c02444_Vh = this.bUD.cJ(i);
                    if (c02444_Vh.isEmpty()) continue;
                    c02448_Vl = this.bUD.cK(i);
                    object = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().experimentationSolverColor;
                    if (this.bUF + 1 < this.bUJ.size()) {
                        if (this.bUJ.get(this.bUF).equals(this.bUJ.get(this.bUF + 1))) {
                            if (!c02444_Vh.getDisplayName().equals(this.bUJ.get(this.bUF))) continue;
                            this.a(c02448_Vl.getX() + n2, c02448_Vl.getY() + n, "", false, (C02797_aCO)object);
                            continue;
                        }
                        if (!c02444_Vh.getDisplayName().equals(this.bUJ.get(this.bUF))) continue;
                        this.a(c02448_Vl.getX() + n2, c02448_Vl.getY() + n, "", false, (C02797_aCO)object);
                        continue;
                    }
                    if (!c02444_Vh.getDisplayName().equals(this.bUJ.get(this.bUF))) continue;
                    this.a(c02448_Vl.getX() + n2, c02448_Vl.getY() + n, "", false, (C02797_aCO)object);
                }
            }
        }
        if (this.bUE == N05743_a.ULTRA_SEQUENCER && this.bUN) {
            object2 = this.bUD.cJ(49);
            if (object2.isEmpty() || C02489_WZ.getTextWithoutFormattingCodes(object2.getDisplayName()).equals("Remember the pattern!")) {
                return;
            }
            for (int i = this.bUM; i < this.bUL.length; ++i) {
                if (this.bUL[i] == 0) continue;
                C02444_Vh c02444_Vh = this.bUD.getContents().get(this.bUL[i]);
                if (c02444_Vh.aaH() && !c02444_Vh.getDisplayName().replace("\u00a7r", "").equals(" ")) {
                    ++this.bUM;
                    continue;
                }
                c02448_Vl = this.bUD.cK(this.bUL[i]);
                object = String.valueOf(i);
                this.a(c02448_Vl.getX() + n2, c02448_Vl.getY() + n, (String)object, i == this.bUM && this.bUN, C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().experimentationSolverColor);
            }
        }
    }

    private void a(int n, int n2, String string, boolean bl, C02797_aCO c02797_aCO) {
        if (!C05125_db.minecraft.UT().afO()) {
            return;
        }
        int n3 = 0;
        for (int i = 0; i < string.length(); ++i) {
            n3 += C05125_db.minecraft.UP().h(string.charAt(i));
        }
        n3 = string.length() >= 2 ? n3 / string.length() / 2 : n3;
        C05125_db.iW.aet();
        C05125_db.iW.adY();
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        if (bl) {
            C05125_db.iW.adZ();
            C05125_db.iW.s(0.0f, 0.0f, 400.0f);
        } else {
            c02797_aCO = new C02797_aCO(c02797_aCO.brd());
            c02797_aCO.dL(c02797_aCO.getAlpha() * 0.5f);
        }
        C05125_db.iY.a(n, n2, n + 16, n2 + 16, c02797_aCO);
        C05125_db.minecraft.UP().c(string, n + n3, n2 + 4, C02489_WZ.BLACK.getColor(), false);
        if (bl) {
            C05125_db.iW.s(0.0f, 0.0f, -400.0f);
            C05125_db.iW.adY();
        }
        C05125_db.iW.adT();
        C05125_db.iW.aeb();
        C05125_db.iW.adZ();
        C05125_db.iW.aeu();
    }

    public C02444_Vh[] aZL() {
        return this.bUQ;
    }

    public boolean gL(int n) {
        return this.isEnabled() && this.bUT && this.bUU.contains(n);
    }

    public static enum N05743_a {
        CHRONOMATRON,
        ULTRA_SEQUENCER,
        SUPER_PAIRS;

    }
}

