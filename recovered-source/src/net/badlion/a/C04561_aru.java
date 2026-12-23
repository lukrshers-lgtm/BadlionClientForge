/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04571_asD;
import net.badlion.a.C05125_db;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05227_fX;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C04561_aru
extends C04054_aiQ {
    private static final boolean DEBUG = false;
    private static final Vector3ic bTb = new Vector3i(-112, 72, -11);
    public static final int SIZE = 7;
    private static final C02797_aCO bDg = new C02797_aCO(-65536);
    private static final C02797_aCO bTc = new C02797_aCO(-1426128896);
    private static final C02797_aCO bTd = new C02797_aCO(-1442775296);
    private transient boolean bTe = false;
    private transient N05786_d bTf;
    private transient N05786_d[] bTg;
    private transient N05784_b[] bTh;
    private final transient C04571_asD<C02367_UJ> bTi = new C04571_asD(1);
    private transient List<N05783_a> bTj;
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);
    @C04045_aiH
    private final transient C04170_aka.N05315_a bTk = new C04170_aka.N05315_a().aHX().hq("[NPC] Carnival Pirateman: Good luck, matey!").a((c04171_akb, matcher) -> {
        this.bTe = true;
        this.bTg = new N05786_d[49];
        this.bTj = new ArrayList<N05783_a>();
        this.aRa();
    });
    @C04045_aiH
    private final transient C04170_aka.N05315_a bTl = new C04170_aka.N05315_a().aHX().hq("                               Fruit Digging").a((c04171_akb, matcher) -> this.e((C05227_fX)null));
    @C04045_aiH
    private final transient C04170_aka.N05315_a bTm = new C04170_aka.N05315_a().aHX().b(Pattern.compile("MINES! There are (?<bombCount>\\d+) bombs hidden nearby.")).a((c04171_akb, matcher) -> {
        if (this.bTf == null) {
            return;
        }
        try {
            int n = Integer.parseInt(matcher.group("bombCount"));
            this.bTf.gI(n);
            this.aRa();
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    });
    @C04045_aiH
    private final transient C04170_aka.N05315_a bTn = new C04170_aka.N05315_a().aHX().b(Pattern.compile("TREASURE! There are no fruits nearby!")).a((c04171_akb, matcher) -> {
        if (this.bTf == null) {
            return;
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                N05786_d n05786_d = this.bA(i + this.bTf.x - 1, j + this.bTf.z - 1);
                if (n05786_d == null) continue;
                n05786_d.bTv = N05783_a.NOTHING;
            }
        }
    });
    @C04045_aiH
    private final transient C04170_aka.N05315_a bTo = new C04170_aka.N05315_a().aHX().b(Pattern.compile("TREASURE! There is an? (?<fruitName>\\w+) nearby.")).a((c04171_akb, matcher) -> {
        if (this.bTf == null) {
            return;
        }
        try {
            N05783_a n05783_a = N05783_a.valueOf(matcher.group("fruitName").toUpperCase());
            this.bTf.a(n05783_a);
            this.aRa();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
    });

    public C04561_aru() {
        super(C04053_aiP.EVENTS_OTHER);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Carnival Fruit Digging (Minesweeper) Helpers", new Object[0]), this.enabled);
    }

    @C04045_aiH
    private void e(C05227_fX c05227_fX) {
        if (!this.bTe) {
            return;
        }
        this.bTe = false;
        this.bTf = null;
        this.bTg = null;
        this.bTh = null;
        this.bTi.clear();
        this.bTj = null;
    }

    @C04045_aiH
    private void d(C05172_eV c05172_eV) {
        if (!this.bTe) {
            return;
        }
        if (c05172_eV.kw().Xa()) {
            this.bTi.add(c05172_eV.kw());
        }
    }

    /*
     * WARNING - void declaration
     */
    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        Object object;
        Object object2;
        Object object3;
        C02382_UY object42;
        if (!this.bTe) {
            return;
        }
        if (this.bTf != null && ((object42 = (C02382_UY)(object3 = C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(bTb.x() + this.bTf.x, bTb.y(), bTb.z() + this.bTf.z))).alX().alV().orElse(null)) == C02382_UY.SANDSTONE || object42 == C02382_UY.SANDSTONE_STAIRS)) {
            this.bTf.aZn();
            this.aRa();
        }
        for (Pair<C02554_Xl, Integer> pair : C05125_db.minecraft.getRenderManager().acB()) {
            object2 = C05125_db.minecraft.kA().k(pair.getA());
            object = object2.alX().alV().orElse(null);
            if (pair.getB() < 3 || object != C02382_UY.SAND) continue;
            this.F(pair.getA()).ifPresent(n05786_d -> {
                this.bTf = n05786_d;
            });
        }
        for (int i = 0; i < 7; ++i) {
            void var3_9;
            boolean bl = false;
            while (var3_9 < 7) {
                C02382_UY c02382_UY;
                object2 = this.bA(i, (int)var3_9);
                if (!(((N05786_d)object2).isBroken() || (c02382_UY = (C02382_UY)(object = C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(bTb.x() + ((N05786_d)object2).x, bTb.y(), bTb.z() + ((N05786_d)object2).z))).alX().alV().orElse(null)) != C02382_UY.SANDSTONE && c02382_UY != C02382_UY.SANDSTONE_STAIRS)) {
                    ((N05786_d)object2).aZn();
                    this.aRa();
                }
                ++var3_9;
            }
        }
        for (C02367_UJ c02367_UJ : this.bTi.bbg()) {
            if (c02367_UJ.Xc().isEmpty()) continue;
            C04569_asB.ah(c02367_UJ.Xc()).ifPresent(string -> {
                N05783_a n05783_a = N05783_a.fromSkinUrl(string);
                if (n05783_a != null) {
                    this.a(n05783_a, c02367_UJ);
                }
            });
        }
    }

    private void a(N05783_a n05783_a, C02367_UJ c02367_UJ) {
        if (n05783_a == N05783_a.BOMB) {
            for (int i = 0; i < 3; ++i) {
                for (int j = 0; j < 3; ++j) {
                    this.F(C05125_db.minecraft.Vs().T((int)c02367_UJ.lO() + i - 2, (int)c02367_UJ.lP() - 1, (int)c02367_UJ.lQ() + j - 2)).ifPresent(n05786_d -> {
                        if (((N05786_d)n05786_d).bTs == N05785_c.BOMBS) {
                            ((N05786_d)n05786_d).bTt--;
                        }
                    });
                }
            }
            this.aRa();
            return;
        }
        C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T((int)c02367_UJ.lO() - 1, (int)c02367_UJ.lP() - 1, (int)c02367_UJ.lQ() - 1);
        C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
        C02382_UY c02382_UY = c02541_XY.alX().alV().orElse(null);
        if (c02382_UY == C02382_UY.SANDSTONE || c02382_UY == C02382_UY.SANDSTONE_STAIRS) {
            this.bTj.add(n05783_a);
            this.F(c02554_Xl).ifPresent(n05786_d -> {
                for (int i = 0; i < 3; ++i) {
                    for (int j = 0; j < 3; ++j) {
                        N05786_d n05786_d2 = this.bA(i + ((N05786_d)n05786_d).x - 1, j + ((N05786_d)n05786_d).z - 1);
                        if (n05786_d2 == null || n05786_d2.bTu != n05783_a) continue;
                        n05786_d2.bTu = null;
                        n05786_d2.bTs = null;
                    }
                }
            });
        } else if (this.bTf != null) {
            this.F(c02554_Xl).ifPresent(n05786_d -> n05786_d.c(n05783_a, this.bTf));
        }
        this.aRa();
    }

    private void aRa() {
        this.bTh = C04561_aru.a(this.bTg);
    }

    @C04045_aiH
    private void d(C05228_fY c05228_fY) {
        N05786_d n05786_d;
        int n;
        int n2;
        if (!this.bTe) {
            return;
        }
        for (n2 = 0; n2 < 7; ++n2) {
            for (n = 0; n < 7; ++n) {
                n05786_d = this.bA(n2, n);
                if (n05786_d.isBroken()) continue;
                int n3 = C04561_aru.ap(n2, n);
                C02797_aCO c02797_aCO = null;
                switch (this.bTh[n3]) {
                    case BOMB: {
                        c02797_aCO = bTc;
                        break;
                    }
                    case SAFE: {
                        c02797_aCO = bTd;
                    }
                }
                if (n05786_d.bTv == N05783_a.NOTHING) {
                    c02797_aCO = bTc;
                }
                if (c02797_aCO != null) {
                    C07034_ci.a((double)(n2 + bTb.x()) + 0.01, (double)(bTb.y() + 1), (double)(n + bTb.z()) + 0.01, 0.98, 0.0, 0.98, c02797_aCO, true, true, c05228_fY.lY());
                }
                if (n05786_d.bTv == null || n05786_d.bTv == N05783_a.NOTHING) continue;
                for (N05786_d n05786_d2 : n05786_d.bTq) {
                    Vector3d vector3d = new Vector3d((double)(n05786_d2.x + bTb.x()) + 0.5, (double)bTb.y() + 1.05, (double)(n05786_d2.z + bTb.z()) + 0.5);
                    Vector3d vector3d2 = new Vector3d((double)(n2 + bTb.x()) + 0.5, (double)bTb.y() + 1.05, (double)(n + bTb.z()) + 0.5);
                    Vector3d vector3d3 = vector3d2.sub((Vector3dc)vector3d, new Vector3d()).normalize(0.3);
                    vector3d2.sub((Vector3dc)vector3d3);
                    C07034_ci.a((Vector3dc)vector3d, (Vector3dc)vector3d2, bDg, 2.0f, false, true, c05228_fY.lY());
                }
                C07034_ci.a((double)(n2 + bTb.x()) + 0.5, (double)bTb.y() + 1.25, (double)(n + bTb.z()) + 0.5, (Object)((Object)C02489_WZ.GREEN) + n05786_d.bTv.getName() + (Object)((Object)C02489_WZ.GRAY) + " (" + (Object)((Object)C02489_WZ.AQUA) + n05786_d.bTv.getPoints(this.bTj) + (Object)((Object)C02489_WZ.GRAY) + ")", false, true, false, false, 0.75f, c05228_fY.lY());
            }
        }
        for (n2 = 0; n2 < 7; ++n2) {
            for (n = 0; n < 7; ++n) {
                n05786_d = this.bA(n2, n);
                if (!n05786_d.isBroken() || n05786_d.bTs != N05785_c.BEST || n05786_d.bTu == null) continue;
                C07034_ci.a((double)(n2 + bTb.x()) + 0.5, (double)bTb.y() + 1.35, (double)(n + bTb.z()) + 0.5, (Object)((Object)C02489_WZ.GRAY) + "Near:", false, true, false, false, 0.6f, c05228_fY.lY());
                C07034_ci.a((double)(n2 + bTb.x()) + 0.5, (double)bTb.y() + 1.15, (double)(n + bTb.z()) + 0.5, (Object)((Object)C02489_WZ.GREEN) + n05786_d.bTu.getName() + (Object)((Object)C02489_WZ.GRAY) + " (" + (Object)((Object)C02489_WZ.AQUA) + n05786_d.bTu.getPoints(this.bTj) + (Object)((Object)C02489_WZ.GRAY) + ")", false, true, false, false, 0.75f, c05228_fY.lY());
            }
        }
    }

    @Override
    public boolean isEnabled() {
        return this.enabled.isTrue() && super.isEnabled();
    }

    private Optional<N05786_d> F(C02554_Xl c02554_Xl) {
        if (c02554_Xl.getY() != bTb.y()) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.bA(c02554_Xl.getX() - bTb.x(), c02554_Xl.getZ() - bTb.z()));
    }

    private static N05786_d a(int n, int n2, N05786_d[] n05786_dArray) {
        int n3 = C04561_aru.ap(n, n2);
        if (n3 == -1) {
            return null;
        }
        N05786_d n05786_d = n05786_dArray[n3];
        if (n05786_d == null) {
            n05786_dArray[n3] = n05786_d = new N05786_d(n, n2);
        }
        return n05786_d;
    }

    private N05786_d bA(int n, int n2) {
        return C04561_aru.a(n, n2, this.bTg);
    }

    public static N05784_b[] a(N05786_d[] n05786_dArray) {
        boolean bl;
        N05784_b[] n05784_bArray = C04561_aru.b(n05786_dArray);
        N05784_b[] n05784_bArray2 = Arrays.copyOf(n05784_bArray, n05784_bArray.length);
        C04561_aru.a(n05784_bArray, n05786_dArray, "START");
        C04561_aru.a(n05784_bArray, n05786_dArray);
        do {
            bl = false;
            C04561_aru.c(n05784_bArray, n05786_dArray);
            C04561_aru.a(n05784_bArray, n05786_dArray, "After smart solve");
            for (int i = 0; i < n05784_bArray.length; ++i) {
                if (n05784_bArray2[i] != n05784_bArray[i]) {
                    bl = true;
                }
                n05784_bArray2[i] = n05784_bArray[i];
            }
        } while (bl);
        return n05784_bArray;
    }

    private static N05784_b[] b(N05786_d[] n05786_dArray) {
        N05784_b[] n05784_bArray = new N05784_b[49];
        for (int i = 0; i < 7; ++i) {
            block1: for (int j = 0; j < 7; ++j) {
                N05786_d n05786_d = C04561_aru.a(i, j, n05786_dArray);
                int n = C04561_aru.ap(i, j);
                if (n05786_d.isBroken()) {
                    n05784_bArray[n] = N05784_b.SAFE;
                    continue;
                }
                boolean bl = false;
                for (int k = 0; k < 3; ++k) {
                    for (int i2 = 0; i2 < 3; ++i2) {
                        N05786_d n05786_d2 = C04561_aru.a(i + k - 1, j + i2 - 1, n05786_dArray);
                        if (n05786_d2 == null || !n05786_d2.isBroken() || n05786_d2.bTs != N05785_c.BOMBS) continue;
                        bl = true;
                        if (n05786_d2.bTt != 0) continue;
                        n05784_bArray[n] = N05784_b.SAFE;
                        continue block1;
                    }
                }
                n05784_bArray[n] = bl ? N05784_b.RANDOM : N05784_b.NO_INFO;
            }
        }
        return n05784_bArray;
    }

    private static void a(N05784_b[] n05784_bArray, N05786_d[] n05786_dArray) {
        boolean bl;
        N05784_b[] n05784_bArray2 = Arrays.copyOf(n05784_bArray, n05784_bArray.length);
        do {
            C04561_aru.b(n05784_bArray, n05786_dArray);
            C04561_aru.a(n05784_bArray, n05786_dArray, "AFTER BASIC SOLVE");
            bl = false;
            for (int i = 0; i < n05784_bArray.length; ++i) {
                if (n05784_bArray2[i] != n05784_bArray[i]) {
                    bl = true;
                }
                n05784_bArray2[i] = n05784_bArray[i];
            }
        } while (bl);
    }

    private static void a(N05784_b[] n05784_bArray, N05786_d[] n05786_dArray, String string) {
    }

    private static void b(N05784_b[] n05784_bArray, N05786_d[] n05786_dArray) {
        for (int i = 0; i < 7; ++i) {
            for (int j = 0; j < 7; ++j) {
                int n;
                int n2;
                N05786_d n05786_d = C04561_aru.a(i, j, n05786_dArray);
                int n3 = C04561_aru.ap(i, j);
                if (!n05786_d.isBroken() || n05786_d.bTs != N05785_c.BOMBS) continue;
                int n4 = 0;
                int n5 = 0;
                int n6 = 0;
                for (int k = 0; k < 3; ++k) {
                    for (n2 = 0; n2 < 3; ++n2) {
                        n = C04561_aru.ap(i + k - 1, j + n2 - 1);
                        if (n == -1 || n == n3) continue;
                        ++n4;
                        if (n05784_bArray[n] == N05784_b.BOMB) {
                            ++n5;
                            continue;
                        }
                        if (n05784_bArray[n] != N05784_b.SAFE) continue;
                        ++n6;
                    }
                }
                N05784_b n05784_b = null;
                if (n05786_d.bTt == n5) {
                    n05784_b = N05784_b.SAFE;
                } else if (n05786_d.bTt == n4 - n6) {
                    n05784_b = N05784_b.BOMB;
                }
                if (n05784_b == null) continue;
                for (n2 = 0; n2 < 3; ++n2) {
                    for (n = 0; n < 3; ++n) {
                        int n7 = C04561_aru.ap(i + n2 - 1, j + n - 1);
                        if (n7 == -1 || n05784_bArray[n7] != N05784_b.RANDOM) continue;
                        n05784_bArray[n7] = n05784_b;
                    }
                }
            }
        }
    }

    private static void c(N05784_b[] n05784_bArray, N05786_d[] n05786_dArray) {
        for (int i = 0; i < 7; ++i) {
            for (int j = 0; j < 7; ++j) {
                int n;
                N05784_b n05784_b;
                N05786_d n05786_d = C04561_aru.a(i, j, n05786_dArray);
                if (n05786_d.isBroken() || (n05784_b = n05784_bArray[n = C04561_aru.ap(i, j)]) != N05784_b.RANDOM) continue;
                N05784_b[] n05784_bArray2 = Arrays.copyOf(n05784_bArray, n05784_bArray.length);
                n05784_bArray2[n] = N05784_b.BOMB;
                C04561_aru.a(n05784_bArray2, n05786_dArray, "Trying smart solve on following board");
                C04561_aru.a(n05784_bArray2, n05786_dArray);
                if (!C04561_aru.d(n05784_bArray2, n05786_dArray)) continue;
                n05784_bArray[n] = N05784_b.SAFE;
                C04561_aru.a(n05784_bArray, n05786_dArray);
                return;
            }
        }
    }

    private static boolean d(N05784_b[] n05784_bArray, N05786_d[] n05786_dArray) {
        for (int i = 0; i < 7; ++i) {
            for (int j = 0; j < 7; ++j) {
                N05786_d n05786_d = C04561_aru.a(i, j, n05786_dArray);
                if (!n05786_d.isBroken() || n05786_d.bTs != N05785_c.BOMBS) continue;
                int n = 0;
                int n2 = 0;
                for (int k = 0; k < 3; ++k) {
                    for (int i2 = 0; i2 < 3; ++i2) {
                        int n3 = C04561_aru.ap(i + k - 1, j + i2 - 1);
                        if (n3 == -1) continue;
                        if (n05784_bArray[n3] == N05784_b.BOMB) {
                            ++n;
                            ++n2;
                            continue;
                        }
                        if (n05784_bArray[n3] != N05784_b.RANDOM) continue;
                        ++n2;
                    }
                }
                if (n05786_d.bTt <= n2 && n05786_d.bTt >= n) continue;
                return true;
            }
        }
        return false;
    }

    public static int ap(int n, int n2) {
        if (n >= 7 || n2 >= 7 || n < 0 || n2 < 0) {
            return -1;
        }
        return n + n2 * 7;
    }

    public static enum N05783_a {
        MANGO("Mango", 300, "f363a62126a35537f8189343a22660de75e810c6ac004a7d3da65f1c040a839"),
        APPLE("Apple", 100, "17ea278d6225c447c5943d652798d0bbbd1418434ce8c54c54fdac79994ddd6c"),
        WATERMELON("Watermelon", 100, "efe4ef83baf105e8dee6cf03dfe7407f1911b3b9952c891ae34139560f2931d6"),
        POMEGRANATE("Pomegranate", 200, "40824d18079042d5769f264f44394b95b9b99ce689688cc10c9eec3f882ccc08"),
        COCONUT("Coconut", 200, "10ceb1455b471d016a9f06d25f6e468df9fcf223e2c1e4795b16e84fcca264ee"),
        CHERRY("Cherry", 200, "c92b099a62cd2fbf8ada09dec145c75d7fda4dc57b968bea3a8fa11e37aa48b2"),
        DURIAN("Durian", 800, "ac268d36c2c6047ffeec00124096376b56dbb4d756a55329363a1b27fcd659cd"),
        DRAGONFRUIT("Dragonfruit", 1200, "3cc761bcb0579763d9b8ab6b7b96fa77eb6d9605a804d838fec39e7b25f95591"),
        BOMB("Bomb", 0, "a76a2811d1e176a07b6d0a657b910f134896ce30850f6e80c7c83732d85381ea"),
        RUM("Rum", 0, "407b275d28b927b1bf7f6dd9f45fbdad2af8571c54c8f027d1bff6956fbf3c16"),
        NOTHING("", 0, null);

        private final String name;
        private final int basePoints;
        private final String skinId;

        private N05783_a(String string2, int n2, String string3) {
            this.name = string2;
            this.basePoints = n2;
            this.skinId = string3;
        }

        public static N05783_a fromSkinUrl(String string) {
            for (N05783_a n05783_a : N05783_a.values()) {
                if (n05783_a.skinId == null || !string.endsWith("/" + n05783_a.skinId)) continue;
                return n05783_a;
            }
            return null;
        }

        public String getName() {
            return this.name;
        }

        public int getPoints(List<N05783_a> list) {
            if (this == APPLE) {
                return (int)((long)this.basePoints + list.stream().filter(n05783_a -> n05783_a == APPLE).count() * 100L);
            }
            if (this == CHERRY) {
                return list.contains((Object)CHERRY) ? 500 : this.basePoints;
            }
            return this.basePoints;
        }
    }

    public static enum N05784_b {
        NO_INFO,
        BOMB,
        SAFE,
        RANDOM;

    }

    public static enum N05785_c {
        BOMBS,
        BEST;

    }

    public static class N05786_d {
        private final List<N05786_d> bTq = new ArrayList<N05786_d>();
        private final int x;
        private final int z;
        private boolean bTr;
        private N05785_c bTs;
        private int bTt;
        private N05783_a bTu;
        private N05783_a bTv;

        public N05786_d(int n, int n2) {
            this.x = n;
            this.z = n2;
        }

        public void aZn() {
            this.bTr = true;
        }

        public boolean isBroken() {
            return this.bTr;
        }

        public void gI(int n) {
            this.bTs = N05785_c.BOMBS;
            this.bTt = n;
        }

        public void c(N05783_a n05783_a, N05786_d n05786_d) {
            this.bTv = n05783_a;
            this.bTq.add(n05786_d);
        }

        public void a(N05783_a n05783_a) {
            this.bTs = N05785_c.BEST;
            this.bTu = n05783_a;
        }
    }
}

