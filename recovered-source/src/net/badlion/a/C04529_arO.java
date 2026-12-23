/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector2i
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02601_Yf;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04163_akT;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04246_alx;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06982_bO;
import net.badlion.clientcommon.util.C07002_bi;
import net.badlion.clientcommon.util.C07003_bj;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C04529_arO {
    private static final Logger LOGGER = LogManager.getLogger(C04529_arO.class);
    private static final String bUp = "blc/skyblock/BoulderPatterns.json";
    private static final C02442_Vf bKA = C05125_db.minecraft.UX().b(C02382_UY.STONE_BUTTON).kC();
    private static final int bLn = 66;
    private final transient C02601_Yf bKM;
    private final transient C02496_Wg ja;
    private final transient HashSet<String> bUq = new HashSet();
    private transient RenderDirection facing;
    private transient C02554_Xl bUr;
    private transient int bUs = 10;
    private transient int currentIndex = 0;
    private transient List<N05740_c> bUt = new ArrayList<N05740_c>();
    private transient Character[][] bUu = new Character[7][7];
    private transient int axv = 0;
    private transient boolean initialized = false;
    private transient boolean bUv = false;
    private transient List<N05739_b> bUw = new ArrayList<N05739_b>();
    private transient boolean bUx = false;

    public C04529_arO() {
        this.bKM = C05125_db.minecraft.Vs();
        this.ja = C05125_db.ja;
    }

    private void aZA() {
        InputStream inputStream = C07072_x.getResourceAsStream(bUp);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                this.bUw = (List)C05125_db.iQ.fromJson((Reader)bufferedReader, (Type)C06982_bO.a(List.class, new Type[]{N05739_b.class}));
                this.initialized = true;
            }
            catch (Exception exception) {
                LOGGER.debug("An error occurred while trying to load the boulder patterns file!", (Throwable)exception);
            }
        } else {
            LOGGER.debug("Unable to load the boulder patterns file!");
        }
    }

    private boolean aZB() {
        if (!this.initialized) {
            this.aZA();
        }
        for (N05739_b n05739_b : this.bUw) {
            boolean bl = false;
            int[][] nArray = n05739_b.pattern;
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i][0] == -1) continue;
                for (int j = 0; j < nArray[i].length; ++j) {
                    int n = n05739_b.pattern[i][j];
                    if (this.bUu[i][n] != null && this.bUu[i][n].equals(Character.valueOf('X'))) continue;
                    bl = true;
                    break;
                }
                if (bl) break;
            }
            if (bl) continue;
            this.bUt = new ArrayList<N05740_c>(Arrays.asList(n05739_b.pathElements));
            return true;
        }
        return false;
    }

    public void j(C04205_alI c04205_alI) {
        RenderDirection renderDirection;
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(29, 66, 15);
        C02554_Xl c02554_Xl2 = C05125_db.minecraft.Vs().T(9, 68, 26);
        C02554_Xl c02554_Xl3 = C05125_db.minecraft.Vs().T(27, 68, 4);
        Vector2i vector2i = C04163_akT.a(c04205_alI.aLQ(), c04205_alI.getComponents());
        c02554_Xl = C04163_akT.a(c02554_Xl, c04205_alI.aLQ(), vector2i);
        c02554_Xl2 = C04163_akT.a(c02554_Xl2, c04205_alI.aLQ(), vector2i);
        c02554_Xl3 = C04163_akT.a(c02554_Xl3, c04205_alI.aLQ(), vector2i);
        C02541_XY c02541_XY = c02599_Yd.k(c02554_Xl);
        switch (c04205_alI.aLQ()) {
            case NORTH_WEST: {
                renderDirection = RenderDirection.EAST;
                break;
            }
            case NORTH_EAST: {
                renderDirection = RenderDirection.SOUTH;
                break;
            }
            case SOUTH_WEST: {
                renderDirection = RenderDirection.NORTH;
                break;
            }
            case SOUTH_EAST: {
                renderDirection = RenderDirection.WEST;
                break;
            }
            default: {
                renderDirection = RenderDirection.NORTH;
            }
        }
        if (c02541_XY.alX().afO()) {
            C02554_Xl c02554_Xl4 = c02554_Xl;
            C02554_Xl c02554_Xl5 = c02554_Xl2;
            C02554_Xl c02554_Xl6 = c02554_Xl3;
            C05125_db.jp.l(() -> this.a(c02599_Yd, c02554_Xl4, c02554_Xl5, c02554_Xl6, renderDirection));
        } else {
            this.bUx = true;
        }
    }

    public void a(C02599_Yd c02599_Yd, C02554_Xl c02554_Xl, C02554_Xl c02554_Xl2, C02554_Xl c02554_Xl3, RenderDirection renderDirection) {
        this.bUu = new Character[7][7];
        this.facing = renderDirection;
        this.bUr = c02554_Xl;
        this.b(c02599_Yd, c02554_Xl2, c02554_Xl3);
        this.aZE();
        ArrayList arrayList = new ArrayList(Arrays.asList(this.bUu));
        arrayList.remove(0);
        this.bUu = (Character[][])arrayList.toArray((T[])new Character[0][]);
        if (this.bUv || this.aZB()) {
            this.bUv = true;
            return;
        }
        if (this.b(this.bUu)) {
            return;
        }
        this.a(this.bUu, 0, this.bUt);
    }

    public void aZC() {
        if (++this.axv % 20 != 0) {
            return;
        }
        this.axv = 0;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        if (this.bUx) {
            C05125_db.jp.l(() -> {
                C04205_alI c04205_alI;
                C04246_alx c04246_alx;
                if (C04083_ait.bhE.aJB().isPresent() && (c04246_alx = C04083_ait.bhE.aJB().get()).aKW() != null && (c04205_alI = c04246_alx.aKW().aLl()) != null && (Objects.equals(c04205_alI.aLM(), "Boulder") || Objects.equals(c04205_alI.aLM(), "Boxes-Room"))) {
                    this.j(c04205_alI);
                }
            });
            this.bUx = false;
        }
    }

    public void aZD() {
        C02554_Xl c02554_Xl;
        if (this.facing == null || this.bUt.isEmpty()) {
            return;
        }
        if (this.currentIndex >= this.bUt.size()) {
            return;
        }
        N05740_c n05740_c = this.bUt.get(this.currentIndex);
        boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().boulderSolverButtons.getValue();
        int n = bl ? -2 : 0;
        switch (this.facing) {
            case NORTH: {
                c02554_Xl = this.bUr.M(3 * n05740_c.column - 10, n, 3 * n05740_c.row + 4);
                break;
            }
            case SOUTH: {
                c02554_Xl = this.bUr.M(-3 * n05740_c.column + 8, n, -3 * n05740_c.row - 6);
                break;
            }
            case EAST: {
                c02554_Xl = this.bUr.M(-3 * n05740_c.row - 6, n, 3 * n05740_c.column - 10);
                break;
            }
            case WEST: {
                c02554_Xl = this.bUr.M(3 * n05740_c.row + 4, n, -3 * n05740_c.column + 8);
                break;
            }
            default: {
                return;
            }
        }
        Vector3d vector3d = new Vector3d((double)c02554_Xl.getX(), (double)c02554_Xl.getY(), (double)c02554_Xl.getZ());
        if (bl) {
            this.a(n05740_c.direction, (Vector3dc)vector3d);
        } else {
            this.a(n05740_c, (Vector3dc)vector3d);
        }
    }

    private void a(N05740_c n05740_c, Vector3dc vector3dc) {
        Vector3d vector3d;
        Vector3d vector3d2;
        int n = 5;
        double d2 = (vector3dc.x() + vector3dc.x() + 3.0) / 2.0;
        double d3 = (vector3dc.z() + 3.0 + vector3dc.z()) / 2.0;
        if (this.facing == RenderDirection.NORTH && n05740_c.direction == N05738_a.UP || this.facing == RenderDirection.SOUTH && n05740_c.direction == N05738_a.DOWN || this.facing == RenderDirection.EAST && n05740_c.direction == N05738_a.LEFT || this.facing == RenderDirection.WEST && n05740_c.direction == N05738_a.RIGHT) {
            vector3d2 = new Vector3d(d2, vector3dc.y() - 0.5, vector3dc.z() + 3.0);
            vector3d = new Vector3d(d2, vector3dc.y() - 0.5, vector3dc.z() + 4.5);
            this.a((Vector3dc)new Vector3d(d2, vector3dc.y() - 0.5, vector3dc.z() + 3.0), (Vector3dc)new Vector3d(vector3dc.x() + 1.25, vector3dc.y() - 0.5, vector3dc.z() + 3.5), n, false);
            this.a((Vector3dc)new Vector3d(d2, vector3dc.y() - 0.5, vector3dc.z() + 3.0), (Vector3dc)new Vector3d(vector3dc.x() + 1.75, vector3dc.y() - 0.5, vector3dc.z() + 3.5), n, false);
        } else if (this.facing == RenderDirection.NORTH && n05740_c.direction == N05738_a.DOWN || this.facing == RenderDirection.SOUTH && n05740_c.direction == N05738_a.UP || this.facing == RenderDirection.EAST && n05740_c.direction == N05738_a.RIGHT || this.facing == RenderDirection.WEST && n05740_c.direction == N05738_a.LEFT) {
            vector3d2 = new Vector3d(d2, vector3dc.y() - 0.5, vector3dc.z());
            vector3d = new Vector3d(d2, vector3dc.y() - 0.5, vector3dc.z() - 1.5);
            this.a((Vector3dc)new Vector3d(d2, vector3dc.y() - 0.5, vector3dc.z()), (Vector3dc)new Vector3d(vector3dc.x() + 1.25, vector3dc.y() - 0.5, vector3dc.z() - 0.5), n, false);
            this.a((Vector3dc)new Vector3d(d2, vector3dc.y() - 0.5, vector3dc.z()), (Vector3dc)new Vector3d(vector3dc.x() + 1.75, vector3dc.y() - 0.5, vector3dc.z() - 0.5), n, false);
        } else if (this.facing == RenderDirection.NORTH && n05740_c.direction == N05738_a.LEFT || this.facing == RenderDirection.SOUTH && n05740_c.direction == N05738_a.RIGHT || this.facing == RenderDirection.EAST && n05740_c.direction == N05738_a.DOWN || this.facing == RenderDirection.WEST && n05740_c.direction == N05738_a.UP) {
            vector3d2 = new Vector3d(vector3dc.x() + 3.0, vector3dc.y() - 0.5, d3);
            vector3d = new Vector3d(vector3dc.x() + 4.5, vector3dc.y() - 0.5, d3);
            this.a((Vector3dc)new Vector3d(vector3dc.x() + 3.0, vector3dc.y() - 0.5, d3), (Vector3dc)new Vector3d(vector3dc.x() + 3.5, vector3dc.y() - 0.5, vector3dc.z() + 1.25), n, false);
            this.a((Vector3dc)new Vector3d(vector3dc.x() + 3.0, vector3dc.y() - 0.5, d3), (Vector3dc)new Vector3d(vector3dc.x() + 3.5, vector3dc.y() - 0.5, vector3dc.z() + 1.75), n, false);
        } else {
            vector3d2 = new Vector3d(vector3dc.x(), vector3dc.y() - 0.5, d3);
            vector3d = new Vector3d(vector3dc.x() - 1.5, vector3dc.y() - 0.5, d3);
            this.a((Vector3dc)new Vector3d(vector3dc.x(), vector3dc.y() - 0.5, d3), (Vector3dc)new Vector3d(vector3dc.x() - 0.5, vector3dc.y() - 0.5, vector3dc.z() + 1.25), n, false);
            this.a((Vector3dc)new Vector3d(vector3dc.x(), vector3dc.y() - 0.5, d3), (Vector3dc)new Vector3d(vector3dc.x() - 0.5, vector3dc.y() - 0.5, vector3dc.z() + 1.75), n, false);
        }
        this.a((Vector3dc)vector3d2, (Vector3dc)vector3d, n, false);
    }

    private void a(N05738_a n05738_a, Vector3dc vector3dc) {
        if (this.facing == RenderDirection.NORTH && n05738_a == N05738_a.UP || this.facing == RenderDirection.SOUTH && n05738_a == N05738_a.DOWN || this.facing == RenderDirection.EAST && n05738_a == N05738_a.LEFT || this.facing == RenderDirection.WEST && n05738_a == N05738_a.RIGHT) {
            this.c((Vector3dc)new Vector3d(vector3dc.x() + 1.25, vector3dc.y() + 1.25, vector3dc.z() + 3.0), (Vector3dc)new Vector3d(vector3dc.x() + 1.75, vector3dc.y() + 1.75, vector3dc.z() + 3.25));
        } else if (this.facing == RenderDirection.NORTH && n05738_a == N05738_a.DOWN || this.facing == RenderDirection.SOUTH && n05738_a == N05738_a.UP || this.facing == RenderDirection.EAST && n05738_a == N05738_a.RIGHT || this.facing == RenderDirection.WEST && n05738_a == N05738_a.LEFT) {
            this.c((Vector3dc)new Vector3d(vector3dc.x() + 1.25, vector3dc.y() + 1.25, vector3dc.z() - 0.25), (Vector3dc)new Vector3d(vector3dc.x() + 1.75, vector3dc.y() + 1.75, vector3dc.z()));
        } else if (this.facing == RenderDirection.NORTH && n05738_a == N05738_a.LEFT || this.facing == RenderDirection.SOUTH && n05738_a == N05738_a.RIGHT || this.facing == RenderDirection.EAST && n05738_a == N05738_a.DOWN || this.facing == RenderDirection.WEST && n05738_a == N05738_a.UP) {
            this.c((Vector3dc)new Vector3d(vector3dc.x() + 3.0, vector3dc.y() + 1.25, vector3dc.z() + 1.25), (Vector3dc)new Vector3d(vector3dc.x() + 3.25, vector3dc.y() + 1.75, vector3dc.z() + 1.75));
        } else {
            this.c((Vector3dc)new Vector3d(vector3dc.x() - 0.25, vector3dc.y() + 1.25, vector3dc.z() + 1.25), (Vector3dc)new Vector3d(vector3dc.x(), vector3dc.y() + 1.75, vector3dc.z() + 1.75));
        }
    }

    private void c(Vector3dc vector3dc, Vector3dc vector3dc2) {
        C06910_W.a(C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().boulderSolverIndicatorColor.Ay());
        Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.aet();
        C05125_db.iW.b((Vector3dc)vector3d.negate());
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C05125_db.iW.adT();
        C05125_db.iW.adY();
        C05125_db.iW.n(770, 771, 1, 0);
        GL11.glLineWidth((float)2.0f);
        this.ja.a(7, C02496_Wg.N03373_a.POSITION);
        this.ja.A(vector3dc2.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        this.ja.A(vector3dc.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        this.ja.A(vector3dc.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        this.ja.RI();
        this.ja.a(7, C02496_Wg.N03373_a.POSITION);
        this.ja.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc.y(), vector3dc.z()).endVertex();
        this.ja.RI();
        this.ja.a(7, C02496_Wg.N03373_a.POSITION);
        this.ja.A(vector3dc.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        this.ja.RI();
        this.ja.a(7, C02496_Wg.N03373_a.POSITION);
        this.ja.A(vector3dc.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        this.ja.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        this.ja.RI();
        this.ja.a(7, C02496_Wg.N03373_a.POSITION);
        this.ja.A(vector3dc2.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        this.ja.RI();
        this.ja.a(7, C02496_Wg.N03373_a.POSITION);
        this.ja.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        this.ja.A(vector3dc.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        this.ja.A(vector3dc.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        this.ja.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.adZ();
        C05125_db.iW.aeu();
    }

    private void a(Vector3dc vector3dc, Vector3dc vector3dc2, int n, boolean bl) {
        Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.aet();
        C05125_db.iW.b((Vector3dc)vector3d.negate());
        C05125_db.iW.aeo();
        C05125_db.iW.adT();
        C05125_db.iW.aeb();
        C05125_db.iW.n(770, 771, 1, 0);
        GL11.glLineWidth((float)n);
        if (!bl) {
            GL11.glDisable((int)2929);
            C05125_db.iW.dM(false);
        }
        C06910_W.a(C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().boulderSolverIndicatorColor.Ay());
        this.ja.a(3, C02496_Wg.N03373_a.POSITION);
        this.ja.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        this.ja.RI();
        if (!bl) {
            GL11.glEnable((int)2929);
            C05125_db.iW.dM(true);
        }
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeu();
    }

    private void aZE() {
        switch (this.facing) {
            case NORTH: {
                this.bUu = C07003_bj.b(Character.class, C07003_bj.c(Character.class, this.bUu, 7), 7);
                break;
            }
            case SOUTH: {
                this.bUu = C07003_bj.a(Character.class, C07003_bj.c(Character.class, this.bUu, 7), 7);
                break;
            }
            case EAST: {
                this.bUu = C07003_bj.a(Character.class, this.bUu, 7);
                break;
            }
            case WEST: {
                this.bUu = C07003_bj.b(Character.class, this.bUu, 7);
            }
        }
    }

    private RenderDirection a(C02599_Yd c02599_Yd, C02554_Xl c02554_Xl, C02554_Xl c02554_Xl2) {
        if (c02599_Yd.k(c02554_Xl.M(11, -2, -2)).alX().afO()) {
            return RenderDirection.NORTH;
        }
        if (c02599_Yd.k(c02554_Xl2.M(-11, -2, 2)).alX().afO()) {
            return RenderDirection.SOUTH;
        }
        if (c02599_Yd.k(c02554_Xl.M(-2, -2, 11)).alX().afO()) {
            return RenderDirection.WEST;
        }
        if (c02599_Yd.k(c02554_Xl2.M(2, -2, -11)).alX().afO()) {
            return RenderDirection.EAST;
        }
        return null;
    }

    private void b(C02599_Yd c02599_Yd, C02554_Xl c02554_Xl, C02554_Xl c02554_Xl2) {
        int n = c02554_Xl2.getX();
        int n2 = c02554_Xl2.getZ();
        switch (this.facing) {
            case NORTH: {
                n = c02554_Xl.getX();
                n2 = c02554_Xl.getZ();
                break;
            }
            case WEST: {
                n = c02554_Xl.getX();
                n2 = c02554_Xl2.getZ();
                break;
            }
            case EAST: {
                n = c02554_Xl2.getX();
                n2 = c02554_Xl.getZ();
                break;
            }
            case SOUTH: {
                n = c02554_Xl2.getX();
                n2 = c02554_Xl2.getZ();
            }
        }
        int n3 = n - 1;
        for (int i = 0; i < 7; ++i) {
            int n4 = n2 - 1;
            for (int j = 0; j < 7; ++j) {
                C02554_Xl c02554_Xl3 = this.bKM.T(n3, 66, n4);
                if (c02599_Yd.k(c02554_Xl3).alX().akr()) {
                    this.bUu[i][j] = Character.valueOf('X');
                }
                n4 -= 3;
            }
            n3 -= 3;
        }
    }

    public void reset() {
        this.bUu = new Character[7][7];
        this.bUq.clear();
        this.bUt.clear();
        this.bUs = 10;
        this.facing = null;
        this.currentIndex = 0;
        this.bUv = false;
    }

    private int a(Character[][] characterArray, int n, List<N05740_c> list) {
        if (n > 9) {
            return 10;
        }
        String string = C07003_bj.a(characterArray);
        if (this.bUq.contains(string)) {
            return 10;
        }
        this.bUq.add(string);
        if (this.b(characterArray)) {
            return n;
        }
        Character[][] characterArray2 = this.a(characterArray);
        ArrayList<N05740_c> arrayList = new ArrayList<N05740_c>(list);
        int n2 = 10;
        int n3 = -1;
        int n4 = -1;
        N05738_a n05738_a = N05738_a.UP;
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 7; ++j) {
                if (characterArray2[i][j] == null || characterArray2[i][j].charValue() != 'X' || !this.a(characterArray2, i, j)) continue;
                for (N05738_a n05738_a2 : N05738_a.values()) {
                    int n5;
                    if (!this.a(characterArray2, i, j, n05738_a2) || (n5 = this.a(this.b(characterArray, i, j, n05738_a2), n + 1, this.a(arrayList, new N05740_c(i, j, n05738_a2)))) >= n2) continue;
                    n2 = n5;
                    n3 = i;
                    n4 = j;
                    n05738_a = n05738_a2;
                }
            }
        }
        if (n3 != -1) {
            arrayList.add(0, new N05740_c(n3, n4, n05738_a));
        }
        if (n2 < this.bUs) {
            this.bUs = n2;
            arrayList.add((N05740_c)arrayList.remove(0));
            this.bUt = new ArrayList<N05740_c>(arrayList);
        }
        return n2;
    }

    private List<N05740_c> a(List<N05740_c> list, N05740_c n05740_c) {
        ArrayList<N05740_c> arrayList = new ArrayList<N05740_c>(list);
        arrayList.add(n05740_c);
        return arrayList;
    }

    private boolean a(Character[][] characterArray, int n, int n2, N05738_a n05738_a) {
        switch (n05738_a) {
            case UP: {
                if (n <= 0 || n >= 5 || characterArray[n - 1][n2] != null && characterArray[n - 1][n2].charValue() == 'X' || characterArray[n + 1][n2] == null || characterArray[n + 1][n2].charValue() != 'O') break;
                return true;
            }
            case DOWN: {
                if (n <= 0 || n >= 5 || characterArray[n - 1][n2] == null || characterArray[n - 1][n2].charValue() != 'O' || characterArray[n + 1][n2] != null && characterArray[n + 1][n2].charValue() == 'X') break;
                return true;
            }
            case LEFT: {
                if (n2 <= 0 || n2 >= 6 || characterArray[n][n2 - 1] != null && characterArray[n][n2 - 1].charValue() == 'X' || characterArray[n][n2 + 1] == null || characterArray[n][n2 + 1].charValue() != 'O') break;
                return true;
            }
            case RIGHT: {
                if (n2 <= 0 || n2 >= 6 || characterArray[n][n2 - 1] == null || characterArray[n][n2 - 1].charValue() != 'O' || characterArray[n][n2 + 1] != null && characterArray[n][n2 + 1].charValue() == 'X') break;
                return true;
            }
        }
        return false;
    }

    private Character[][] b(Character[][] characterArray, int n, int n2, N05738_a n05738_a) {
        Character[][] characterArray2 = C07003_bj.a(Character.class, characterArray, characterArray.length, characterArray[0].length);
        switch (n05738_a) {
            case UP: {
                characterArray2[n - 1][n2] = Character.valueOf('X');
                break;
            }
            case DOWN: {
                characterArray2[n + 1][n2] = Character.valueOf('X');
                break;
            }
            case LEFT: {
                characterArray2[n][n2 - 1] = Character.valueOf('X');
                break;
            }
            case RIGHT: {
                characterArray2[n][n2 + 1] = Character.valueOf('X');
            }
        }
        characterArray2[n][n2] = null;
        return characterArray2;
    }

    private boolean a(Character[][] characterArray, int n, int n2) {
        return n > 0 && characterArray[n - 1][n2] != null && characterArray[n - 1][n2].charValue() == 'O' || n < 5 && characterArray[n + 1][n2] != null && characterArray[n + 1][n2].charValue() == 'O' || n2 > 0 && characterArray[n][n2 - 1] != null && characterArray[n][n2 - 1].charValue() == 'O' || n2 < 6 && characterArray[n][n2 + 1] != null && characterArray[n][n2 + 1].charValue() == 'O';
    }

    private Character[][] b(Character[][] characterArray, int n, int n2) {
        if (n < 0 || n > 5 || n2 < 0 || n2 > 6) {
            return characterArray;
        }
        if (characterArray[n][n2] == null) {
            characterArray[n][n2] = Character.valueOf('O');
            this.b(characterArray, n - 1, n2);
            this.b(characterArray, n + 1, n2);
            this.b(characterArray, n, n2 - 1);
            this.b(characterArray, n, n2 + 1);
            return characterArray;
        }
        return characterArray;
    }

    private Character[][] a(Character[][] characterArray) {
        Character[][] characterArray2 = C07003_bj.a(Character.class, characterArray, characterArray.length, characterArray[0].length);
        for (int i = 0; i < characterArray[0].length; ++i) {
            if (characterArray2[5][i] != null) continue;
            characterArray2 = this.b(characterArray2, 5, i);
        }
        return characterArray2;
    }

    private boolean b(Character[][] characterArray) {
        Character[][] characterArray2 = this.a(C07003_bj.a(Character.class, characterArray, characterArray.length, characterArray[0].length));
        for (int i = 0; i < characterArray[0].length; ++i) {
            if (characterArray2[0][i] == null || characterArray2[0][i].charValue() != 'O') continue;
            return true;
        }
        return false;
    }

    public void C(C02554_Xl c02554_Xl) {
        C04205_alI c04205_alI;
        C04246_alx c04246_alx;
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        boolean bl = false;
        if (C04083_ait.bhE.aJB().isPresent() && (c04246_alx = C04083_ait.bhE.aJB().get()).aKW() != null && (c04205_alI = c04246_alx.aKW().aLl()) != null && (Objects.equals(c04205_alI.aLM(), "Boulder") || Objects.equals(c04205_alI.aLM(), "Boxes-Room"))) {
            bl = true;
        }
        if (bl && c02554_Xl != null && c02599_Yd.k(c02554_Xl) != null && (this.bUv || c02599_Yd.k(c02554_Xl).alX().akE().a(bKA))) {
            ++this.currentIndex;
        }
    }

    @C02744_aBO
    private class N05739_b {
        public N05740_c[] pathElements;
        public int[][] pattern = null;

        public N05739_b(N05740_c[] n05740_cArray, int[][] nArray) {
            this.pathElements = n05740_cArray;
            this.pattern = nArray;
        }
    }

    @C02744_aBO
    private class N05740_c {
        public final int row;
        public final int column;
        public final N05738_a direction;

        public N05740_c(int n, int n2, N05738_a n05738_a) {
            this.row = n;
            this.column = n2;
            this.direction = n05738_a;
        }
    }

    private static enum N05738_a {
        UP,
        DOWN,
        LEFT,
        RIGHT;

    }
}

