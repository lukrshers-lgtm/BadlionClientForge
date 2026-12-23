/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.util;

import com.google.common.base.Predicate;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06982_bO;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.Pair;

public abstract class C07056_h {
    private static final C02474_WK cCn = C05125_db.jd.dY("blc/font/badlion-font-0.png");
    private static final C02474_WK cCo = C05125_db.jd.dY("blc/font/badlion-font-1.png");
    private static final C02474_WK cCp = C05125_db.jd.dY("blc/font/badlion-font-2.png");
    private static final C02474_WK cCq = C05125_db.jd.dY("blc/font/badlion-font-data-0.json");
    private static final C02474_WK cCr = C05125_db.jd.dY("blc/font/badlion-font-data-1.json");
    private static final C02474_WK cCs = C05125_db.jd.dY("blc/font/badlion-font-data-2.json");
    private static final C02797_aCO cCt = new C02797_aCO(-1);
    private static final C02797_aCO cCu = new C02797_aCO(0);
    private static final Set<Integer> cCv = new HashSet<Integer>();
    public static final String cCw = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000";
    private static final float[] cCx = new float[]{6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 4.0f, 6.0f, 7.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 4.0f, 2.0f, 5.0f, 6.0f, 6.0f, 6.0f, 6.0f, 3.0f, 5.0f, 5.0f, 5.0f, 6.0f, 2.0f, 6.0f, 2.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 2.0f, 2.0f, 5.0f, 6.0f, 5.0f, 6.0f, 7.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 4.0f, 6.0f, 6.0f, 3.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 5.0f, 6.0f, 6.0f, 2.0f, 6.0f, 5.0f, 3.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 5.0f, 2.0f, 5.0f, 7.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 3.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 6.0f, 3.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 7.0f, 6.0f, 6.0f, 6.0f, 2.0f, 6.0f, 6.0f, 8.0f, 9.0f, 9.0f, 6.0f, 6.0f, 6.0f, 8.0f, 8.0f, 6.0f, 8.0f, 8.0f, 8.0f, 8.0f, 8.0f, 6.0f, 6.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 6.0f, 9.0f, 9.0f, 9.0f, 5.0f, 9.0f, 9.0f, 8.0f, 7.0f, 7.0f, 8.0f, 7.0f, 8.0f, 8.0f, 8.0f, 7.0f, 8.0f, 8.0f, 7.0f, 9.0f, 9.0f, 6.0f, 7.0f, 7.0f, 7.0f, 7.0f, 7.0f, 9.0f, 6.0f, 7.0f, 8.0f, 7.0f, 6.0f, 6.0f, 9.0f, 7.0f, 6.0f, 7.0f, 1.0f};
    public static boolean cCy;
    protected final int fontSize = 128;
    private Map<Integer, Integer> cCz;
    private Map<Integer, Integer> cCA;
    private Map<Integer, Integer> cCB;
    private final int[] cCC = new int[32];
    public Random aBD = new Random();

