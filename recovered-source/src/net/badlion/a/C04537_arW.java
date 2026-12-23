/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04163_akT;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04207_alK;
import net.badlion.a.C04538_arX;
import net.badlion.a.C04539_arY;
import net.badlion.a.C04540_arZ;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.C07068_t;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04537_arW
extends C04084_aiu {
    private static final C02797_aCO baU = new C02797_aCO();
    private static final Logger LOGGER = LogManager.getLogger(C04537_arW.class);
    private static final String bVn = "https://assets.badlion.net/mods/waterRoomLayouts.json";
    private static final String bVo = "https://assets.badlion.net/mods/waterRoomLayoutsFast.json";
    private static final C02382_UY[] bVp = new C02382_UY[]{C02382_UY.PURPLE_WOOL, C02382_UY.ORANGE_WOOL, C02382_UY.BLUE_WOOL, C02382_UY.LIME_WOOL, C02382_UY.RED_WOOL};
    private static final C02489_WZ[] bVq = new C02489_WZ[]{C02489_WZ.WHITE, C02489_WZ.AQUA, C02489_WZ.GOLD, C02489_WZ.GREEN, C02489_WZ.DARK_GRAY, C02489_WZ.RED};
    private static final C02489_WZ[] bVr = new C02489_WZ[]{C02489_WZ.DARK_PURPLE, C02489_WZ.GOLD, C02489_WZ.BLUE, C02489_WZ.GREEN, C02489_WZ.RED};
    private final transient List<MutableInt> XI = new ArrayList<MutableInt>();
    private transient int bVs;
    private final transient C02797_aCO bVt = new C02797_aCO(65280).dL(0.3f);
    private final transient C02797_aCO bVu = new C02797_aCO(0xFF0000).dL(0.3f);
    private transient Map<Integer, Map<C02382_UY, List<Pair<C02382_UY, N05752_c>>>> bVv = new HashMap<Integer, Map<C02382_UY, List<Pair<C02382_UY, N05752_c>>>>();
    private transient Map<String, List<Pair<C02382_UY, Long>>> bVw = new HashMap<String, List<Pair<C02382_UY, Long>>>();
    private final transient List<N05751_b> bVx = new ArrayList<N05751_b>();
    private transient int bVy = -1;
    private transient List<Pair<C02382_UY, Long>> bVz = null;
    private transient long bVA = -1L;
    private final transient Map<C02382_UY, C02525_XI> bVB = new HashMap<C02382_UY, C02525_XI>();
    private final transient Map<C02382_UY, N05750_a> bVC = new HashMap<C02382_UY, N05750_a>();
    private final transient Map<C02554_Xl, Boolean> bVD = new HashMap<C02554_Xl, Boolean>();
    private final transient Map<C02382_UY, Boolean> bVE = new HashMap<C02382_UY, Boolean>();
    private transient C02554_Xl bKf;
    private transient boolean bVF = false;
    private transient boolean bVG;
    private transient boolean bVH;
    private transient C02382_UY bVI;

    public C04537_arW() {
        super("Water Board Solver", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.5f, 0.5f, 370.0f, 185.0f, 1920, 1080));
        for (int i = 0; i < 10; ++i) {
            this.XI.add(new MutableInt(-1));
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.aZX();
        this.aZY();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = this.getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableWaterRoomSolver.isTrue() && C04617_asx.isInDungeon();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableWaterRoomSolver.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Water Board Solver", new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            this.aZW();
        }
    }

    public void aZQ() {
        this.bVI = null;
        this.bVB.clear();
        this.bVC.clear();
        this.bVF = false;
        this.bKf = null;
        this.bVy = -1;
        this.bVz = null;
        this.bVA = -1L;
    }

    public void aZR() {
        this.bVD.clear();
    }

    public void cM(float f2) {
        if (!this.bVF || this.bVI == null || this.bVy == -1) {
            return;
        }
        if (this.getActiveModProfile().getSkyblockAddons().waterPuzzleRenderLever.isFalse() || C05125_db.minecraft.UQ().b(this.bKf) > 720.0) {
            return;
        }
        if (!this.bVv.containsKey(this.bVy)) {
            return;
        }
        if (this.getActiveModProfile().getSkyblockAddons().enableWaterRoomAdvancedSolver.isTrue() && this.bVz != null && !this.bVz.isEmpty()) {
            Pair<C02382_UY, Long> pair = this.bVz.get(0);
            Object object = this.g(pair.getA());
            if (object == null) {
                return;
            }
            Object object2 = this.bVA > 0L ? (pair.getB() - (System.currentTimeMillis() - this.bVA) < 0L ? (Object)((Object)C02489_WZ.GREEN) + "CLICK" : (Object)((Object)C02489_WZ.YELLOW) + String.format("%.1f", Float.valueOf((float)(pair.getB() - (System.currentTimeMillis() - this.bVA)) / 1000.0f)) + "s") : (Object)((Object)C02489_WZ.GREEN) + "CLICK";
            C07034_ci.a((double)object.getX() + 0.5, (double)(object.getY() + 1), (double)object.getZ() + 0.5, (String)object2, false, true, false, f2);
            if (this.bVz.size() >= 2) {
                pair = this.bVz.get(0);
                object = this.bVz.get(1);
                object2 = this.g(pair.getA());
                C02554_Xl c02554_Xl = this.g((C02382_UY)((Object)((Pair)object).getA()));
                if (object2 == null || c02554_Xl == null) {
                    return;
                }
                C07034_ci.a((double)object2.getX() + 0.5, (double)(object2.getY() - 1), (double)object2.getZ() + 0.5, (double)c02554_Xl.getX() + 0.5, (double)(c02554_Xl.getY() - 1), (double)c02554_Xl.getZ() + 0.5, new C02797_aCO(-65536), 2.0f, true, f2);
                long l = this.bVA > 0L ? this.bVA : System.currentTimeMillis();
                String string = (Long)((Pair)object).getB() - (System.currentTimeMillis() - l) <= 0L ? (Object)((Object)C02489_WZ.YELLOW) + "NEXT" : (Object)((Object)C02489_WZ.RED) + String.format("%.1f", Float.valueOf((float)((Long)((Pair)object).getB() - (System.currentTimeMillis() - l)) / 1000.0f)) + "s";
                C07034_ci.a((double)c02554_Xl.getX() + 0.5, (double)c02554_Xl.getY() + 1.3, (double)c02554_Xl.getZ() + 0.5, string, false, true, false, f2);
            }
            return;
        }
        C05125_db.iW.aet();
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        List<Pair<C02382_UY, N05752_c>> list = this.bVv.get(this.bVy).get((Object)this.bVI);
        for (Pair<C02382_UY, N05752_c> pair : list) {
            boolean bl;
            N05750_a n05750_a;
            if (pair == null || (n05750_a = this.bVC.get((Object)pair.getA())) == null || !this.a(C02382_UY.LEVER, n05750_a)) continue;
            boolean bl2 = this.H(n05750_a.ZC());
            boolean bl3 = pair.getB() == N05752_c.DOWN;
            boolean bl4 = !bl2;
            boolean bl5 = pair.getB() == N05752_c.UP;
            boolean bl6 = bl = bl2 && bl3 || bl4 && bl5;
            if (bl) {
                this.a(n05750_a.ZC(), this.bVt, f2);
                continue;
            }
            this.a(n05750_a.ZC(), this.bVu, f2);
        }
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.aeu();
    }

    private C02554_Xl g(C02382_UY c02382_UY) {
        N05750_a n05750_a = this.bVC.get((Object)c02382_UY);
        if (n05750_a == null) {
            if (this.bKf == null) {
                return null;
            }
            return this.b(false, 17, this.bKf.getX(), this.bKf.getY() + 5, this.bKf.getZ());
        }
        return n05750_a.ZC();
    }

    public void G(C02554_Xl c02554_Xl) {
        if (c02554_Xl == null) {
            return;
        }
        C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
        if (c02541_XY.alX().all()) {
            Boolean bl = this.bVD.get(c02554_Xl);
            if (bl == null) {
                bl = false;
            }
            bl = bl == false;
            this.bVD.put(c02554_Xl, bl);
        }
    }

    public boolean H(C02554_Xl c02554_Xl) {
        Boolean bl = this.bVD.get(c02554_Xl);
        if (bl == null) {
            return false;
        }
        return bl;
    }

    public void run() {
        if (this.bVF && this.bVI != null && this.bVs % 5 == 0) {
            this.aZV();
            this.aZT();
            this.bVs = 0;
        }
        ++this.bVs;
    }

    private void aZS() {
        int n;
        if (this.bKf == null) {
            return;
        }
        int n2 = this.bVG ? this.bKf.getX() : this.bKf.getZ();
        ArrayList<C02382_UY> arrayList = new ArrayList<C02382_UY>();
        if (this.bVH) {
            for (n = n2; n < n2 + 8; ++n) {
                this.c(arrayList, n);
            }
        } else {
            for (n = n2; n > n2 - 8; --n) {
                this.c(arrayList, n);
            }
        }
        n = 0;
        int n3 = 1;
        for (C02382_UY c02382_UY : bVp) {
            if (arrayList.contains((Object)c02382_UY)) {
                n += n3;
            }
            n3 *= 2;
        }
        List<Pair<C02382_UY, Long>> list = this.bVw.get(this.bVy + "-" + n);
        if (list == null) {
            this.bVz = null;
            return;
        }
        this.bVz = new ArrayList<Pair<C02382_UY, Long>>();
        this.bVz.addAll(list);
    }

    private void aZT() {
        boolean bl = this.aZU();
        if (!this.bVE.containsKey((Object)C02382_UY.WATER)) {
            this.bVE.put(C02382_UY.WATER, bl);
        } else if (this.bVE.get((Object)C02382_UY.WATER) != bl) {
            this.bVE.put(C02382_UY.WATER, bl);
            if (this.bVz != null && !this.bVz.isEmpty() && this.bVz.get(0).getA() == C02382_UY.WATER) {
                this.bVz.remove(0);
                if (this.bVA == -1L) {
                    this.bVA = System.currentTimeMillis();
                }
            }
        }
        for (C02382_UY c02382_UY : this.bVC.keySet()) {
            boolean bl2 = this.h(c02382_UY);
            if (this.bVE.containsKey((Object)c02382_UY)) {
                if (this.bVE.get((Object)c02382_UY) == bl2) continue;
                this.bVE.put(c02382_UY, bl2);
                if (this.bVz == null || this.bVz.isEmpty() || this.bVz.get(0).getA() != c02382_UY) continue;
                this.bVz.remove(0);
                continue;
            }
            this.bVE.put(c02382_UY, bl2);
        }
    }

    private boolean aZU() {
        if (this.bKf == null) {
            return false;
        }
        C02554_Xl c02554_Xl = this.b(false, 17, this.bKf.getX(), this.bKf.getY() + 4, this.bKf.getZ());
        return this.H(c02554_Xl);
    }

    private boolean h(C02382_UY c02382_UY) {
        N05750_a n05750_a = this.bVC.get((Object)c02382_UY);
        if (n05750_a == null) {
            return false;
        }
        if (!this.a(C02382_UY.LEVER, n05750_a)) {
            return false;
        }
        return this.H(n05750_a.ZC());
    }

    public void j(C04205_alI c04205_alI) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(22, 56, 15);
        c02554_Xl = C04163_akT.a(c02554_Xl, c04205_alI.aLQ(), C04163_akT.a(c04205_alI.aLQ(), c04205_alI.getComponents()));
        this.bVF = true;
        this.bKf = c02554_Xl;
        C05125_db.jp.b(() -> this.b(c04205_alI.aLQ()), 500L);
    }

    public C02554_Xl b(boolean bl, int n, int n2, int n3, int n4) {
        boolean bl2 = this.bVH;
        if (bl) {
            bl2 = !bl2;
        }
        n = bl2 ? Math.abs(n) : -n;
        C02554_Xl c02554_Xl = this.bVG ? C05125_db.minecraft.Vs().T(n2 + n, n3, n4) : C05125_db.minecraft.Vs().T(n2, n3, n4 + n);
        return c02554_Xl;
    }

    public void b(C04207_alK c04207_alK) {
        if (this.bKf == null) {
            return;
        }
        C02541_XY c02541_XY = C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(this.bKf.getX(), this.bKf.getY(), this.bKf.getZ()));
        switch (c04207_alK) {
            case NORTH_WEST: {
                this.bVG = true;
                this.bVH = false;
                break;
            }
            case NORTH_EAST: {
                this.bVG = false;
                this.bVH = false;
                break;
            }
            case SOUTH_WEST: {
                this.bVG = false;
                this.bVH = true;
                break;
            }
            case SOUTH_EAST: {
                this.bVG = true;
                this.bVH = true;
            }
        }
        C02554_Xl c02554_Xl = this.b(true, 4, this.bKf.getX(), this.bKf.getY() + 2, this.bKf.getZ());
        C02525_XI c02525_XI = this.a(c02554_Xl, c02541_XY.kD().getClockWise().getOpposite(), 8);
        c02525_XI.P(0, 2, 0);
        boolean bl = false;
        for (N05751_b n05751_b : this.bVx) {
            boolean bl2 = n05751_b.b(c02525_XI);
            if (!bl2) continue;
            this.bVy = n05751_b.baa();
            bl = true;
            break;
        }
        if (!bl) {
            this.bVy = -1;
            LOGGER.debug("Unable to find a layout for water puzzle solver.");
        }
        this.bVC.put(C02382_UY.QUARTZ_BLOCK, this.b(this.j(C02382_UY.LIME_WOOL), 6));
        this.bVC.put(C02382_UY.GOLD_BLOCK, this.b(this.j(C02382_UY.LIME_WOOL), 11));
        this.bVC.put(C02382_UY.COAL_BLOCK, this.b(this.j(C02382_UY.LIME_WOOL), 16));
        this.bVC.put(C02382_UY.DIAMOND_BLOCK, this.b(this.j(C02382_UY.ORANGE_WOOL), 6));
        this.bVC.put(C02382_UY.EMERALD_BLOCK, this.b(this.j(C02382_UY.ORANGE_WOOL), 11));
        this.bVC.put(C02382_UY.HARDENED_CLAY, this.b(this.j(C02382_UY.ORANGE_WOOL), 16));
        this.aZV();
        this.aZS();
    }

    public N05750_a b(C02554_Xl c02554_Xl, int n) {
        c02554_Xl = this.bVG ? new C02525_XI(c02554_Xl).P(this.bVH ? n : -n, 3, 0) : new C02525_XI(c02554_Xl).P(0, 3, this.bVH ? n : -n);
        c02554_Xl = C05125_db.minecraft.Vs().T(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
        C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
        N05750_a n05750_a = new N05750_a(c02541_XY, c02554_Xl);
        if (!this.a(C02382_UY.LEVER, n05750_a)) {
            return null;
        }
        return n05750_a;
    }

    public void aZV() {
        int n;
        if (!this.bVv.containsKey(this.bVy)) {
            return;
        }
        int n2 = this.bVG ? this.bKf.getX() : this.bKf.getZ();
        ArrayList<C02382_UY> arrayList = new ArrayList<C02382_UY>();
        if (this.bVH) {
            for (n = n2; n < n2 + 8; ++n) {
                this.c(arrayList, n);
            }
        } else {
            for (n = n2; n > n2 - 8; --n) {
                this.c(arrayList, n);
            }
        }
        if (!arrayList.isEmpty()) {
            n = 7;
            for (C02382_UY c02382_UY : arrayList) {
                int n3 = this.i(c02382_UY);
                if (n3 >= n) continue;
                n = n3;
                this.bVI = c02382_UY;
            }
        } else {
            this.aZQ();
        }
    }

    private int i(C02382_UY c02382_UY) {
        int n = 0;
        Map<C02382_UY, List<Pair<C02382_UY, N05752_c>>> map = this.bVv.get(this.bVy);
        if (map != null) {
            List<Pair<C02382_UY, N05752_c>> list = map.get((Object)c02382_UY);
            for (Pair<C02382_UY, N05752_c> pair : list) {
                N05750_a n05750_a;
                if (pair == null || (n05750_a = this.bVC.get((Object)pair.getA())) == null || !this.a(C02382_UY.LEVER, n05750_a)) continue;
                boolean bl = this.H(n05750_a.ZC());
                boolean bl2 = pair.getB() == N05752_c.DOWN;
                boolean bl3 = !bl;
                boolean bl4 = pair.getB() == N05752_c.UP;
                boolean bl5 = bl && bl2 || bl3 && bl4;
                if (bl5) continue;
                ++n;
            }
        }
        return n;
    }

    private void c(List<C02382_UY> list, int n) {
        C02541_XY c02541_XY;
        C02554_Xl c02554_Xl;
        if (this.bVG) {
            c02554_Xl = C05125_db.minecraft.Vs().T(n, this.bKf.getY(), this.bKf.getZ());
            c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
        } else {
            c02554_Xl = C05125_db.minecraft.Vs().T(this.bKf.getX(), this.bKf.getY(), n);
            c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
        }
        if (c02541_XY == null || c02541_XY.alX().akL()) {
            return;
        }
        for (C02382_UY c02382_UY : bVp) {
            if (!this.a(c02382_UY, new N05750_a(c02541_XY, c02554_Xl))) continue;
            list.add(c02382_UY);
        }
    }

    public C02525_XI j(C02382_UY c02382_UY) {
        C02525_XI c02525_XI = this.bVB.get((Object)c02382_UY);
        if (c02525_XI != null) {
            return c02525_XI;
        }
        if (this.bKf != null) {
            C02554_Xl c02554_Xl = this.b(true, 4, this.bKf.getX(), this.bKf.getY() + 2, this.bKf.getZ());
            C02541_XY c02541_XY = C05125_db.minecraft.kA().k(this.bKf);
            RenderDirection renderDirection = c02541_XY.kD().getClockWise();
            RenderDirection renderDirection2 = renderDirection.getOpposite();
            C02525_XI c02525_XI2 = null;
            switch (c02382_UY) {
                case PURPLE_WOOL: {
                    c02525_XI2 = this.a(c02554_Xl, renderDirection2, 9);
                    break;
                }
                case ORANGE_WOOL: {
                    c02525_XI2 = this.a(c02554_Xl, renderDirection2, 5);
                    break;
                }
                case BLUE_WOOL: {
                    c02525_XI2 = new C02525_XI(c02554_Xl);
                    break;
                }
                case LIME_WOOL: {
                    c02525_XI2 = this.a(c02554_Xl, renderDirection, 5);
                    break;
                }
                case RED_WOOL: {
                    c02525_XI2 = this.a(c02554_Xl, renderDirection, 9);
                }
            }
            if (c02525_XI2 != null) {
                this.bVB.put(c02382_UY, c02525_XI2);
                return c02525_XI2;
            }
        }
        return null;
    }

    public C02525_XI a(C02554_Xl c02554_Xl, RenderDirection renderDirection, int n) {
        boolean bl;
        boolean bl2 = renderDirection.getAxis().getName2().equals("x");
        boolean bl3 = bl = renderDirection.getAxisDirection().getOffset() == 1;
        C02525_XI c02525_XI = bl2 ? (bl ? new C02525_XI(c02554_Xl).P(n, 0, 0) : new C02525_XI(c02554_Xl).P(-n, 0, 0)) : (bl ? new C02525_XI(c02554_Xl).P(0, 0, n) : new C02525_XI(c02554_Xl).P(0, 0, -n));
        return c02525_XI;
    }

    public Pair<String, C02489_WZ> k(C02382_UY c02382_UY) {
        switch (c02382_UY) {
            case QUARTZ_BLOCK: {
                return Pair.of(C01883_LC.b("Quartz Block Lever", new Object[0]), bVq[0]);
            }
            case DIAMOND_BLOCK: {
                return Pair.of(C01883_LC.b("Diamond Block Lever", new Object[0]), bVq[1]);
            }
            case GOLD_BLOCK: {
                return Pair.of(C01883_LC.b("Gold Block Lever", new Object[0]), bVq[2]);
            }
            case EMERALD_BLOCK: {
                return Pair.of(C01883_LC.b("Emerald Block Lever", new Object[0]), bVq[3]);
            }
            case COAL_BLOCK: {
                return Pair.of(C01883_LC.b("Coal Block Lever", new Object[0]), bVq[4]);
            }
            case HARDENED_CLAY: {
                return Pair.of(C01883_LC.b("Clay Block Lever", new Object[0]), bVq[5]);
            }
        }
        return null;
    }

    public Pair<String, C02489_WZ> l(C02382_UY c02382_UY) {
        switch (c02382_UY) {
            case PURPLE_WOOL: {
                return Pair.of(C01883_LC.b("Purple Door", new Object[0]), bVr[0]);
            }
            case ORANGE_WOOL: {
                return Pair.of(C01883_LC.b("Orange Door", new Object[0]), bVr[1]);
            }
            case BLUE_WOOL: {
                return Pair.of(C01883_LC.b("Blue Door", new Object[0]), bVr[2]);
            }
            case LIME_WOOL: {
                return Pair.of(C01883_LC.b("Green Door", new Object[0]), bVr[3]);
            }
            case RED_WOOL: {
                return Pair.of(C01883_LC.b("Red Door", new Object[0]), bVr[4]);
            }
        }
        return null;
    }

    private boolean a(C02382_UY c02382_UY, N05750_a n05750_a) {
        C02541_XY c02541_XY = n05750_a.aZZ().a(C05125_db.minecraft.kA(), n05750_a.ZC());
        String string = c02541_XY.alX().e(n05750_a.ZC());
        return c02382_UY.name().equals(string.toUpperCase(Locale.ROOT).replace(" ", "_"));
    }

    public void a(C02554_Xl c02554_Xl, C02797_aCO c02797_aCO, float f2) {
        C07034_ci.a((double)c02554_Xl.getX(), (double)c02554_Xl.getY(), (double)c02554_Xl.getZ(), 1.0, 1.0, 1.0, c02797_aCO, true, true, f2);
    }

    private void aZW() {
        ArrayList<String> arrayList = new ArrayList<String>();
        boolean bl = C05125_db.getInstance().fD().isOpen();
        if (!bl && this.bVI == null) {
            return;
        }
        if (bl) {
            arrayList.add((Object)((Object)C02489_WZ.GREEN) + C02489_WZ.BOLD.toString() + C01883_LC.b("Example Door", new Object[0]));
            arrayList.add((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Example Lever", new Object[0]) + (Object)((Object)C02489_WZ.WHITE) + " - " + C01883_LC.b("State: ", new Object[0]));
            arrayList.add((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Example Lever", new Object[0]) + (Object)((Object)C02489_WZ.WHITE) + " - " + C01883_LC.b("State: ", new Object[0]));
            arrayList.add((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Example Lever", new Object[0]) + (Object)((Object)C02489_WZ.WHITE) + " - " + C01883_LC.b("State: ", new Object[0]));
            arrayList.add((Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("Example Lever", new Object[0]) + (Object)((Object)C02489_WZ.WHITE) + " - " + C01883_LC.b("State: ", new Object[0]));
            arrayList.add((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Example Lever", new Object[0]) + (Object)((Object)C02489_WZ.WHITE) + " - " + C01883_LC.b("State: ", new Object[0]));
        }
        if (this.bVI != null && !bl && this.bKf != null && C05125_db.minecraft.UQ().b(this.bKf) < 720.0) {
            if (this.bVy == -1) {
                arrayList.add((Object)((Object)C02489_WZ.RED) + C02489_WZ.BOLD.toString() + C01883_LC.b("Unable to identify layout", new Object[0]));
                arrayList.add((Object)((Object)C02489_WZ.WHITE) + C01883_LC.b("We don't seem to know this puzzle layout.", new Object[0]));
                arrayList.add((Object)((Object)C02489_WZ.WHITE) + C01883_LC.b("Report it with a screenshot so we can support it!", new Object[0]));
            } else {
                Pair<String, C02489_WZ> pair = this.l(this.bVI);
                String string = (Object)((Object)pair.getB()) + C02489_WZ.BOLD.toString() + pair.getA();
                arrayList.add(string);
                if (!this.bVv.containsKey(this.bVy)) {
                    return;
                }
                List<Pair<C02382_UY, N05752_c>> list = this.bVv.get(this.bVy).get((Object)this.bVI);
                for (Pair object : list) {
                    N05750_a n05750_a;
                    if (object == null || (n05750_a = this.bVC.get(object.getA())) == null || !this.a(C02382_UY.LEVER, n05750_a)) continue;
                    boolean bl2 = this.H(n05750_a.ZC());
                    boolean bl3 = object.getB() == N05752_c.DOWN;
                    boolean bl4 = !bl2;
                    boolean bl5 = object.getB() == N05752_c.UP;
                    boolean bl6 = bl2 && bl3 || bl4 && bl5;
                    Pair<String, C02489_WZ> pair2 = this.k((C02382_UY)((Object)object.getA()));
                    arrayList.add((Object)((Object)pair2.getB()) + pair2.getA() + (Object)((Object)C02489_WZ.WHITE) + " - " + C01883_LC.b("State: ", new Object[0]) + (Object)((Object)(bl6 ? C02489_WZ.GREEN : C02489_WZ.RED)) + ((N05752_c)((Object)object.getB())).name);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.aDZ();
            boolean bl7 = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
            int n = 0;
            int n2 = 5;
            for (String string : arrayList) {
                this.a(this.XI.get(n), 5.0f, (float)(n2 + (int)((double)(3 * n) / 0.25)), string, bl7, true, baU);
                ++n;
            }
            this.aEa();
        }
    }

    private void aZX() {
        int n = 1;
        while (n <= 4) {
            int n2 = n++;
            this.bVx.add(new C04538_arX(this, n2, n2));
        }
    }

    private void aZY() {
        C07068_t.c(bVn, n08665_a -> {
            if (!n08665_a.isSuccess()) {
                LOGGER.error("An error occurred while trying to load the water room layout file!");
                return;
            }
            try {
                this.bVv = (Map)C05125_db.iQ.fromJson(n08665_a.getContent(), new C04539_arY(this).getType());
                if (this.bVv == null) {
                    this.bVv = new HashMap<Integer, Map<C02382_UY, List<Pair<C02382_UY, N05752_c>>>>();
                }
            }
            catch (Exception exception) {
                LOGGER.error("Failed to parse water room layout", (Throwable)exception);
            }
        });
        C07068_t.c(bVo, n08665_a -> {
            if (!n08665_a.isSuccess()) {
                LOGGER.error("An error occurred while trying to load the water room layout file!");
                return;
            }
            try {
                this.bVw = (Map)C05125_db.iQ.fromJson(n08665_a.getContent(), new C04540_arZ(this).getType());
            }
            catch (Exception exception) {
                LOGGER.error("Failed to parse water room layout", (Throwable)exception);
            }
        });
    }

    public static enum N05752_c {
        UP(C01883_LC.b("Up", new Object[0])),
        DOWN(C01883_LC.b("Down", new Object[0]));

        final String name;

        private N05752_c(String string2) {
            this.name = string2;
        }
    }

    public static abstract class N05751_b {
        private final int bVL;

        public N05751_b(int n) {
            this.bVL = n;
        }

        public int baa() {
            return this.bVL;
        }

        public abstract boolean b(C02525_XI var1);
    }

    public static class N05750_a {
        private final C02541_XY bVK;
        private final C02554_Xl qx;

        public N05750_a(C02541_XY c02541_XY, C02554_Xl c02554_Xl) {
            this.bVK = c02541_XY;
            this.qx = c02554_Xl;
        }

        public C02541_XY aZZ() {
            return this.bVK;
        }

        public C02554_Xl ZC() {
            return this.qx;
        }
    }
}

