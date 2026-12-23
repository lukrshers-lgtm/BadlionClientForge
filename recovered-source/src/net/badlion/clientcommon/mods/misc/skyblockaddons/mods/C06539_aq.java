/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02601_Yf;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05231_fb;
import net.badlion.a.C05233_fd;
import net.badlion.a.C05244_fo;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06540_ar;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C07002_bi;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;

public class C06539_aq
extends C02615_Yt {
    private static final C02442_Vf bKz = C05125_db.minecraft.UX().b(C02382_UY.SEA_LANTERN).kC();
    private static final C02442_Vf bKA = C05125_db.minecraft.UX().b(C02382_UY.STONE_BUTTON).kC();
    private static final C02442_Vf bKB = C05125_db.minecraft.UX().b(C02449_Vm.ARROW).kC();
    private static final int bKC = 111;
    private static final int bKD = 120;
    private static final int bKE = 92;
    private static final int bKF = 4;
    private static final int bKG = 4;
    private static final int bKH = 64;
    private static final int bKI = 126;
    private static final int bKJ = 50;
    private static final int bKK = 6;
    private static final int bKL = 6;
    private static final C02797_aCO brp = new C02797_aCO(-1711341568);
    private final transient Object lock = new Object();
    private final transient C02601_Yf bKM;
    private final transient Map<Vector2i, N08029_a> bKN = new HashMap<Vector2i, N08029_a>();
    private transient int[][] bKO = new int[5][5];
    private final transient List<C02554_Xl> bKP = new ArrayList<C02554_Xl>();
    private transient short bKQ = 0;
    private transient N08031_c bKR = N08031_c.NONE;
    private final transient HashSet<C02554_Xl> bKS = new HashSet();
    private transient int[] bKT;
    private transient int currentIndex = 1;
    private transient N08032_d bKU = N08032_d.NONE;
    private transient N08032_d bKV = N08032_d.NONE;
    private transient String bKW;
    private transient long tick = 0L;
    private transient boolean bKX = false;
    private transient C02599_Yd qA;
    private transient C02554_Xl bKY;
    private transient C02554_Xl bKZ;

    public C06539_aq() {
        super("Terminal Solvers", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.bKM = C05125_db.minecraft.Vs();
        if (this.bKM != null) {
            this.bKY = this.bKM.T(-2, 120, 75);
            this.bKZ = this.bKM.T(-2, 124, 79);
        }
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableTerminalSolver.isTrue() && C04617_asx.isInDungeon();
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.ITEM_TOOLTIP_RENDER);
        this.registerEvent(C06391_a.GUI_OPEN_CONTAINER);
        this.registerEvent(C06391_a.GUI_CLOSE_CONTAINER);
        this.registerEvent(C06391_a.GUI_CONTAINER_POST_RENDER);
        this.registerEvent(C06391_a.BLOCK_CHANGE);
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.WORLD_SWITCH);
        this.registerEvent(C06391_a.SERVER_SET_SLOT);
    }

    @Override
    public void onEvent(Event event) {
        Event event2;
        if (event instanceof C05244_fo) {
            event2 = (C05244_fo)event;
            if (((C05244_fo)event2).kw().lb()) {
                this.bKO = new int[5][5];
                this.bKT = null;
                this.bKU = N08032_d.NONE;
                this.bKX = false;
                this.bKQ = 0;
                this.bKR = N08031_c.NONE;
                this.bKP.clear();
                this.bKS.clear();
                this.bKN.clear();
                this.currentIndex = 1;
            }
            if (((C05244_fo)event2).kw().Xe() && this.bKU == N08032_d.ARROWS) {
                this.bKU = N08032_d.NONE;
                this.bKN.clear();
            }
        }
        if (!this.isEnabled() || !C04617_asx.isInDungeon()) {
            return;
        }
        if (event instanceof C05223_fT) {
            this.aUP();
        }
        if (event instanceof C05233_fd) {
            this.aUM();
        }
        if (event instanceof C05231_fb) {
            this.aUN();
        }
        if (event instanceof C05228_fY && this.bKU == N08032_d.ARROWS) {
            float f2 = C05125_db.minecraft.US().akf();
            this.cM(f2);
        }
        if (event instanceof C05162_eL) {
            event2 = (C05162_eL)event;
            this.e(((C05162_eL)event2).kz(), ((C05162_eL)event2).kx());
        }
        super.onEvent(event);
    }

    public boolean aUL() {
        switch (this.bKU) {
            case CORRECT_PANES: 
            case TIMING: {
                return true;
            }
        }
        return C04054_aiQ.getSkyblockAddons().terminalSolvers.aUL();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aUM() {
        Object object = this.lock;
        synchronized (object) {
            this.aUO();
        }
    }

    private void aUN() {
        if (this.bKU == N08032_d.CORRECT_PANES || this.bKU == N08032_d.TIMING) {
            this.bKV = this.bKU;
            this.bKU = N08032_d.NONE;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aUO() {
        Object object = this.lock;
        synchronized (object) {
            C02437_Va c02437_Va;
            String string;
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null) {
                return;
            }
            C02438_Vb c02438_Vb = c02374_UQ.Zi();
            if (c02438_Vb instanceof C02437_Va && (string = C02489_WZ.getTextWithoutFormattingCodes((c02437_Va = (C02437_Va)c02438_Vb).ZR())) != null && !string.isEmpty()) {
                N08032_d n08032_d = string.equals("Correct all the panes!") ? N08032_d.CORRECT_PANES : (string.equals("Click the button on time!") ? N08032_d.TIMING : N08032_d.NONE);
                if (this.bKW != null) {
                    if (n08032_d != N08032_d.NONE && (this.bKU == N08032_d.ARROWS || this.bKU == N08032_d.SIMON_SAYS)) {
                        this.bKV = N08032_d.NONE;
                    }
                    if (n08032_d != N08032_d.NONE && n08032_d != this.bKV) {
                        this.bKU = n08032_d;
                    } else if (n08032_d == this.bKV && !this.bKW.equals(string)) {
                        this.bKU = n08032_d;
                    } else if (this.bKW.equals(string)) {
                        this.bKU = n08032_d;
                    }
                }
                this.bKW = string;
            }
        }
    }

    private void aUP() {
        if (++this.tick % 5L == 0L && this.bKM != null) {
            if (this.bKY == null) {
                this.bKY = this.bKM.T(-2, 120, 75);
                this.bKZ = this.bKM.T(-2, 124, 79);
            }
            C05125_db.jp.l(() -> {
                Object object = this.lock;
                synchronized (object) {
                    if (this.bKU == N08032_d.ARROWS && C05125_db.minecraft.UQ().b(this.bKZ) > 100.0) {
                        this.bKU = N08032_d.NONE;
                    }
                    if (this.bKU == N08032_d.SIMON_SAYS && C05125_db.minecraft.UQ().b(this.bKZ) < 100.0) {
                        this.bKU = N08032_d.NONE;
                    }
                    if (this.bKU == N08032_d.NONE) {
                        this.aUQ();
                    }
                }
            });
        }
    }

    public void cM(float f2) {
        if (!this.bKS.isEmpty()) {
            this.dj(f2);
        }
        if (this.bKU == N08032_d.ARROWS) {
            this.aUR();
        } else if (this.bKR == N08031_c.PLAYER_PHASE && this.bKP.size() > this.bKQ) {
            for (int i = this.bKQ; i < this.bKP.size(); ++i) {
                C02554_Xl c02554_Xl = this.bKP.get(i);
                this.a(c02554_Xl, i - this.bKQ);
            }
        }
    }

    private void dj(float f2) {
        for (C02554_Xl c02554_Xl : this.bKS) {
            C02541_XY c02541_XY = this.qA.k(c02554_Xl);
            if (c02541_XY == null || c02541_XY.alX().akV() || c02541_XY.akL()) continue;
            C07034_ci.a(c02554_Xl, brp, true, true, f2);
        }
    }

    private void aUQ() {
        this.qA = C05125_db.minecraft.kA();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (this.qA == null || c02374_UQ == null) {
            return;
        }
        if (c02374_UQ.b(this.bKZ) <= 100.0) {
            if (this.bKN.size() < 25) {
                int n;
                Vector2i vector2i;
                Vector2i vector2i2;
                Object object;
                Object object2;
                List<C02367_UJ> list = this.qA.e(this.bKZ.getX(), this.bKZ.getY() + 1, this.bKZ.getZ() + 1, this.bKY.getX() + 1, this.bKY.getY(), this.bKY.getZ());
                ArrayList<N08029_a> arrayList = new ArrayList<N08029_a>();
                ArrayList<N08029_a> arrayList2 = new ArrayList<N08029_a>();
                Iterator<C02525_XI> iterator = C02525_XI.b(this.bKY, this.bKZ).iterator();
                int n2 = 0;
                while (iterator.hasNext()) {
                    int n3 = n2 % 5;
                    int n4 = n2 / 5;
                    object2 = new Vector2i(n3, n4);
                    C02525_XI c02525_XI = iterator.next();
                    Object object3 = null;
                    for (C02367_UJ c02367_UJ : list) {
                        if (!c02367_UJ.Xe() || c02525_XI.getX() != (int)Math.floor(c02367_UJ.lO()) || c02525_XI.getY() != (int)Math.floor(c02367_UJ.lP()) || c02525_XI.getZ() != (int)Math.floor(c02367_UJ.lQ())) continue;
                        object3 = c02367_UJ;
                        break;
                    }
                    object = N08030_b.NONE;
                    if (object3 != null) {
                        object = this.a(this.qA, (C02367_UJ)object3, c02525_XI);
                        if (object == null) continue;
                        N08029_a j = new N08029_a((C02367_UJ)object3, c02525_XI.P(-1, 0, 0), (N08030_b)((Object)object), (Vector2i)object2);
                        if (object != null) {
                            switch (C06540_ar.bLb[((Enum)object).ordinal()]) {
                                case 1: {
                                    arrayList2.add(j);
                                    break;
                                }
                                case 2: {
                                    arrayList.add(j);
                                }
                            }
                        }
                    }
                    this.bKN.put((Vector2i)object2, new N08029_a((C02367_UJ)object3, c02525_XI.P(-1, 0, 0), (N08030_b)((Object)object), (Vector2i)object2));
                    this.bKO[n3][n4] = object3 != null ? 1 : 0;
                    ++n2;
                }
                LinkedList<Vector2i> linkedList = new LinkedList<Vector2i>();
                ArrayList arrayList3 = new ArrayList();
                for (Object object3 : arrayList) {
                    for (N08029_a n08029_a : arrayList2) {
                        vector2i2 = new Vector2i[5][5];
                        linkedList.addLast(((N08029_a)object3).bLf);
                        vector2i2[((N08029_a)object3).bLf.x][((N08029_a)object3).bLf.y] = ((N08029_a)object3).bLf;
                        block14: while (!linkedList.isEmpty()) {
                            vector2i = (Vector2i)linkedList.poll();
                            for (RenderDirection renderDirection : RenderDirection.values()) {
                                Vector2i vector2i3 = null;
                                if (renderDirection.equals((Object)RenderDirection.NORTH) || renderDirection.equals((Object)RenderDirection.SOUTH)) continue;
                                Vector3i vector3i = renderDirection.getVector();
                                int n3 = n = vector2i.x + vector3i.x() >= 0 && vector2i.x + vector3i.x() < 5 && vector2i.y + vector3i.y() >= 0 && vector2i.y + vector3i.y() < 5 && this.bKO[vector2i.x + vector3i.x()][vector2i.y + vector3i.y()] != 0 ? 1 : 0;
                                if (vector2i2[vector2i.x + n * vector3i.x()][vector2i.y + n * vector3i.y()] == null) {
                                    vector2i3 = new Vector2i(vector2i.x + n * vector3i.x(), vector2i.y + n * vector3i.y());
                                }
                                if (vector2i3 == null) continue;
                                linkedList.addLast(vector2i3);
                                vector2i2[vector2i3.x][vector2i3.y] = new Vector2i(vector2i.x, vector2i.y);
                                if (!n08029_a.bLf.equals((Object)vector2i3)) continue;
                                ArrayList<Vector2i> arrayList4 = new ArrayList<Vector2i>();
                                Vector2i vector2i4 = vector2i;
                                arrayList4.add(vector2i3);
                                arrayList4.add(vector2i);
                                while (!vector2i4.equals((Object)((N08029_a)object3).bLf)) {
                                    vector2i4 = vector2i2[vector2i4.x][vector2i4.y];
                                    arrayList4.add(vector2i4);
                                }
                                arrayList3.add(arrayList4);
                                linkedList.clear();
                                continue block14;
                            }
                        }
                    }
                }
                object2 = new ArrayList();
                if (this.bKO[0][4] == 1 && this.bKO[1][0] == 1 && this.bKO[2][4] == 1 && this.bKO[3][0] == 1 && this.bKO[4][4] == 1) {
                    for (int i = 0; i < arrayList3.size(); ++i) {
                        if (((List)arrayList3.get(i)).size() != 8) continue;
                        object2.add(i);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    for (int i = 0; i < arrayList3.size(); ++i) {
                        if (object2.contains(i)) continue;
                        object = (List)arrayList3.get(i);
                        block19: for (int j = 0; j < object.size() - 1; ++j) {
                            vector2i2 = (Vector2i)object.get(j);
                            vector2i = (Vector2i)object.get(j + 1);
                            int n4 = vector2i2.x - vector2i.x;
                            int n5 = vector2i2.y - vector2i.y;
                            for (RenderDirection renderDirection : RenderDirection.values()) {
                                if (renderDirection.equals((Object)RenderDirection.NORTH) || renderDirection.equals((Object)RenderDirection.SOUTH)) continue;
                                n = renderDirection.getVector().x();
                                int n6 = renderDirection.getVector().y();
                                if (n4 != n || n5 != n6) continue;
                                int n7 = 0;
                                switch (renderDirection) {
                                    case EAST: {
                                        n7 = 3;
                                        break;
                                    }
                                    case WEST: {
                                        n7 = 7;
                                        break;
                                    }
                                    case DOWN: {
                                        n7 = 5;
                                        break;
                                    }
                                    case UP: {
                                        n7 = 1;
                                    }
                                }
                                N08029_a n08029_a = this.bKN.get(vector2i2);
                                if (n08029_a == null) continue block19;
                                n08029_a.bLg = n7;
                                continue block19;
                            }
                        }
                    }
                }
            } else {
                this.bKU = N08032_d.ARROWS;
            }
        }
        if (C02524_XH.d(c02374_UQ.lO(), c02374_UQ.lP(), c02374_UQ.lQ(), 111.0, 120.0, 92.0) <= 225.0) {
            this.bKU = N08032_d.SIMON_SAYS;
        }
    }

    private void aUR() {
        for (N08029_a n08029_a : this.bKN.values()) {
            int n;
            if (!n08029_a.bLe.equals((Object)N08030_b.ARROW_FALSE) || n08029_a.bLd == null || (n = n08029_a.aUT()) <= 0) continue;
            this.a(n08029_a.bLd, -1);
            this.a(new Vector3d((double)n08029_a.bLd.getX(), (double)n08029_a.bLd.getY(), (double)n08029_a.bLd.getZ()), String.valueOf(n));
        }
    }

    public boolean S(C02367_UJ c02367_UJ) {
        if (this.bKU != N08032_d.ARROWS || C04054_aiQ.getSkyblockAddons().terminalSolverArrowPuzzleCancelMisclicks.isFalse() || !c02367_UJ.Xe() || C04083_ait.bho.aGC() && C06930_aP.bBF()) {
            return false;
        }
        int n = (int)(Math.floor(c02367_UJ.lO()) - (double)this.bKY.getX());
        int n2 = (int)(Math.floor(c02367_UJ.lP()) - (double)this.bKY.getY());
        int n3 = (int)(Math.floor(c02367_UJ.lQ()) - (double)this.bKY.getZ());
        if (n != 0) {
            return false;
        }
        Vector2i vector2i = new Vector2i(n2, n3);
        N08029_a n08029_a = this.bKN.get(vector2i);
        if (n08029_a == null) {
            return false;
        }
        return n08029_a.aUU();
    }

    public void e(C02541_XY c02541_XY, C02554_Xl c02554_Xl) {
        if (c02554_Xl.getY() >= 120 && c02554_Xl.getY() < 124 && c02554_Xl.getZ() >= 92 && c02554_Xl.getZ() < 96) {
            if (c02554_Xl.getX() == 111) {
                if (c02541_XY.alX().akE().a(bKz) && !this.bKP.contains(c02554_Xl)) {
                    this.bKP.add(c02554_Xl);
                }
            } else if (c02554_Xl.getX() == 110) {
                if (c02541_XY.alX().akL()) {
                    this.bKR = N08031_c.SIMON_PHASE;
                    this.bKQ = 0;
                } else if (c02541_XY.alX().akE().a(bKA)) {
                    this.bKR = N08031_c.PLAYER_PHASE;
                }
            }
        }
        if (c02554_Xl.getY() >= 126 && c02554_Xl.getY() < 132 && c02554_Xl.getX() >= 64 && c02554_Xl.getX() < 70 && c02554_Xl.getZ() == 50 && this.qA.k(c02554_Xl).alX().akV()) {
            if (this.bKS.contains(c02554_Xl)) {
                this.bKS.clear();
            }
            this.bKS.add(c02554_Xl);
        }
    }

    public void C(C02554_Xl c02554_Xl) {
        if (this.qA != null && c02554_Xl != null && this.qA.k(c02554_Xl) != null && bKA.a(this.qA.k(c02554_Xl).alX().akE()) && c02554_Xl.getX() == 110 && c02554_Xl.getY() == 121 && c02554_Xl.getZ() == 91) {
            this.bKQ = 0;
            this.bKP.clear();
            return;
        }
        if (this.bKR == N08031_c.PLAYER_PHASE && this.qA != null && c02554_Xl != null && this.qA.k(c02554_Xl) != null && bKA.a(this.qA.k(c02554_Xl).alX().akE())) {
            if (this.bKQ >= this.bKP.size()) {
                return;
            }
            C02554_Xl c02554_Xl2 = this.bKP.get(this.bKQ);
            C02554_Xl c02554_Xl3 = c02554_Xl.M(1, 0, 0);
            if (c02554_Xl3.getX() == c02554_Xl2.getX() && c02554_Xl3.getY() == c02554_Xl2.getY() && c02554_Xl3.getZ() == c02554_Xl2.getZ()) {
                this.bKQ = (short)(this.bKQ + 1);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void gt(int n) {
        Object object = this.lock;
        synchronized (object) {
            if (!this.bKX && this.bKT != null && n == this.bKT[this.currentIndex] && this.currentIndex > this.bKT.length - 1) {
                this.bKX = true;
            }
        }
    }

    private void a(Vector3d vector3d, String string) {
        C05125_db.iW.aet();
        Vector3d vector3d2 = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.b((Vector3dc)vector3d2.negate());
        C05125_db.iW.z(vector3d.x + 1.0, vector3d.y + 0.6, vector3d.z + 0.5);
        C05125_db.iW.adY();
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        }
        float f2 = 1.6f;
        float f3 = f2 * 0.016666668f;
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        float f4 = -c02460_Vx.getPlayerViewY();
        float f5 = c02460_Vx.getPlayerViewX();
        int n = C05125_db.minecraft.UP().cq(string) / 2;
        C05125_db.iW.A(f4, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(f5, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.r(-f3, -f3, -f3);
        C05125_db.iW.aea();
        C05125_db.iW.adX();
        C05125_db.iW.n(770, 771, 1, 0);
        c02457_Vu.a(string, -n, 0, C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().terminalSolverArrowPuzzleTextColor, false, true);
        C05125_db.iW.aeb();
        C05125_db.iW.adZ();
        C05125_db.iW.aeu();
    }

    private void a(C02554_Xl c02554_Xl, int n) {
        Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.aet();
        C05125_db.iW.b((Vector3dc)vector3d.negate());
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.adT();
        C05125_db.iW.n(770, 771, 1, 0);
        Vector3d vector3d2 = new Vector3d((double)c02554_Xl.getX(), (double)c02554_Xl.getY() + 0.25, (double)c02554_Xl.getZ());
        Vector3d vector3d3 = new Vector3d((double)c02554_Xl.getX(), (double)c02554_Xl.getY() + 0.75, (double)c02554_Xl.getZ());
        if (this.bKU == N08032_d.ARROWS) {
            vector3d2.add(1.25, 0.0, 0.75);
            vector3d3.add(1.0, 0.0, 0.25);
        } else {
            vector3d2.add(0.0, 0.0, 0.75);
            vector3d3.add(-0.25, 0.0, 0.25);
        }
        switch (n) {
            case -1: {
                C06910_W.a(C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().terminalSolverIndicatorColor.Ay());
                break;
            }
            case 0: {
                C06910_W.bindHexColorRGBA(-1727987968);
                break;
            }
            case 1: {
                C06910_W.bindHexColorRGBA(0x66FFFF00);
                break;
            }
            default: {
                C06910_W.bindHexColorRGBA(0x33FF0000);
            }
        }
        this.c((Vector3dc)vector3d2, (Vector3dc)vector3d3);
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aeu();
    }

    private void c(Vector3dc vector3dc, Vector3dc vector3dc2) {
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3dc2.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        c02496_Wg.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        c02496_Wg.A(vector3dc.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        c02496_Wg.A(vector3dc.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        c02496_Wg.A(vector3dc.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        c02496_Wg.A(vector3dc2.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        c02496_Wg.A(vector3dc2.x(), vector3dc.y(), vector3dc.z()).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3dc.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        c02496_Wg.A(vector3dc.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        c02496_Wg.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        c02496_Wg.A(vector3dc2.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3dc.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        c02496_Wg.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        c02496_Wg.A(vector3dc2.x(), vector3dc.y(), vector3dc.z()).endVertex();
        c02496_Wg.A(vector3dc2.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3dc2.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        c02496_Wg.A(vector3dc2.x(), vector3dc.y(), vector3dc.z()).endVertex();
        c02496_Wg.A(vector3dc2.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        c02496_Wg.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        c02496_Wg.RI();
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        c02496_Wg.A(vector3dc.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        c02496_Wg.A(vector3dc.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        c02496_Wg.A(vector3dc.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        c02496_Wg.RI();
    }

    private N08030_b a(C02599_Yd c02599_Yd, C02367_UJ c02367_UJ, C02554_Xl c02554_Xl) {
        C02444_Vh c02444_Vh = c02367_UJ.Xf();
        if (bKB.a(c02444_Vh.kC())) {
            switch (c02367_UJ.Xg()) {
                case NORTH: {
                    c02554_Xl = c02554_Xl.M(0, 0, 1);
                    break;
                }
                case SOUTH: {
                    c02554_Xl = c02554_Xl.M(0, 0, -1);
                    break;
                }
                case WEST: {
                    c02554_Xl = c02554_Xl.M(1, 0, 0);
                    break;
                }
                case EAST: {
                    c02554_Xl = c02554_Xl.M(-1, 0, 0);
                }
            }
            if (c02599_Yd.k(c02554_Xl).alX().akE().a(bKz)) {
                return N08030_b.ARROW_TRUE;
            }
            return N08030_b.ARROW_FALSE;
        }
        if (c02444_Vh.aaJ() == 14) {
            return N08030_b.GREEN_WOOL;
        }
        if (c02444_Vh.aaJ() == 5) {
            return N08030_b.RED_WOOL;
        }
        return null;
    }

    private static class N08029_a {
        public final C02367_UJ bLc;
        public final C02554_Xl bLd;
        public final N08030_b bLe;
        public final Vector2i bLf;
        public int bLg;
        public int bLh;
        public long bLi;

        public N08029_a(C02367_UJ c02367_UJ, C02554_Xl c02554_Xl, N08030_b n08030_b, Vector2i vector2i) {
            this.bLc = c02367_UJ;
            this.bLd = c02554_Xl;
            this.bLe = n08030_b;
            this.bLf = vector2i;
        }

        public int aUT() {
            if (this.bLc == null) {
                return -1;
            }
            int n = this.bLg - this.aUV();
            if (n < 0) {
                n += 8;
            }
            return n;
        }

        public boolean aUU() {
            if (this.bLc == null) {
                return false;
            }
            if (this.aUT() == 0) {
                return true;
            }
            this.bLh = (this.aUV() + 1) % 8;
            this.bLi = System.currentTimeMillis();
            return false;
        }

        private int aUV() {
            if (System.currentTimeMillis() - this.bLi < 500L) {
                return this.bLh;
            }
            return this.bLc.Xh();
        }
    }

    public static enum N08032_d {
        SIMON_SAYS,
        ARROWS,
        CORRECT_PANES,
        TIMING,
        NONE;

    }

    private static enum N08031_c {
        PLAYER_PHASE,
        SIMON_PHASE,
        NONE;

    }

    private static enum N08030_b {
        RED_WOOL,
        GREEN_WOOL,
        ARROW_TRUE,
        ARROW_FALSE,
        NONE;

    }
}

