/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.List;
import java.util.UUID;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02795_aCM;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01888_LH {
    private static final Logger LOGGER = LogManager.getLogger(C01888_LH.class);
    private static final boolean asy = C05125_db.getInstance().fr().is1_17AndUp();
    private static float[] asz;
    private static int asA;
    private static UUID asB;
    private static float asC;
    private static boolean asD;

    public static void bC(float f2) {
        asC = f2;
        asD = true;
    }

    public static void Mo() {
        asC = 1.0f;
        asD = false;
    }

    public static int a(float[] fArray, int n, float f2, float f3, float f4, float f5, float f6, C02795_aCM c02795_aCM) {
        asz = fArray;
        asA = n;
        C01888_LH.a(f2, f3, f4, f5, f6, c02795_aCM);
        asz = null;
        return asA;
    }

    public static void a(UUID uUID, int n, int n2, int n3, int n4) {
        List<C02804_aCV> list;
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().awQ()) {
            return;
        }
        if (uUID == null) {
            uUID = asB;
        }
        if ((list = C05125_db.getInstance().eY().a(uUID, C03374_aNI.INSIDER_NAMETAG_BORDER)) == null || list.size() == 0) {
            return;
        }
        C02804_aCV c02804_aCV = list.get(0);
        if (c02804_aCV != null && c02804_aCV.isActive()) {
            C05125_db.iW.dg(7425);
            C01888_LH.a(n, n2, n3, n4, list.get(0).brA());
            C05125_db.iW.dg(7424);
        }
    }

    public static void a(int n, int n2, int n3, int n4, C02795_aCM c02795_aCM) {
        if (c02795_aCM == null) {
            return;
        }
        c02795_aCM.hK((n2 + n4 - n - n3) * 2);
        C05125_db.iW.aeo();
        if (c02795_aCM.bqP() == C02795_aCM.N03722_a.GRADIENT) {
            C05125_db.iW.dg(7425);
        }
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, asy ? C02496_Wg.N03373_a.POSITION_COLOR_FOG : C02496_Wg.N03373_a.POSITION_COLOR);
        C01888_LH.a((float)n, (float)n2, (float)n3, (float)n4, 1.0f, c02795_aCM);
        c02496_Wg.RI();
        if (c02795_aCM.bqP() == C02795_aCM.N03722_a.GRADIENT) {
            C05125_db.iW.dg(7424);
        }
    }

    private static void a(float f2, float f3, float f4, float f5, float f6, C02795_aCM c02795_aCM) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().awQ()) {
            return;
        }
        N02691_b n02691_b = new N02691_b(c02795_aCM);
        if (c02795_aCM.bqP() != C02795_aCM.N03722_a.MOD_COLOR) {
            int n = c02795_aCM.bqK();
            float f7 = c02795_aCM.bqL();
            if (c02795_aCM.bqS() == C02795_aCM.N03723_b.DIAGONAL) {
                n02691_b.bC(n);
                n02691_b.asH = f7;
                C01888_LH.a(f2 - 1.0f, f4 - 1.0f, f3 - f2 + 1.0f, f6, N02690_a.RIGHT, n02691_b);
                C01888_LH.a(f3 + 0.0f, f4 - 1.0f, f5 - f4 + 1.0f, f6, N02690_a.DOWN, n02691_b);
                n02691_b.bC(n);
                n02691_b.asH = f7;
                C01888_LH.a(f2 - 1.0f, f4 + 0.0f, f5 - f4 + 1.0f, f6, N02690_a.DOWN, n02691_b);
                C01888_LH.a(f2 + 0.0f, f5 + 0.0f, f3 - f2 + 1.0f, f6, N02690_a.RIGHT, n02691_b);
            } else {
                n02691_b.bC(n);
                n02691_b.asH = f7;
                C01888_LH.a(f2 - 1.0f, f4 - 1.0f, f3 - f2 + 1.0f, f6, N02690_a.RIGHT, n02691_b);
                C01888_LH.a(f3 + 0.0f, f4 - 1.0f, f5 - f4 + 1.0f, f6, N02690_a.DOWN, n02691_b);
                C01888_LH.a(f3 + 1.0f, f5 + 0.0f, f3 - f2 + 1.0f, f6, N02690_a.LEFT, n02691_b);
                C01888_LH.a(f2 - 1.0f, f5 + 1.0f, f5 - f4 + 1.0f, f6, N02690_a.UP, n02691_b);
            }
        } else {
            C02797_aCO c02797_aCO = n02691_b.getColor();
            C01888_LH.a(f2 - 1.0f, f4 - 1.0f, f3 + 0.0f, f4 - 1.0f, f6, N02690_a.UP, c02797_aCO, c02797_aCO);
            C01888_LH.a(f2 + 0.0f, f5 + 0.0f, f3 + 1.0f, f5 + 0.0f, f6, N02690_a.UP, c02797_aCO, c02797_aCO);
            C01888_LH.a(f2 - 1.0f, f4 + 0.0f, f2 - 1.0f, f5 + 1.0f, f6, N02690_a.UP, c02797_aCO, c02797_aCO);
            C01888_LH.a(f3 + 0.0f, f4 - 1.0f, f3 + 0.0f, f5 + 0.0f, f6, N02690_a.UP, c02797_aCO, c02797_aCO);
        }
    }

    private static void a(float f2, float f3, float f4, float f5, N02690_a n02690_a, N02691_b n02691_b) {
        float f6 = f2;
        float f7 = f3;
        float f8 = n02691_b.asF.bqQ();
        boolean bl = true;
        while (bl) {
            if (n02691_b.asH <= 0.0f) {
                n02691_b.asH = f8;
                n02691_b.Mr();
            }
            float f9 = f6 + (float)n02690_a.dx * n02691_b.asH;
            float f10 = f7 + (float)n02690_a.dy * n02691_b.asH;
            f4 -= n02691_b.asH;
            n02691_b.asH = f8;
            if (f4 < 0.0f) {
                n02691_b.asH = -f4;
                f9 += (float)n02690_a.dx * f4;
                f10 += (float)n02690_a.dy * f4;
                bl = false;
            }
            C02797_aCO c02797_aCO = n02691_b.asF.bqP() == C02795_aCM.N03722_a.GRADIENT ? n02691_b.Mq() : n02691_b.getColor();
            C01888_LH.a(f6, f7, f9, f10, f5, n02690_a, n02691_b.getColor(), c02797_aCO);
            if (bl) {
                n02691_b.Mr();
            }
            f6 = f9;
            f7 = f10;
        }
        if (n02691_b.asF.bqP() == C02795_aCM.N03722_a.GRADIENT) {
            n02691_b.Mr();
        }
    }

    private static void a(float f2, float f3, float f4, float f5, float f6, N02690_a n02690_a, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        C02797_aCO c02797_aCO3;
        C02797_aCO c02797_aCO4;
        C02797_aCO c02797_aCO5;
        C02797_aCO c02797_aCO6;
        float f7;
        if (f4 < f2) {
            f7 = f2;
            f2 = f4;
            f4 = f7;
        }
        if (f5 < f3) {
            f7 = f3;
            f3 = f5;
            f5 = f7;
        }
        if (f2 == f4) {
            f4 += 1.0f;
        } else {
            f5 += 1.0f;
        }
        f7 = f2 * f6;
        float f8 = f3 * f6;
        float f9 = f4 * f6;
        float f10 = f5 * f6;
        switch (n02690_a) {
            case RIGHT: {
                c02797_aCO5 = c02797_aCO6 = c02797_aCO2;
                c02797_aCO3 = c02797_aCO4 = c02797_aCO;
                break;
            }
            case DOWN: {
                c02797_aCO5 = c02797_aCO3 = c02797_aCO2;
                c02797_aCO6 = c02797_aCO4 = c02797_aCO;
                break;
            }
            case LEFT: {
                c02797_aCO3 = c02797_aCO4 = c02797_aCO2;
                c02797_aCO5 = c02797_aCO6 = c02797_aCO;
                break;
            }
            default: {
                c02797_aCO6 = c02797_aCO4 = c02797_aCO2;
                c02797_aCO5 = c02797_aCO3 = c02797_aCO;
            }
        }
        int n = 0;
        n = C01888_LH.a(n, f7, f8, c02797_aCO5.Z(f2, f3));
        n = C01888_LH.a(n, f7, f10, c02797_aCO6.Z(f2, f5));
        n = C01888_LH.a(n, f9, f10, c02797_aCO4.Z(f4, f5));
        n = C01888_LH.a(n, f9, f8, c02797_aCO3.Z(f4, f3));
        ++asA;
    }

    private static int a(int n, float f2, float f3, int n2) {
        float f4 = (float)C06910_W.getRed(n2) / 255.0f;
        float f5 = (float)C06910_W.getGreen(n2) / 255.0f;
        float f6 = (float)C06910_W.getBlue(n2) / 255.0f;
        float f7 = (float)C06910_W.getAlpha(n2) / 255.0f;
        if (asD) {
            f7 = asC;
        }
        return C01888_LH.a(n, f2, f3, f4, f5, f6, f7);
    }

    private static int a(int n, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (asz != null) {
            try {
                C01888_LH.asz[n++ + C01888_LH.asA * 28] = f2;
                C01888_LH.asz[n++ + C01888_LH.asA * 28] = f3;
                C01888_LH.asz[n++ + C01888_LH.asA * 28] = 0.0f;
                C01888_LH.asz[n++ + C01888_LH.asA * 28] = 0.0f;
                C01888_LH.asz[n++ + C01888_LH.asA * 28] = -0.5f;
                C01888_LH.asz[n++ + C01888_LH.asA * 28] = -0.5f;
                int n2 = (int)(f4 * 255.0f);
                int n3 = (int)(f5 * 255.0f);
                int n4 = (int)(f6 * 255.0f);
                int n5 = (int)(f7 * 255.0f);
                int n6 = n5 << 24 | n4 << 16 | n3 << 8 | n2;
                C01888_LH.asz[n++ + C01888_LH.asA * 28] = Float.intBitsToFloat(n6);
            }
            catch (Exception exception) {
                LOGGER.error("Nametag border index out of bounds: " + (n++ + asA * 40) + "/" + asz.length);
            }
        } else {
            C05125_db.ja.A(f2, f3, 0.0).B(f4, f5, f6, f7).endVertex();
        }
        return n;
    }

    public static void f(UUID uUID) {
        asB = uUID;
    }

    public static boolean g(UUID uUID) {
        if (uUID == null) {
            return false;
        }
        List<C02804_aCV> list = C05125_db.getInstance().eY().a(uUID, C03374_aNI.INSIDER_NAMETAG_BORDER);
        return list != null && !list.isEmpty();
    }

    public static UUID Mp() {
        return asB;
    }

    private static class N02691_b {
        public final C02795_aCM asF;
        private int currentIndex;
        private int asG;
        public float asH;

        public N02691_b(C02795_aCM c02795_aCM) {
            this.asF = c02795_aCM;
        }

        public C02797_aCO getColor() {
            return this.asF.bqR().get(this.currentIndex);
        }

        public C02797_aCO Mq() {
            return this.asF.bqR().get(this.asG);
        }

        public void bC(int n) {
            int n2 = this.asF.bqR().size();
            this.currentIndex = n;
            this.asG = (n2 + n - 1) % n2;
        }

        public void Mr() {
            this.asG = this.currentIndex;
            this.currentIndex = (this.currentIndex + 1) % this.asF.bqR().size();
        }
    }

    private static enum N02690_a {
        UP(0, -1),
        DOWN(0, 1),
        LEFT(-1, 0),
        RIGHT(1, 0);

        public final int dx;
        public final int dy;

        private N02690_a(int n2, int n3) {
            this.dx = n2;
            this.dy = n3;
        }
    }
}

