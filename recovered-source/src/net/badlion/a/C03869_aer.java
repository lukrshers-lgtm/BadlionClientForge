/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Supplier;
import net.badlion.a.C02358_UA;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02567_Xy;
import net.badlion.a.C02603_Yh;
import net.badlion.a.C02604_Yi;
import net.badlion.a.C03793_adU;
import net.badlion.a.C03795_adW;
import net.badlion.a.C03796_adX;
import net.badlion.a.C03797_adY;
import net.badlion.a.C03852_aea;
import net.badlion.a.C03866_aeo;
import net.badlion.a.C03868_aeq;
import net.badlion.a.C03872_aeu;
import net.badlion.a.C03873_aev;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03869_aer {
    private static final Logger LOGGER = LogManager.getLogger(C03869_aer.class);
    private static final Object lock = new Object();
    private static Color aYC;
    private static final Map<C02541_XY, Optional<Color>> aYD;
    private static final Map<C02358_UA, Map<C02541_XY, Optional<Color>>> aYE;
    private static final List<Byte> aYF;
    private static final Color aYG;
    private static final Color aYH;
    public static final int aYI = 382;
    public static final int aYJ = -68;
    private final Supplier<Boolean> aYK;

    public C03869_aer(Supplier<Boolean> supplier) {
        this.aYK = supplier;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<C03852_aea> a(C03796_adX c03796_adX, Executor executor, C03866_aeo c03866_aeo, int n, int n2) {
        C02604_Yi[] c02604_YiArray;
        Semaphore semaphore;
        try {
            semaphore = C03793_adU.aXr;
            if (!semaphore.tryAcquire(n2, TimeUnit.SECONDS)) throw new C03797_adY();
            try {
                c02604_YiArray = this.a(c03796_adX.auW(), executor, c03866_aeo);
            }
            finally {
                semaphore.release();
            }
        }
        catch (InterruptedException interruptedException) {
            throw new C03797_adY();
        }
        if (c02604_YiArray == null) return null;
        if (this.aYK.get().booleanValue()) {
            return null;
        }
        try {
            semaphore = C03793_adU.aXq;
            if (!semaphore.tryAcquire(n2, TimeUnit.SECONDS)) throw new C03797_adY();
            try {
                byte by;
                Object object;
                ArrayList<C03852_aea> arrayList;
                Function<C02554_Xl, C02541_XY> function;
                Function<C02554_Xl, C02604_Yi> function2;
                C03872_aeu c03872_aeu = new C03872_aeu(c02604_YiArray, c03796_adX.auW());
                c03872_aeu.avd();
                boolean[] blArray = new boolean[1847296];
                boolean[] blArray2 = new boolean[1847296];
                C02567_Xy c02567_Xy = C05125_db.minecraft.Vs().U(0, 0, 0);
                int n3 = 382;
                while (true) {
                    if (n3 >= -68) {
                    } else {
                        function2 = c02554_Xl -> {
                            int n = c02554_Xl.getX() & (1 << 4 + C03793_adU.aXh) - 1;
                            int n2 = c02554_Xl.getZ() & (1 << 4 + C03793_adU.aXh) - 1;
                            int n3 = n >> 4 & 3;
                            int n4 = n2 >> 4 & 3;
                            return c02604_YiArray[n3 * 4 + n4];
                        };
                        C02567_Xy c02567_Xy2 = C05125_db.minecraft.Vs().U(0, 0, 0);
                        function = c02554_Xl -> ((C02604_Yi)function2.apply((C02554_Xl)c02554_Xl)).k(c02567_Xy2.N(c02554_Xl.getX() & 0xF, c02554_Xl.getY(), c02554_Xl.getZ() & 0xF));
                        arrayList = new ArrayList<C03852_aea>();
                        object = aYF.iterator();
                        break;
                    }
                    for (int i = 0; i < 64; ++i) {
                        for (int j = 0; j < 64; ++j) {
                            int n4 = i & (1 << 4 + C03793_adU.aXh) - 1;
                            int n5 = C02524_XH.O(n3, -68, 382);
                            by = j & (1 << 4 + C03793_adU.aXh) - 1;
                            int n6 = n4 >> 4 & 3;
                            int n7 = by >> 4 & 3;
                            int n8 = (n5 - -68 << 8 + (C03793_adU.aXh << 1)) + (n4 << 4 + C03793_adU.aXh) + by;
                            C02604_Yi c02604_Yi = c02604_YiArray[n6 * 4 + n7];
                            C02541_XY c02541_XY = c02604_Yi.k(c02567_Xy.N(n4 & 0xF, n5, by & 0xF));
                            blArray[n8] = this.f(c02541_XY);
                            blArray2[n8] = c02541_XY.amF();
                        }
                    }
                    --n3;
                }
                while (object.hasNext()) {
                    by = object.next();
                    if (this.aYK.get().booleanValue()) {
                        List<C03852_aea> list = null;
                        return list;
                    }
                    if (by < n) continue;
                    arrayList.add(this.a(by, function, function2, blArray, blArray2, c03872_aeu, c03796_adX.auW()));
                }
                object = arrayList;
                return object;
            }
            finally {
                semaphore.release();
            }
        }
        catch (InterruptedException interruptedException) {
            throw new C03797_adY();
        }
    }

    private C03852_aea a(byte n, Function<C02554_Xl, C02541_XY> function, Function<C02554_Xl, C02604_Yi> function2, boolean[] blArray, boolean[] blArray2, C03872_aeu c03872_aeu, C03795_adW c03795_adW) {
        C02567_Xy c02567_Xy = C05125_db.minecraft.Vs().U(0, 0, 0);
        C03852_aea c03852_aea = new C03852_aea((byte)n, c03795_adW);
        C03873_aev c03873_aev = new C03873_aev();
        C03873_aev c03873_aev2 = new C03873_aev();
        ArrayList<Color> arrayList = new ArrayList<Color>();
        ArrayList<Color> arrayList2 = new ArrayList<Color>();
        ArrayList<Color> arrayList3 = new ArrayList<Color>();
        ArrayList<Color> arrayList4 = new ArrayList<Color>();
        for (int i = 382; i > -68; i -= n) {
            for (int j = 0; j < 64; j += n) {
                for (int k = 0; k < 64; k += n) {
                    Color color;
                    byte by;
                    byte by2;
                    byte by3;
                    byte by4;
                    byte by5;
                    byte by6;
                    Color color2;
                    int n2;
                    int n3;
                    int n4;
                    Color color3;
                    int n5;
                    boolean bl = false;
                    boolean bl2 = false;
                    boolean bl3 = false;
                    boolean bl4 = false;
                    boolean bl5 = false;
                    boolean bl6 = false;
                    if (n == 1) {
                        Object object;
                        n5 = this.u(j, i, k);
                        if (!blArray[n5]) {
                            if (!blArray2[n5]) continue;
                            c02567_Xy.N(j, i, k);
                            object = function2.apply(c02567_Xy);
                            int n6 = this.a((C02604_Yi)object, c02567_Xy);
                            c03852_aea.a(j + c03795_adW.auP(), i, k + c03795_adW.auQ(), n6, n6, n6, c03872_aeu.Z(j, i + 1, k), c03872_aeu.Z(j, i - 1, k), c03872_aeu.Z(j, i, k - 1), c03872_aeu.Z(j, i, k + 1), c03872_aeu.Z(j + 1, i, k), c03872_aeu.Z(j - 1, i, k), i + n > 382 || !blArray2[this.u(j, i + n, k)] && !blArray[this.u(j, i + n, k)], !blArray2[this.u(j, i - n, k)] && !blArray[this.u(j, i - n, k)], !blArray2[this.u(j, i, k - n)] && !blArray[this.u(j, i, k - n)], !blArray2[this.u(j, i, k + n)] && !blArray[this.u(j, i, k + n)], !blArray2[this.u(j + n, i, k)] && !blArray[this.u(j + n, i, k)], !blArray2[this.u(j - n, i, k)] && !blArray[this.u(j - n, i, k)], true);
                            continue;
                        }
                        object = function.apply(c02567_Xy.N(j, i, k));
                        C02604_Yi c02604_Yi = function2.apply(c02567_Xy);
                        color3 = this.a(c02604_Yi, c02567_Xy, (C02541_XY)object, C02358_UA.UP);
                        if (blArray2[n5] && !blArray2[this.u(j, i + 1, k)]) {
                            n4 = this.a(c02604_Yi, c02567_Xy);
                            n3 = C06910_W.getAlpha(n4);
                            n2 = 255 - n3;
                            int n7 = C06910_W.getRed(n4);
                            int n8 = C06910_W.getGreen(n4);
                            int n9 = C06910_W.getBlue(n4);
                            color3 = new Color(n7 * n3 / 255 + color3.getRed() * n2 / 255, n8 * n3 / 255 + color3.getGreen() * n2 / 255, n9 * n3 / 255 + color3.getBlue() * n2 / 255);
                        }
                        color2 = this.a(c02604_Yi, c02567_Xy, (C02541_XY)object, C02358_UA.DOWN);
                        by6 = c03872_aeu.Z(j, i + 1, k);
                        by5 = c03872_aeu.Z(j, i - 1, k);
                        by4 = c03872_aeu.Z(j, i, k - 1);
                        by3 = c03872_aeu.Z(j, i, k + 1);
                        by2 = c03872_aeu.Z(j + 1, i, k);
                        by = c03872_aeu.Z(j - 1, i, k);
                        arrayList.clear();
                        if (!blArray[this.u(j, i, k - 1)]) {
                            arrayList.add(this.a(c02604_Yi, c02567_Xy.N(j, i, k), (C02541_XY)object, C02358_UA.NORTH));
                        }
                        if (!blArray[this.u(j, i, k + 1)]) {
                            arrayList.add(this.a(c02604_Yi, c02567_Xy.N(j, i, k), (C02541_XY)object, C02358_UA.SOUTH));
                        }
                        if (!blArray[this.u(j + 1, i, k)]) {
                            arrayList.add(this.a(c02604_Yi, c02567_Xy.N(j, i, k), (C02541_XY)object, C02358_UA.EAST));
                        }
                        if (!blArray[this.u(j - 1, i, k)]) {
                            arrayList.add(this.a(c02604_Yi, c02567_Xy.N(j, i, k), (C02541_XY)object, C02358_UA.WEST));
                        }
                        color = C03868_aeq.K(arrayList);
                        bl = blArray[this.u(j, i + 1, k)];
                        bl2 = blArray[this.u(j, i - 1, k)];
                        bl3 = blArray[this.u(j, i, k - 1)];
                        bl4 = blArray[this.u(j, i, k + 1)];
                        bl5 = blArray[this.u(j + 1, i, k)];
                        bl6 = blArray[this.u(j - 1, i, k)];
                    } else {
                        c03873_aev.reset();
                        c03873_aev2.reset();
                        arrayList.clear();
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        n5 = 0;
                        boolean bl7 = false;
                        for (int i2 = 0; i2 < n; ++i2) {
                            for (n4 = 0; n4 < n; ++n4) {
                                for (n3 = 0; n3 < n; ++n3) {
                                    Object object;
                                    n2 = this.u(j + n4, i - i2, k + n3);
                                    if (blArray2[n2]) {
                                        n5 = 1;
                                        c03873_aev2.e(c03872_aeu.Z(j + n4, i - i2, k + n3));
                                        object = function2.apply(c02567_Xy.N(j + n4, i - i2, k + n3));
                                        arrayList4.add(new Color(this.a((C02604_Yi)object, c02567_Xy), true));
                                    }
                                    if (blArray2[this.u(j + n4, i - i2 + n, k + n3)]) {
                                        bl7 = true;
                                    }
                                    bl |= blArray[this.u(j + n4, i - i2 + n, k + n3)];
                                    bl2 |= blArray[this.u(j + n4, i - i2 - n, k + n3)];
                                    bl3 |= blArray[this.u(j + n4, i - i2, k + n3 - n)];
                                    bl4 |= blArray[this.u(j + n4, i - i2, k + n3 + n)];
                                    bl5 |= blArray[this.u(j + n4 + n, i - i2, k + n3)];
                                    bl6 |= blArray[this.u(j + n4 - n, i - i2, k + n3)];
                                    if (!blArray[n2]) continue;
                                    object = function.apply(c02567_Xy.N(j + n4, i - i2, k + n3));
                                    C02604_Yi c02604_Yi = function2.apply(c02567_Xy.N(j + n4, i - i2, k + n3));
                                    if (i - i2 >= 382 || !blArray[this.u(j + n4, i - i2 + 1, k + n3)]) {
                                        arrayList.add(this.a(c02604_Yi, c02567_Xy.N(j + n4, i - i2, k + n3), (C02541_XY)object, C02358_UA.UP));
                                        c03873_aev.e(c03872_aeu.Z(j + n4, i - i2 + 1, k + n3));
                                    }
                                    if (!blArray[this.u(j + n4, i - i2 - 1, k + n3)]) {
                                        arrayList2.add(this.a(c02604_Yi, c02567_Xy.N(j + n4, i - i2, k + n3), (C02541_XY)object, C02358_UA.DOWN));
                                        c03873_aev.f(c03872_aeu.Z(j + n4, i - i2 - 1, k + n3));
                                    }
                                    if (!blArray[this.u(j + n4, i - i2, k + n3 - 1)]) {
                                        arrayList3.add(this.a(c02604_Yi, c02567_Xy.N(j + n4, i - i2, k + n3), (C02541_XY)object, C02358_UA.NORTH));
                                        c03873_aev.g(c03872_aeu.Z(j + n4, i - i2, k + n3 - 1));
                                    }
                                    if (!blArray[this.u(j + n4, i - i2, k + n3 + 1)]) {
                                        arrayList3.add(this.a(c02604_Yi, c02567_Xy.N(j + n4, i - i2, k + n3), (C02541_XY)object, C02358_UA.SOUTH));
                                        c03873_aev.h(c03872_aeu.Z(j + n4, i - i2, k + n3 + 1));
                                    }
                                    if (!blArray[this.u(j + n4 + 1, i - i2, k + n3)]) {
                                        arrayList3.add(this.a(c02604_Yi, c02567_Xy.N(j + n4, i - i2, k + n3), (C02541_XY)object, C02358_UA.EAST));
                                        c03873_aev.i(c03872_aeu.Z(j + n4 + 1, i - i2, k + n3));
                                    }
                                    if (blArray[this.u(j + n4 - 1, i - i2, k + n3)]) continue;
                                    arrayList3.add(this.a(c02604_Yi, c02567_Xy.N(j + n4, i - i2, k + n3), (C02541_XY)object, C02358_UA.WEST));
                                    c03873_aev.j(c03872_aeu.Z(j + n4 - 1, i - i2, k + n3));
                                }
                            }
                        }
                        by6 = c03873_aev.avg();
                        by5 = c03873_aev.avh();
                        by4 = c03873_aev.avi();
                        by3 = c03873_aev.avj();
                        by2 = c03873_aev.avk();
                        by = c03873_aev.avl();
                        if (arrayList.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
                            if (n5 == 0) continue;
                            c02567_Xy.N(j + (n >> 1), i - (n >> 1), k + (n >> 1));
                            Color color4 = C03868_aeq.K(arrayList4);
                            n4 = C06910_W.S(color4.getAlpha(), color4.getRed(), color4.getGreen(), color4.getBlue());
                            c03852_aea.a(j + c03795_adW.auP(), i - n + 1, k + c03795_adW.auQ(), n4, n4, n4, c03873_aev2.avg(), c03873_aev2.avg(), c03873_aev2.avg(), c03873_aev2.avg(), c03873_aev2.avg(), c03873_aev2.avg(), i + n > 382 || !blArray2[this.u(j, i + n, k)] && !bl, !blArray2[this.u(j, i - n, k)] && !bl2, !blArray2[this.u(j, i, k - n)] && !bl3, !blArray2[this.u(j, i, k + n)] && !bl4, !blArray2[this.u(j + n, i, k)] && !bl5, !blArray2[this.u(j - n, i, k)] && !bl6, true);
                            continue;
                        }
                        color3 = C03868_aeq.K(arrayList);
                        if (n5 != 0 && !bl7) {
                            Color color5 = C03868_aeq.K(arrayList4);
                            n4 = color5.getAlpha();
                            n3 = 255 - n4;
                            n2 = color5.getRed();
                            int n10 = color5.getGreen();
                            int n11 = color5.getBlue();
                            color3 = new Color(n2 * n4 / 255 + color3.getRed() * n3 / 255, n10 * n4 / 255 + color3.getGreen() * n3 / 255, n11 * n4 / 255 + color3.getBlue() * n3 / 255);
                        }
                        color = C03868_aeq.K(arrayList3);
                        color2 = C03868_aeq.K(arrayList2);
                    }
                    c03852_aea.a(j + c03795_adW.auP(), i - n + 1, k + c03795_adW.auQ(), C06910_W.S(color3.getAlpha(), color3.getRed(), color3.getGreen(), color3.getBlue()), C06910_W.S(color2.getAlpha(), color2.getRed(), color2.getGreen(), color2.getBlue()), C06910_W.S(color.getAlpha(), color.getRed(), color.getGreen(), color.getBlue()), by6, by5, by4, by3, by2, by, i + n > 382 || !bl, !bl2, !bl3, !bl4, !bl5, !bl6, false);
                }
            }
        }
        return c03852_aea;
    }

    private int u(int n, int n2, int n3) {
        int n4 = n & (1 << 4 + C03793_adU.aXh) - 1;
        int n5 = C02524_XH.O(n2, -68, 382);
        int n6 = n3 & (1 << 4 + C03793_adU.aXh) - 1;
        return (n5 - -68 << 8 + (C03793_adU.aXh << 1)) + (n4 << 4 + C03793_adU.aXh) + n6;
    }

    public static int avb() {
        Color color = aYC;
        if (color == null) {
            aYC = color = C05125_db.minecraft.UN().acO();
        }
        return color.getAlpha();
    }

    private int a(C02604_Yi c02604_Yi, C02554_Xl c02554_Xl) {
        Color color = aYC;
        if (color == null) {
            aYC = color = C05125_db.minecraft.UN().acO();
        }
        int n = c02604_Yi.p(c02554_Xl);
        return C06910_W.S(color.getAlpha(), color.getRed() * C06910_W.getRed(n) / 255, color.getGreen() * C06910_W.getGreen(n) / 255, color.getBlue() * C06910_W.getBlue(n) / 255);
    }

    private C02604_Yi[] a(C03795_adW c03795_adW, Executor executor, C03866_aeo c03866_aeo) {
        if (this.aYK.get().booleanValue()) {
            return null;
        }
        C02604_Yi[] c02604_YiArray = new C02604_Yi[16];
        C02567_Xy c02567_Xy = C05125_db.minecraft.Vs().U(c03795_adW.auP(), 0, c03795_adW.auQ());
        try {
            for (int i = 0; i < 4; ++i) {
                c02567_Xy.dO(c03795_adW.auP() + (i << 4));
                for (int j = 0; j < 4; ++j) {
                    if (this.aYK.get().booleanValue()) {
                        return null;
                    }
                    c02567_Xy.dQ(c03795_adW.auQ() + (j << 4));
                    C02603_Yh c02603_Yh = c03866_aeo.kA().m(c02567_Xy);
                    C03866_aeo.N04971_a n04971_a = c03866_aeo.bj(c03795_adW.auN() + i, c03795_adW.auO() + j);
                    c02603_Yh.a(n04971_a, executor);
                    c02604_YiArray[i * 4 + j] = n04971_a.ava();
                    if (c02604_YiArray[i * 4 + j] != null) continue;
                    return null;
                }
            }
        }
        catch (Exception exception) {
            if (!this.aYK.get().booleanValue()) {
                LOGGER.throwing((Throwable)exception);
            }
            return null;
        }
        return c02604_YiArray;
    }

    private boolean f(C02541_XY c02541_XY) {
        return !c02541_XY.akL() && !c02541_XY.alX().aks() && this.a(c02541_XY, null) != null;
    }

    private Color a(C02604_Yi c02604_Yi, C02554_Xl c02554_Xl, C02541_XY c02541_XY, C02358_UA c02358_UA) {
        int n = c02604_Yi.a(c02541_XY, c02554_Xl);
        Color color = this.a(c02541_XY, c02358_UA);
        if (color == null) {
            return Color.BLACK;
        }
        if (n != -1) {
            return new Color(C06910_W.getRed(n) * color.getRed() / 255, C06910_W.getGreen(n) * color.getGreen() / 255, C06910_W.getBlue(n) * color.getBlue() / 255, 255);
        }
        return color;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Color a(C02541_XY c02541_XY, C02358_UA c02358_UA) {
        if (c02541_XY.alX().akt()) {
            return aYG;
        }
        if (c02541_XY.alX().akN()) {
            return aYH;
        }
        Map<C02541_XY, Optional<Color>> map = c02358_UA == null ? aYD : aYE.get((Object)c02358_UA);
        Optional<Color> optional = map.get(c02541_XY);
        if (optional == null) {
            Object object = lock;
            synchronized (object) {
                optional = map.get(c02541_XY);
                if (optional == null) {
                    optional = Optional.ofNullable(c02541_XY.a(c02358_UA));
                    map.put(c02541_XY, optional);
                }
            }
        }
        if (!optional.isPresent() && c02358_UA != null) {
            return this.a(c02541_XY, null);
        }
        return optional.orElse(null);
    }

    static {
        aYD = new HashMap<C02541_XY, Optional<Color>>();
        aYE = new EnumMap<C02358_UA, Map<C02541_XY, Optional<Color>>>(C02358_UA.class);
        aYE.put(C02358_UA.UP, new HashMap());
        aYE.put(C02358_UA.DOWN, new HashMap());
        aYE.put(C02358_UA.NORTH, new HashMap());
        aYE.put(C02358_UA.SOUTH, new HashMap());
        aYE.put(C02358_UA.EAST, new HashMap());
        aYE.put(C02358_UA.WEST, new HashMap());
        aYF = new ArrayList<Byte>();
        aYG = new Color(15224342);
        aYH = new Color(720926);
        aYF.add((byte)64);
        aYF.add((byte)32);
        aYF.add((byte)16);
        aYF.add((byte)8);
        aYF.add((byte)4);
        aYF.add((byte)2);
        aYF.add((byte)1);
    }
}