    public C07056_h() {
        Throwable throwable;
        BufferedReader bufferedReader;
        ParameterizedType parameterizedType = C06982_bO.a(HashMap.class, new Type[]{Integer.class, Integer.class});
        try {
            bufferedReader = C07072_x.j(C05125_db.minecraft.UO().o(cCq).getInputStream());
            throwable = null;
            try {
                this.cCz = (Map)C05125_db.iQ.fromJson((Reader)bufferedReader, (Type)parameterizedType);
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                if (bufferedReader != null) {
                    if (throwable != null) {
                        try {
                            bufferedReader.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                    } else {
                        bufferedReader.close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        try {
            bufferedReader = C07072_x.j(C05125_db.minecraft.UO().o(cCr).getInputStream());
            throwable = null;
            try {
                this.cCA = (Map)C05125_db.iQ.fromJson((Reader)bufferedReader, (Type)parameterizedType);
            }
            catch (Throwable throwable4) {
                throwable = throwable4;
                throw throwable4;
            }
            finally {
                if (bufferedReader != null) {
                    if (throwable != null) {
                        try {
                            bufferedReader.close();
                        }
                        catch (Throwable throwable5) {
                            throwable.addSuppressed(throwable5);
                        }
                    } else {
                        bufferedReader.close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        try {
            bufferedReader = C07072_x.j(C05125_db.minecraft.UO().o(cCs).getInputStream());
            throwable = null;
            try {
                this.cCB = (Map)C05125_db.iQ.fromJson((Reader)bufferedReader, (Type)parameterizedType);
            }
            catch (Throwable throwable6) {
                throwable = throwable6;
                throw throwable6;
            }
            finally {
                if (bufferedReader != null) {
                    if (throwable != null) {
                        try {
                            bufferedReader.close();
                        }
                        catch (Throwable throwable7) {
                            throwable.addSuppressed(throwable7);
                        }
                    } else {
                        bufferedReader.close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        for (int i = 0; i < 32; ++i) {
            int n = (i >> 3 & 1) * 85;
            int n2 = (i >> 2 & 1) * 170 + n;
            int n3 = (i >> 1 & 1) * 170 + n;
            int n4 = (i & 1) * 170 + n;
            if (i == 6) {
                n2 += 85;
            }
            if (i >= 16) {
                n2 /= 4;
                n3 /= 4;
                n4 /= 4;
            }
            this.cCC[i] = (n2 & 0xFF) << 16 | (n3 & 0xFF) << 8 | n4 & 0xFF;
        }
    }

    public static int ib(int n) {
        int n2 = cCw.indexOf(n);
        if (C05125_db.getInstance().fr().is1_14AndUp() && (n > 127 && C05125_db.getInstance().fr().is1_16AndUp() || n < 33 || n > 126 && n < 156 || n > 156 && n < 159 || n > 159 && n < 166 || n > 167 && n < 170 || n > 170 && n < 174 || n > 223 && n < 237 || n == 239 || n == 250)) {
            return -1;
        }
        return n2;
    }

    private Map<Integer, Integer> a(N08647_a n08647_a, boolean bl) {
        switch (n08647_a) {
            case HEADER: {
                if (bl) {
                    C05125_db.jl.a(cCn);
                } else {
                    C05125_db.minecraft.UN().q(cCn);
                }
                return this.cCz;
            }
            case TITLE: {
                if (bl) {
                    C05125_db.jl.a(cCo);
                } else {
                    C05125_db.minecraft.UN().q(cCo);
                }
                return this.cCA;
            }
            case TEXT: {
                if (bl) {
                    C05125_db.jl.a(cCp);
                } else {
                    C05125_db.minecraft.UN().q(cCp);
                }
                return this.cCB;
            }
        }
        return null;
    }

    private void b(N08647_a n08647_a, boolean bl) {
        switch (n08647_a) {
            case HEADER: {
                if (bl) {
                    C05125_db.jl.a(cCn);
                    break;
                }
                C05125_db.minecraft.UN().q(cCn);
                break;
            }
            case TITLE: {
                if (bl) {
                    C05125_db.jl.a(cCo);
                    break;
                }
                C05125_db.minecraft.UN().q(cCo);
                break;
            }
            case TEXT: {
                if (bl) {
                    C05125_db.jl.a(cCp);
                    break;
                }
                C05125_db.minecraft.UN().q(cCp);
            }
        }
        if (C05125_db.getInstance().fr().is1_15AndUp()) {
            C05125_db.iW.adU();
            C05125_db.iW.aea();
        }
    }

    private void a(float f2, float f3, String string, float f4, N08647_a n08647_a, boolean bl, boolean bl2, boolean bl3) {
        if (bl3) {
            this.a(f2 + 0.7f, f3 + 0.7f, string, f4, n08647_a, bl, 0, false, bl2 ? cCu : cCt, false, false, false, false, false, true);
        }
        this.a(f2, f3, string, f4, n08647_a, bl, 0, false, bl2 ? cCu : cCt, false, false, false, false, false, false);
    }

    private void a(float f2, float f3, String string, float f4, N08647_a n08647_a, boolean bl, int n, boolean bl2, C02797_aCO c02797_aCO) {
        this.a(f2, f3, string, f4, n08647_a, bl, n, bl2, c02797_aCO, false, false, false, false, false, false);
    }

    protected float a(float f2, float f3, C02555_Xm c02555_Xm, float f4, N08647_a n08647_a, boolean bl, int n, boolean bl2, boolean bl3, C02797_aCO c02797_aCO) {
        if (c02797_aCO == null) {
            c02797_aCO = new C02797_aCO(-1);
        }
        C02797_aCO c02797_aCO2 = c02797_aCO;
        for (C02555_Xm.N03441_a n03441_a : c02555_Xm) {
            float f5;
            C02564_Xv c02564_Xv = n03441_a.aNZ;
            C02797_aCO c02797_aCO3 = c02564_Xv == null || c02564_Xv.getColor() == -1 ? c02797_aCO2 : new C02797_aCO(c02564_Xv.getColor() | 0xFF000000);
            if (c02564_Xv == null) {
                if (bl3) {
                    this.a(f2, f3, n03441_a.text, f4, n08647_a, bl, n, bl2, c02797_aCO3, false, false, false, false, false, true);
                }
                f5 = this.a(f2, f3, n03441_a.text, f4, n08647_a, bl, n, bl2, c02797_aCO3, false, false, false, false, false, false);
            } else {
                if (bl3) {
                    this.a(f2 + 0.7f, f3 + 0.7f, n03441_a.text, f4, n08647_a, bl, n, bl2, c02797_aCO3, c02564_Xv.isBold(), c02564_Xv.isItalic(), c02564_Xv.ajQ(), c02564_Xv.ajR(), c02564_Xv.ajS(), true);
                }
                f5 = this.a(f2, f3, n03441_a.text, f4, n08647_a, bl, n, bl2, c02797_aCO3, c02564_Xv.isBold(), c02564_Xv.isItalic(), c02564_Xv.ajQ(), c02564_Xv.ajR(), c02564_Xv.ajS(), false);
            }
            f2 = f5;
        }
        return f2;
    }

    protected float a(float f2, float f3, String string, float f4, N08647_a n08647_a, boolean bl, int n, boolean bl2, C02797_aCO c02797_aCO, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8) {
        C05125_db.iW.aen();
        Map<Integer, Integer> map = this.a(n08647_a, bl);
        if (map == null) {
            return f2;
        }
        int n2 = 0;
        float f5 = c02797_aCO.getAlpha();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        if (c02797_aCO != cCt && c02797_aCO != cCu) {
            C06908_U c06908_U = c02797_aCO.Ay();
            if (bl8) {
                n2 = c06908_U.getAlpha() << 24 | c06908_U.getRed() / 4 << 16 | c06908_U.getGreen() / 4 << 8 | c06908_U.getBlue() / 4;
                C05125_db.iW.color((float)c06908_U.getRed() / 1023.0f, (float)c06908_U.getGreen() / 1023.0f, (float)c06908_U.getBlue() / 1023.0f, f5);
            } else {
                n2 = c06908_U.getAlpha() << 24 | c06908_U.getRed() << 16 | c06908_U.getGreen() << 8 | c06908_U.getBlue();
                C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, f5);
            }
        }
        boolean bl9 = false;
        boolean bl10 = false;
        if (C05125_db.minecraft.UP().acg()) {
            string = C05125_db.minecraft.UP().dZ(string);
        }
        float f6 = f2;
        int n3 = string.length();
        for (int i = 0; i < n3; ++i) {
            int n4;
            double d2;
            Integer n5;
            int n6;
            int n7;
            char c2 = string.charAt(i);
            if (c2 == '\u00a7' && i + 1 < string.length()) {
                n7 = "0123456789abcdefklmnor".indexOf(string.toLowerCase(Locale.ROOT).charAt(i + 1));
                if (n7 < 16) {
                    bl7 = false;
                    bl3 = false;
                    bl6 = false;
                    bl5 = false;
                    bl4 = false;
                    if (n7 < 0) continue;
                    int n8 = n7;
                    bl10 = true;
                    n2 = this.cCC[n8];
                    if (bl8) {
                        C05125_db.iW.color((float)(n2 >> 16) / 1023.0f, (float)(n2 >> 8 & 0xFF) / 1023.0f, (float)(n2 & 0xFF) / 1023.0f, f5);
                        continue;
                    }
                    C05125_db.iW.color((float)(n2 >> 16) / 255.0f, (float)(n2 >> 8 & 0xFF) / 255.0f, (float)(n2 & 0xFF) / 255.0f, f5);
                    continue;
                }
                if (n7 == 16) {
                    bl7 = true;
                    continue;
                }
                if (n7 == 17) {
                    bl3 = true;
                    continue;
                }
                if (n7 == 18) {
                    bl6 = true;
                    continue;
                }
                if (n7 == 19) {
                    bl5 = true;
                    continue;
                }
                if (n7 == 20) {
                    bl4 = true;
                    continue;
                }
                bl7 = false;
                bl3 = false;
                bl6 = false;
                bl5 = false;
                bl4 = false;
                bl10 = false;
                C06908_U c06908_U = c02797_aCO.Ay();
                if (bl8) {
                    C05125_db.iW.color((float)c06908_U.getRed() / 1023.0f, (float)c06908_U.getGreen() / 1023.0f, (float)c06908_U.getBlue() / 1023.0f, f5);
                    continue;
                }
                C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, f5);
                continue;
            }
            if (!bl10 && c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
                C06910_W.bindHexColorRGBA(C06910_W.getChromaColor(c02797_aCO.bre(), (int)f6, (int)f3));
            }
            n7 = cCw.indexOf(c2);
            if (bl7 && n7 != -1) {
                char c3;
                int n9 = this.a(c2, n08647_a);
                while (n9 < (n6 = this.a(c3 = cCw.charAt(n7 = this.aBD.nextInt(cCw.length())), n08647_a)) - 2 || n9 > n6 + 2) {
                }
                c2 = c3;
            }
            if (!bl10 && c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
                C06910_W.aer();
            }
            if ((n5 = map.get(c2)) == null && c2 != ' ') {
                if (bl2) {
                    int n10 = C07027_cb.bCU();
                    float f7 = (f4 - 4.0f) / ((float)n10 * 8.0f);
                    C05125_db.iW.aet();
                    C05125_db.iW.r(n10, n10, 1.0f);
                    C05125_db.iW.r(f7, f7, 1.0f);
                    C05125_db.iW.s(f6 / f7 / (float)n10, f3 / f7 / (float)n10, 0.0f);
                    f6 += this.a(c2, false, 0.0f, 1.0f, n2) * f7 * (float)n10;
                    C05125_db.iW.aeu();
                } else {
                    f6 += this.a(c2, false, f6, f3 + 2.0f, n2);
                }
                bl9 = true;
                if (bl8) {
                    C05125_db.iW.color((float)(n2 >> 16) / 1023.0f, (float)(n2 >> 8 & 0xFF) / 1023.0f, (float)(n2 & 0xFF) / 1023.0f, f5);
                    continue;
                }
                C05125_db.iW.color((float)(n2 >> 16) / 255.0f, (float)(n2 >> 8 & 0xFF) / 255.0f, (float)(n2 & 0xFF) / 255.0f, f5);
                continue;
            }
            double d3 = d2 = n5 == null ? 0.0 : (double)n5.intValue();
            if (bl9) {
                this.b(n08647_a, bl);
                bl9 = false;
            }
            n6 = (c2 - 32) * 128 % 2048;
            int n11 = (c2 - 32 >> 4) * 128;
            double d4 = d2 * (double)f4 / (double)this.fontSize;
            float f8 = 4.8828125E-4f;
            float f9 = 4.8828125E-4f;
            int n12 = n4 = bl4 ? 4 : 0;
            if (n > 0) {
                n4 = n;
            }
            C02496_Wg c02496_Wg = C05125_db.ja;
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
            c02496_Wg.A(f6, f3 + f4, 0.0).b((float)n6 * f8, (float)(n11 + 128) * f9).endVertex();
            c02496_Wg.A((double)f6 + d4, f3 + f4, 0.0).b(((double)n6 + d2) * (double)f8, (float)(n11 + 128) * f9).endVertex();
            c02496_Wg.A((double)f6 + d4 + (double)n4, f3, 0.0).b(((double)n6 + d2) * (double)f8, (float)n11 * f9).endVertex();
            c02496_Wg.A(f6 + (float)n4, f3, 0.0).b((float)n6 * f8, (float)n11 * f9).endVertex();
            c02496_Wg.RI();
            if (bl3) {
                c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
                c02496_Wg.A(f6 + 0.5f, f3 + f4, 0.0).b((float)n6 * f8, (float)(n11 + 128) * f9).endVertex();
                c02496_Wg.A((double)f6 + d4 + 0.5, f3 + f4, 0.0).b(((double)n6 + d2) * (double)f8, (float)(n11 + 128) * f9).endVertex();
                c02496_Wg.A((double)f6 + d4 + 0.5 + (double)n4, f3, 0.0).b(((double)n6 + d2) * (double)f8, (float)n11 * f9).endVertex();
                c02496_Wg.A(f6 + (float)n4 + 0.5f, f3, 0.0).b((float)n6 * f8, (float)n11 * f9).endVertex();
                c02496_Wg.RI();
            }
            if (bl6) {
                C05125_db.iW.aeo();
                c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
                c02496_Wg.A(f6, f3 + f4 / 2.0f + 1.0f, 0.0).b((float)n6 * f8, (float)(n11 + 128) * f9).endVertex();
                c02496_Wg.A((double)f6 + d4, f3 + f4 / 2.0f + 1.0f, 0.0).b((float)n6 * f8, (float)(n11 + 128) * f9).endVertex();
                c02496_Wg.A((double)f6 + d4, f3 + f4 / 2.0f, 0.0).b((float)n6 * f8, (float)(n11 + 128) * f9).endVertex();
                c02496_Wg.A(f6, f3 + f4 / 2.0f, 0.0).b((float)n6 * f8, (float)(n11 + 128) * f9).endVertex();
                c02496_Wg.RI();
                C05125_db.iW.aen();
            }
            if (bl5) {
                C05125_db.iW.aeo();
                c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
                int n13 = -1;
                c02496_Wg.A(f6 + (float)n13, (double)(f3 + f4) - 1.0, 0.0).b((float)n6 * f8, (float)(n11 + 128) * f9).endVertex();
                c02496_Wg.A((double)f6 + d4, (double)(f3 + f4) - 1.0, 0.0).b((float)n6 * f8, (float)(n11 + 128) * f9).endVertex();
                c02496_Wg.A((double)f6 + d4, f3 + f4 - 2.0f, 0.0).b((float)n6 * f8, (float)(n11 + 128) * f9).endVertex();
                c02496_Wg.A(f6 + (float)n13, f3 + f4 - 2.0f, 0.0).b((float)n6 * f8, (float)(n11 + 128) * f9).endVertex();
                c02496_Wg.RI();
                C05125_db.iW.aen();
            }
            f6 = (float)((double)f6 + d4);
        }
        C05125_db.iW.aeb();
        return f6;
    }

    public void a(float f2, float f3, String string, float f4, N08647_a n08647_a) {
        if (f4 == 0.0f) {
            return;
        }
        this.a(f2, f3, string, f4, n08647_a, true, false, false);
    }

    public void a(float f2, float f3, C02555_Xm c02555_Xm, float f4, N08647_a n08647_a, boolean bl, C02797_aCO c02797_aCO) {
        if (f4 == 0.0f) {
            return;
        }
        this.a(f2, f3, c02555_Xm, f4, n08647_a, true, 0, false, bl, c02797_aCO);
    }

    public void a(float f2, float f3, String string, float f4, N08647_a n08647_a, boolean bl, boolean bl2) {
        if (f4 == 0.0f) {
            return;
        }
        this.a(f2, f3, string, f4, n08647_a, bl, false, bl2);
    }

    public void b(float f2, float f3, String string, float f4, N08647_a n08647_a, boolean bl, boolean bl2, boolean bl3) {
        if (f4 == 0.0f) {
            return;
        }
        if (bl3) {
            this.a(f2 + 0.7f, f3 + 0.7f, string, f4, n08647_a, bl, 0, bl2, cCt, false, false, false, false, false, true);
        }
        this.a(f2, f3, string, f4, n08647_a, bl, 0, bl2, cCt, false, false, false, false, false, false);
    }

    public void a(float f2, float f3, String string, float f4, N08647_a n08647_a, C02797_aCO c02797_aCO) {
        this.a(f2, f3, string, f4, n08647_a, c02797_aCO, true);
    }

    public void a(float f2, float f3, String string, float f4, N08647_a n08647_a, C02797_aCO c02797_aCO, boolean bl) {
        this.a(f2, f3, string, f4, n08647_a, c02797_aCO, bl, false);
    }

    public void a(float f2, float f3, String string, float f4, N08647_a n08647_a, C02797_aCO c02797_aCO, boolean bl, boolean bl2) {
        if (f4 == 0.0f) {
            return;
        }
        this.a(f2, f3, string, f4, n08647_a, bl, 0, bl2, c02797_aCO);
    }

    public void b(float f2, float f3, String string, float f4, N08647_a n08647_a, C02797_aCO c02797_aCO) {
        this.b(f2, f3, string, f4, n08647_a, c02797_aCO, true, false);
    }

    public void b(float f2, float f3, String string, float f4, N08647_a n08647_a, C02797_aCO c02797_aCO, boolean bl, boolean bl2) {
        if (f4 == 0.0f) {
            return;
        }
        C05125_db.iW.color(0.0f, 0.0f, 0.0f, c02797_aCO.getAlpha());
        this.a(f2 + 1.0f, f3 + 1.0f, string, f4, n08647_a, bl, 0, bl2, cCt);
        this.a(f2, f3, string, f4, n08647_a, bl, 0, bl2, c02797_aCO);
    }

    public void a(float f2, float f3, String string, float f4, N08647_a n08647_a, boolean bl) {
        this.b(f2, f3, string, f4, n08647_a, bl, false);
    }

    public void b(float f2, float f3, String string, float f4, N08647_a n08647_a, boolean bl, boolean bl2) {
        if (f4 == 0.0f) {
            return;
        }
        this.a(f2, f3, string, f4, n08647_a, bl, 4, false, bl2 ? cCu : cCt);
    }

    public int a(String string, N08647_a n08647_a) {
        Map<Integer, Integer> map = this.a(n08647_a);
        if (map != null) {
            int n = 0;
            int n2 = string.length();
            for (int i = 0; i < n2; ++i) {
                char c2 = string.charAt(i);
                Integer n3 = map.get(c2);
                if (n3 != null) {
                    n += n3.intValue();
                    continue;
                }
                int n4 = cCw.indexOf(c2);
                if (n4 != -1) continue;
                n += this.a(c2, 12.0f);
            }
            return n;
        }
        return 0;
    }

    public int a(char c2, N08647_a n08647_a) {
        Integer n;
        Map<Integer, Integer> map = this.a(n08647_a);
        if (map == null || (n = map.get(c2)) == null) {
            int n2 = cCw.indexOf(c2);
            if (n2 == -1) {
                return this.a(c2, 12.0f);
            }
            return 0;
        }
        return n;
    }

    public int a(String string, float f2, N08647_a n08647_a) {
        return (int)this.a(string, f2, n08647_a, false);
    }

    public double a(String string, float f2, N08647_a n08647_a, boolean bl) {
        if (string == null || f2 == 0.0f) {
            return 0.0;
        }
        Map<Integer, Integer> map = this.a(n08647_a);
        double d2 = 0.0;
        int n = string.length();
        for (int i = 0; i < n; ++i) {
            Integer n2;
            char c2 = string.charAt(i);
            if (c2 == '\u00a7' && i + 1 < string.length()) {
                ++i;
                continue;
            }
            if (map != null && (n2 = map.get(c2)) != null) {
                double d3 = (double)((float)n2.intValue() * f2) / (double)this.fontSize;
                d2 += d3;
                continue;
            }
            int n3 = cCw.indexOf(c2);
            if (n3 != -1) continue;
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                d2 += (double)((float)this.a(c2, f2) * 3.52f * f2 / 30.0f);
                continue;
            }
            d2 += (double)this.a(c2, f2) * 0.975 + (double)1.1f;
        }
        return d2;
    }

    public double a(char c2, float f2, N08647_a n08647_a) {
        Integer n;
        Map<Integer, Integer> map = this.a(n08647_a);
        if (map != null && (n = map.get(c2)) != null) {
            return (double)((float)n.intValue() * f2) / (double)this.fontSize;
        }
        int n2 = cCw.indexOf(c2);
        if (n2 == -1) {
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                return (float)this.a(c2, f2) * 3.52f * f2 / 30.0f;
            }
            return (double)this.a(c2, f2) * 0.975 + (double)1.1f;
        }
        return 0.0;
    }

    private Map<Integer, Integer> a(N08647_a n08647_a) {
        switch (n08647_a) {
            case HEADER: {
                return this.cCz;
            }
            case TITLE: {
                return this.cCA;
            }
            case TEXT: {
                return this.cCB;
            }
        }
        return null;
    }

    public int a(int n, String string, N08647_a n08647_a) {
        return this.a(n, string, n08647_a, 6, 20);
    }

    public int a(int n, String string, N08647_a n08647_a, int n2, int n3) {
        for (int i = n3; i >= n2; --i) {
            int n4 = this.a(string, (float)i, n08647_a);
            if (n4 > n) continue;
            return C02524_XH.O(i, 1, 128);
        }
        return n2;
    }

    public Pair<String, Integer> a(int n, String string, int n2, N08647_a n08647_a) {
        for (int i = string.length(); i >= 0; --i) {
            String string2 = string.substring(0, i);
            int n3 = this.a(string2, (float)n2, n08647_a);
            if (n3 > n) continue;
            return new Pair<String, Integer>(string2, n3);
        }
        return new Pair<String, Integer>("", 0);
    }

    protected abstract int a(char var1, float var2);

    protected abstract float a(char var1, boolean var2, float var3, float var4, int var5);

    @C02746_aBQ
    public float renderUnicodeCharDefaultFontRenderer(char c2, boolean bl) {
        return -1.0f;
    }

    @C02746_aBQ
    public int getCharWidthDefaultFontRendererInt(char c2) {
        return -1;
    }

    @C02746_aBQ
    public float getCharWidthDefaultFontRendererFloat(char c2) {
        return -1.0f;
    }

    public static int k(char c2) {
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            return C05125_db.minecraft.UP().h(c2);
        }
        if (c2 > '~' && c2 != ' ') {
            return C05125_db.minecraft.UP().h(c2);
        }
        return (int)cCx[c2];
    }

    public static boolean ic(int n) {
        return cCv.contains(n);
    }

    public static void KN() {
        cCv.clear();
        Predicate predicate = string -> string != null && string.toLowerCase(Locale.ROOT).endsWith(".json");
        for (C02474_WK c02474_WK : C05125_db.minecraft.UO().a("font", (Predicate<String>)predicate)) {
            C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(c02474_WK);
            if (c02473_WJ == null || "Default".equals(c02473_WJ.ais()) || "vanilla".equals(c02473_WJ.ais())) continue;
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(c02473_WJ.getInputStream(), StandardCharsets.UTF_8);
                Throwable throwable = null;
                try {
                    JsonObject jsonObject;
                    JsonElement jsonElement = (JsonElement)C05125_db.iR.fromJson((Reader)inputStreamReader, JsonElement.class);
                    if (!jsonElement.isJsonObject() || !(jsonObject = jsonElement.getAsJsonObject()).has("providers")) continue;
                    JsonArray jsonArray = jsonObject.get("providers").getAsJsonArray();
                    for (JsonElement jsonElement2 : jsonArray) {
                        JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
                        if (!jsonObject2.has("chars")) continue;
                        for (JsonElement jsonElement3 : jsonObject2.get("chars").getAsJsonArray()) {
                            String string2 = jsonElement3.getAsString();
                            int n = string2.codePointCount(0, string2.length());
                            for (int i = 0; i < n; ++i) {
                                int n2 = string2.codePointAt(i);
                                cCv.add(n2);
                            }
                        }
                    }
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (inputStreamReader == null) continue;
                    if (throwable != null) {
                        try {
                            inputStreamReader.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    inputStreamReader.close();
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public abstract float x(int var1);

    static {
        cCu.d(C02797_aCO.N03726_a.CHROMA);
        cCy = false;
    }

    public static enum N08647_a {
        HEADER,
        TITLE,
        TEXT;

    }
}

