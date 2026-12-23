/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Math
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C03073_aHZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04147_akD;
import net.badlion.a.C04150_akG;
import net.badlion.a.C04301_amz;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05174_eX;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Math;

public class C04473_aqL
extends C04084_aiu {
    public static final Map<C04146_akC, N05673_a> bPW = new HashMap<C04146_akC, N05673_a>();
    private final transient C04147_akD bPX;
    private final transient MutableInt[] bHM = new MutableInt[15];
    private transient C04083_ait skyblockAddons;
    private transient int bPY;
    private transient int bPZ;
    private transient int bQa;
    private transient int bQb;
    private transient int bQc;
    private transient int adj;
    private transient boolean bQd = false;
    private transient int bQe = 0;
    private transient boolean bQf = false;
    private transient boolean bQg = false;
    private transient boolean bQh = false;
    private transient boolean bQi = false;
    private transient long bQj = 0L;

    public C04473_aqL() {
        super("DungeonScoreCalculator", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.BOTTOM_RIGHT, 1.0f, 1.0f, 300.0f, 400.0f, 1920, 1080));
        this.bPX = C04083_ait.bhE;
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.ENTITY_DEATH);
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public boolean isEnabled() {
        if (this.skyblockAddons == null) {
            this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
        }
        return C04617_asx.getCurrentLocation() == C04617_asx.DUNGEON_HUB && C05125_db.getInstance().fD().isOpen() || C04617_asx.isInDungeon() && this.skyblockAddons.isEnabled();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableDungeonScoreCalculator.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Dungeon Score Calculator", new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        C04146_akC c04146_akC;
        C05174_eX c05174_eX;
        C02367_UJ c02367_UJ;
        if (!this.isEnabled()) {
            return;
        }
        boolean bl = this.skyblockAddons.enableDungeonScoreCalculator.isTrue();
        if (event instanceof C05206_fC && bl) {
            int n = C05125_db.getInstance().fD().isOpen() ? 999 : this.bPY;
            C04150_akG c04150_akG = this.gF(n);
            if (c04150_akG == null) {
                return;
            }
            this.aDZ();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.jl.c(c04150_akG.getTexture());
            C06920_aF.glScaled(0.5, 0.5, 0.0);
            if (this.skyblockAddons.scoreCalculatorRenderMode == N05674_b.FULL) {
                C05125_db.iY.b(45, -5, 0.0f, 0.0f, 200, 200, 200.0f, 200.0f);
            }
            C06920_aF.glPopMatrix();
            int n2 = 3;
            int n3 = 0;
            for (C02555_Xm c02555_Xm : this.aSz()) {
                this.a(0, n2, new C07042_cq(this.bHM[n3++], c02555_Xm, 1.5f, this.skyblockAddons.dungeonScoreCalculatorColor));
                n2 += 11;
            }
            this.aEa();
        } else if (event instanceof C05223_fT && C04617_asx.isInDungeon() && this.bPX.isStarted()) {
            if (this.bPX.aJu()) {
                if (this.adj > 0) {
                    this.adj = 0;
                }
                return;
            }
            if (this.adj % 5 == 0) {
                this.bPY = this.aXk();
            }
            this.aXj();
            if (this.adj == 20) {
                this.adj = 0;
            }
            ++this.adj;
        } else if (event instanceof C05174_eX && (c02367_UJ = (c05174_eX = (C05174_eX)event).kw()).Xj() && c02367_UJ.XH() && (c04146_akC = this.bPX.aJf()) != null && c04146_akC.ordinal() >= C04146_akC.FLOOR_IV.ordinal()) {
            this.bQd = true;
        }
    }

    private void aXj() {
        String[] stringArray;
        int n = 0;
        List<Object> list = new ArrayList();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && c02374_UQ.Zc() != null) {
            list = c02374_UQ.Zc().agk();
        }
        String string = "";
        for (int i = 0; i < list.size() && !(string = (String)list.get(i)).contains("Cleared:"); ++i) {
        }
        if (!string.isEmpty() && (stringArray = string.split(" ")).length > 1) {
            String string2 = stringArray[stringArray.length - 1];
            try {
                if (this.jx(string2)) {
                    n = Integer.parseInt(stringArray[stringArray.length - 1]);
                }
            }
            catch (NumberFormatException numberFormatException) {
                n = -1;
            }
        }
        if (n == this.bQe && System.currentTimeMillis() - this.bQj < 11000L) {
            return;
        }
        C04146_akC c04146_akC = this.bPX.aJf();
        if (c04146_akC == null) {
            return;
        }
        boolean bl = false;
        if (C04083_ait.bhM.a(C04301_amz.N05468_c.EZPZ)) {
            this.bQf = true;
        } else if ("jerry".equals(C04083_ait.bhM.aNh())) {
            bl = true;
        } else {
            this.bQf = false;
        }
        N05673_a n05673_a = bPW.get((Object)c04146_akC);
        this.bQj = System.currentTimeMillis() - this.bQj >= 11000L ? (this.bQj += 10000L) : System.currentTimeMillis();
        this.bQe = n;
        if (this.bPX.aJk() != -1L) {
            return;
        }
        int n2 = this.a(n05673_a, this.bPX.aJz());
        if ((n2 + 10 == n || n2 + 13 == n || n2 + 12 == n || n2 + 11 == n) && !this.bQf && bl) {
            n2 += 10;
            this.bQf = true;
        }
        if (!(n2 + 3 != n && n2 + 2 != n || this.bQd || this.bPX.aJf().ordinal() < C04146_akC.FLOOR_VI.ordinal())) {
            n2 += 2;
            this.bQd = true;
        }
        if (n2 + 1 == n && !this.bQg && this.bPX.aIK() > 0) {
            ++n2;
            this.bQg = true;
        }
        if ((n2 - 10 == n || n2 - 11 == n && this.bQg || n2 - 12 == n && this.bQd || n2 - 13 == n && this.bQd && this.bQg) && this.bQf && bl) {
            n2 -= 10;
            this.bQf = false;
        }
        if ((n2 - 2 == n || n2 - 1 == n && this.bQg) && this.bQd) {
            n2 -= 2;
            this.bQd = false;
        }
        if (n2 - 1 == n && this.bQg) {
            --n2;
            this.bQg = false;
        }
        this.bPY = this.aXk();
    }

    private List<C02555_Xm> aSz() {
        int n;
        boolean bl = C05125_db.getInstance().fD().isOpen();
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        if (this.skyblockAddons.scoreCalculatorRenderMode == N05674_b.FULL) {
            arrayList2.add((Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("Score: {0}", "\u00a7r" + (bl ? 999 : this.bPY)));
            arrayList2.add((Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("SK: {0} E: {1}", "\u00a7r" + (bl ? 99 : this.bPZ) + "\u00a77", "\u00a7r" + (bl ? 99 : this.bQa) + "\u00a7r"));
            arrayList2.add((Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("Speed: {0}", "\u00a7r" + (bl ? 99 : this.bQb)));
            arrayList2.add((Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("Crypts: {0}/{1}", "\u00a7r" + (bl ? 5 : this.bPX.aJw()) + "\u00a77", "\u00a7r5"));
            arrayList2.add((Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("Bonus: {0}", "\u00a7r" + (bl ? 15 : this.bQc) + "\u00a77"));
        } else {
            arrayList2.add(C02489_WZ.RESET.toString() + (bl ? 999 : this.bPY));
            if (this.skyblockAddons.scoreCalculatorRenderMode == N05674_b.REDUCED) {
                arrayList2.add((Object)((Object)C02489_WZ.GRAY) + "(" + (bl ? 99 : this.bPZ) + " " + (bl ? 99 : this.bQa) + " " + (bl ? 99 : this.bQb) + " " + (bl ? 99 : this.bQc) + ")");
            } else {
                arrayList.addAll(C06942_ab.aP(arrayList2));
                return arrayList;
            }
        }
        C04146_akC c04146_akC = this.bPX.aJf();
        if (c04146_akC == null) {
            return arrayList;
        }
        N05673_a n05673_a = bPW.get((Object)c04146_akC);
        int n2 = n = this.bPX.aJz() ? n05673_a.aXy() : n05673_a.getSeconds();
        if (bl || this.bPX.aJn() >= (long)n * 1000L) {
            arrayList2.add("\u00a7c\u26a0 " + C01883_LC.b("Time Penalty", new Object[0]) + " \u26a0");
        }
        arrayList.addAll(C06942_ab.aP(arrayList2));
        return arrayList;
    }

    private int aXk() {
        String string;
        if (System.currentTimeMillis() - this.bPX.aJh() < 5000L) {
            return this.bPY;
        }
        if (System.currentTimeMillis() - this.bPX.aJi() < 5000L) {
            return this.bPY;
        }
        C04146_akC c04146_akC = this.bPX.aJf();
        if (c04146_akC == null) {
            return -1;
        }
        N05673_a n05673_a = bPW.get((Object)c04146_akC);
        this.c(n05673_a, this.bPX.aJz());
        this.aXl();
        this.aXm();
        this.b(n05673_a, this.bPX.aJz());
        int n = this.bPZ + this.bQa + this.bQb + this.bQc;
        if (!this.bQh && n >= 270) {
            this.bQh = true;
            if (this.skyblockAddons.send270ScoreAlert.isTrue()) {
                C04083_ait.bhb.a(C06479_u.N07948_a.DUNGEON_270_REACHED, System.currentTimeMillis());
            }
            if (this.skyblockAddons.send270ScoreChat.isTrue()) {
                string = this.skyblockAddons.send270ScoreChatMessage;
                C05125_db.minecraft.UQ().dP("/pc " + string);
            }
        }
        if (!this.bQi && n >= 300 && this.skyblockAddons.send300ScoreAlert.isTrue()) {
            this.bQi = true;
            if (this.skyblockAddons.send270ScoreAlert.isTrue()) {
                C04083_ait.bhb.a(C06479_u.N07948_a.DUNGEON_300_REACHED, System.currentTimeMillis());
            }
            if (this.skyblockAddons.send300ScoreChat.isTrue()) {
                string = this.skyblockAddons.send300ScoreChatMessage;
                C05125_db.minecraft.UQ().dP("/pc " + string);
            }
        }
        return n;
    }

    private int a(N05673_a n05673_a, boolean bl) {
        double d2 = bl ? 1.0 : n05673_a.aXx();
        int n = (int)(this.bPX.aIX() * 100.0);
        n += this.bQb - 100;
        int n2 = this.aXw();
        int n3 = this.bPX.aJp();
        int n4 = this.bPX.fm(false);
        int n5 = 10 * (n3 + n4);
        int n6 = (int)Math.max((double)0.0, (double)(this.bPX.aIX() * 80.0 - (double)n2 - (double)n5));
        if (this.bPX.aJi() != -1L) {
            n6 += 20;
        }
        int n7 = (int)((double)this.bPX.fo(false) / (this.bPX.aIX() * 100.0) * 100.0);
        int n8 = 0;
        if (n7 >= 1) {
            n8 = 60 * this.bPX.fo(false) / n7;
        }
        int n9 = (int)(40.0 * this.bPX.aIW() / d2 / 100.0);
        int n10 = n8 + C02524_XH.O(n9, 0, 40);
        int n11 = 0;
        n11 += C02524_XH.O(this.bPX.aJw(), 0, 5);
        if (this.bQd) {
            n11 += 2;
        }
        if (this.bQf) {
            n11 += 10;
        }
        int n12 = n + n6 + n10 + n11;
        return n12;
    }

    private boolean jx(String string) {
        return string.matches("-?\\d+(\\.\\d+)?");
    }

    private void aXl() {
        int n = this.aXw();
        int n2 = this.bPX.aJp();
        int n3 = this.bPX.fm(true);
        int n4 = 10 * (n2 + n3);
        double d2 = 0.0;
        if (this.bPX.aJy() != 0) {
            d2 = (double)this.bPX.fo(true) / (double)this.bPX.aJy();
        }
        this.bPZ = C02524_XH.O(20 + (int)(d2 * 80.0) - n - n4, 20, 100);
    }

    private void b(N05673_a n05673_a, boolean bl) {
        double d2 = bl ? 1.0 : n05673_a.aXx();
        int n = 0;
        if (this.bPX.fo(true) > 0 && this.bPX.aJy() > 0) {
            n = 60 * this.bPX.fo(true) / this.bPX.aJy();
        }
        int n2 = (int)(40.0 * this.bPX.aIW() / d2 / 100.0);
        this.bQa = n + C02524_XH.O(n2, 0, 40);
    }

    private void c(N05673_a n05673_a, boolean bl) {
        int n = bl ? n05673_a.aXy() : n05673_a.getSeconds();
        int n2 = (int)this.bPX.aJn() / 1000;
        int n3 = (n2 - n) * 600 / n;
        if (n3 < 0) {
            this.bQb = 100;
            return;
        }
        if (n3 < 120) {
            this.bQb = (int)Math.ceil((float)(100 - n3 / 12));
            return;
        }
        if (n3 < 432) {
            this.bQb = (int)Math.ceil((float)(95 - n3 / 24));
            return;
        }
        if (n3 < 1008) {
            this.bQb = (int)Math.ceil((float)(89 - n3 / 36));
            return;
        }
        if (n3 < 3570) {
            this.bQb = (int)Math.ceil((float)(85 - n3 / 42));
            return;
        }
        this.bQb = 0;
    }

    private void aXm() {
        int n = 0;
        if (this.bQf) {
            n += 10;
        }
        n += C02524_XH.O(this.bPX.aJw(), 0, 5);
        if (this.bQd) {
            n += 2;
        }
        this.bQc = n;
    }

    public void aXn() {
        this.bPY = 0;
        this.bQb = 0;
        this.bPZ = 0;
        this.bQa = 0;
        this.bQc = 0;
        this.adj = 0;
        this.bQe = 0;
        this.bQf = false;
        this.bQg = false;
        this.bQd = false;
        this.bQh = false;
        this.bQi = false;
    }

    private C04150_akG gF(int n) {
        if (n <= 99) {
            return C04150_akG.D;
        }
        if (n <= 159) {
            return C04150_akG.C;
        }
        if (n <= 229) {
            return C04150_akG.B;
        }
        if (n <= 269) {
            return C04150_akG.A;
        }
        if (n <= 299) {
            return C04150_akG.S;
        }
        return C04150_akG.S_PLUS;
    }

    public int aXo() {
        return this.bQb;
    }

    public int aXp() {
        return this.bPY;
    }

    public void h(UUID uUID, String string) {
        switch (string) {
            case "BLAZE_PUZZLE_FINISHED": {
                if (this.bPX == null) break;
                this.bPX.aJC();
            }
        }
    }

    public void aXq() {
        C02046_OG c02046_OG;
        boolean bl;
        if (this.bPX != null) {
            this.bPX.aJC();
        }
        boolean bl2 = bl = (c02046_OG = C05125_db.getInstance().fl()).Rv() != null && c02046_OG.Rw() != null;
        if (bl) {
            c02046_OG.Ry().a(c02046_OG.Rw(), new C03073_aHZ("dungeon-score-calculator", "BLAZE_PUZZLE_FINISHED"));
        }
    }

    public boolean aXr() {
        return this.bQd;
    }

    public int aXs() {
        return this.bPZ;
    }

    public int aXt() {
        return this.bQa;
    }

    public int aXu() {
        return this.bQc;
    }

    public int aXv() {
        C04146_akC c04146_akC = this.bPX.aJf();
        if (c04146_akC == null) {
            return -1;
        }
        N05673_a n05673_a = bPW.get((Object)c04146_akC);
        return (int)Math.ceil((double)((double)this.bPX.aIV() * n05673_a.aXx() * ((40.0 - (double)this.aXu() + (double)this.aXw()) / 40.0)));
    }

    public int aXw() {
        int n = 2 * this.bPX.aIK();
        if (this.bQg) {
            --n;
        }
        return n;
    }

    static {
        bPW.put(C04146_akC.FLOOR_0, new N05673_a(600, 480, 0.3));
        bPW.put(C04146_akC.FLOOR_I, new N05673_a(600, 480, 0.3));
        bPW.put(C04146_akC.FLOOR_II, new N05673_a(600, 480, 0.4));
        bPW.put(C04146_akC.FLOOR_III, new N05673_a(600, 480, 0.5));
        bPW.put(C04146_akC.FLOOR_IV, new N05673_a(720, 480, 0.6));
        bPW.put(C04146_akC.FLOOR_V, new N05673_a(600, 480, 0.7));
        bPW.put(C04146_akC.FLOOR_VI, new N05673_a(720, 600, 0.85));
        bPW.put(C04146_akC.FLOOR_VII, new N05673_a(840, 840, 1.0));
    }

    private static class N05673_a {
        private final int bCC;
        private final int bQk;
        private final double bQl;

        public N05673_a(int n, int n2, double d2) {
            this.bCC = n;
            this.bQl = d2;
            this.bQk = n2;
        }

        public double aXx() {
            return this.bQl;
        }

        public int getSeconds() {
            return this.bCC;
        }

        public int aXy() {
            return this.bQk;
        }
    }

    public static enum N05674_b {
        FULL,
        REDUCED,
        SIMPLE;

    }
}

