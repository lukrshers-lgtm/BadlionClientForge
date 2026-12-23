/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.C01841_KN;
import net.badlion.a.C01945_ML;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01949_MP;
import net.badlion.a.C01953_MT;
import net.badlion.a.C01955_MV;
import net.badlion.a.C01956_MW;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06439_K;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07028_cc;
import net.badlion.clientcommon.util.Pair;

public class C01954_MU {
    private final C01841_KN customFontManager;
    private C01953_MT azx;
    private float azy;
    private float azz;
    private float azA;
    private C02555_Xm qE;
    private C01948_MO azB;
    private C01948_MO azC;
    private int color;
    private boolean azD;
    private boolean azE;
    private float[] azF;
    private float azG;
    private float azH;
    private float azI;
    private float azJ;
    private float azK;
    private int azL;
    private int azM;
    private boolean azN;
    private float width;
    private float[] azO;
    private int azP;
    private int azQ;
    private C07028_cc.N08618_a amy;
    private final List<N02768_a> azR;

    public C01954_MU(C01841_KN c01841_KN) {
        this.customFontManager = c01841_KN;
        this.azR = new ArrayList<N02768_a>();
    }

    private boolean PD() {
        C07028_cc.N08618_a n08618_a;
        C06920_aF.N08489_a n08489_a = C06920_aF.cFX.bzz();
        if (n08489_a == null) {
            return false;
        }
        float f2 = n08489_a.bBz().m00();
        float f3 = n08489_a.bBz().m11();
        float f4 = n08489_a.bBz().m30();
        float f5 = n08489_a.bBz().m31();
        float f6 = n08489_a.bBz().m32();
        boolean bl = false;
        if (this.azG != f2) {
            this.azG = f2;
            bl = true;
        }
        if (this.azH != f3) {
            this.azH = f3;
            bl = true;
        }
        if (this.azI != f4) {
            this.azI = f4;
            bl = true;
        }
        if (this.azJ != f5) {
            this.azJ = f5;
            bl = true;
        }
        if (this.azK != f6) {
            this.azK = f6;
            bl = true;
        }
        if (!Objects.equals(this.amy, n08618_a = C07028_cc.bDa())) {
            this.amy = n08618_a;
            bl = true;
        }
        return bl;
    }

    public boolean a(C01949_MP c01949_MP, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, int n, int n2, int n3, int n4, boolean bl, boolean bl2) {
        boolean bl3 = this.PD();
        int n5 = C06910_W.S(n4, n, n2, n3);
        f3 += (c01949_MP.a(f4, c01948_MO2) + c01949_MP.a(f4, c01948_MO)) * 0.5f;
        f2 = Math.round(f2);
        f3 = Math.round(f3);
        if (this.azE || c01953_MT != this.azx || f2 != this.azy || f3 != this.azz || bl3 || bl2 || f4 != this.azA || c01948_MO != this.azB || c01948_MO2 != this.azC || n5 != this.color || this.azD != bl || !c02555_Xm.equals(this.qE)) {
            this.azx = c01953_MT;
            this.azy = f2;
            this.azz = f3;
            this.azA = f4;
            this.qE = c02555_Xm;
            this.azB = c01948_MO;
            this.azC = c01948_MO2;
            this.color = n5;
            this.azD = bl;
            this.azE = false;
            this.azL = 0;
            this.azM = 0;
            int n6 = 0;
            for (C02555_Xm.N03441_a n03441_a : this.qE) {
                int n7;
                int n8;
                int n9;
                int n10;
                C06439_K c06439_K = C04083_ait.bhn;
                Map<Integer, Pair<C02797_aCO, Integer>> map = null;
                boolean bl4 = false;
                if (c06439_K.boZ) {
                    map = c06439_K.n(n03441_a.text, true);
                }
                int n11 = n03441_a.text.codePointCount(0, n03441_a.text.length());
                for (n9 = 0; n9 < n11; n9 += Character.charCount(n10)) {
                    n10 = n03441_a.text.codePointAt(n9);
                    if (n10 == 167 && n9 < n11 - 1) {
                        n8 = n03441_a.text.codePointAt(n9 + 1);
                        n9 += Character.charCount(n8);
                        continue;
                    }
                    if (n10 == 32) continue;
                    ++this.azL;
                }
                if (bl) {
                    this.azL *= 2;
                }
                n9 = this.azL * 36;
                if (this.customFontManager.Lx()) {
                    n9 = n9 / 4 * 6;
                }
                this.azF = new float[n9];
                this.azR.clear();
                n10 = 0;
                n8 = 0;
                int n12 = n;
                int n13 = n2;
                int n14 = n3;
                String string = n03441_a.text.toLowerCase(Locale.ROOT);
                boolean bl5 = false;
                boolean bl6 = false;
                C01956_MW c01956_MW = C01956_MW.azS;
                C01956_MW c01956_MW2 = C01956_MW.azS;
                ArrayList<C01956_MW> arrayList = new ArrayList<C01956_MW>();
                C01949_MP.N02761_a n02761_a = c01949_MP.bJ(f4);
                int n15 = 0;
                int n16 = 0;
                while (n16 < n11) {
                    Pair<C02797_aCO, Integer> pair;
                    int n17;
                    if (c06439_K.boZ && n16 == c06439_K.bpc) {
                        bl4 = false;
                        if (c06439_K.bpa != null) {
                            n12 = c06439_K.bpa.getRed();
                            n13 = c06439_K.bpa.getGreen();
                            n14 = c06439_K.bpa.getBlue();
                        } else {
                            n14 = 255;
                            n13 = 255;
                            n12 = 255;
                        }
                    }
                    if ((n17 = n03441_a.text.codePointAt(n16)) == 167 && n16 < n11 - 1) {
                        n7 = string.codePointAt(n16 + 1);
                        int n18 = "0123456789abcdefklmnor".indexOf(n7);
                        if (n18 != -1) {
                            if (n18 < 16) {
                                if (c01956_MW != C01956_MW.azS) {
                                    c01956_MW.m(n4, n12, n13, n14);
                                    arrayList.add(c01956_MW);
                                    c01956_MW = C01956_MW.azS;
                                }
                                if (c01956_MW2 != C01956_MW.azS) {
                                    c01956_MW2.m(n4, n12, n13, n14);
                                    arrayList.add(c01956_MW2);
                                    c01956_MW2 = C01956_MW.azS;
                                }
                                int n19 = this.customFontManager.Lv()[n18];
                                n12 = n19 >> 16;
                                n13 = n19 >> 8 & 0xFF;
                                n14 = n19 & 0xFF;
                                c06439_K.bpa = new C06908_U(n19);
                                bl5 = false;
                                bl6 = false;
                                n10 = 0;
                                n8 = 0;
                            } else if (n18 == 16) {
                                n10 = 1;
                            } else if (n18 == 17) {
                                n8 |= 1;
                            } else if (n18 == 18) {
                                bl6 = true;
                            } else if (n18 == 19) {
                                bl5 = true;
                            } else if (n18 == 20) {
                                n8 |= 2;
                            } else {
                                if (c01956_MW != C01956_MW.azS) {
                                    c01956_MW.m(n4, n12, n13, n14);
                                    arrayList.add(c01956_MW);
                                    c01956_MW = C01956_MW.azS;
                                }
                                if (c01956_MW2 != C01956_MW.azS) {
                                    c01956_MW2.m(n4, n12, n13, n14);
                                    arrayList.add(c01956_MW2);
                                    c01956_MW2 = C01956_MW.azS;
                                }
                                bl5 = false;
                                bl6 = false;
                                n10 = 0;
                                n8 = 0;
                                n12 = n;
                                n13 = n2;
                                n14 = n3;
                            }
                        }
                        n16 += Character.charCount(n7) + Character.charCount(n17);
                        continue;
                    }
                    if (map != null && (pair = map.get(n16)) != null) {
                        C02797_aCO c02797_aCO;
                        c06439_K.bpb = c02797_aCO = pair.getA();
                        c06439_K.bpc = pair.getB();
                        this.azE |= c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA || c02797_aCO.bqV() == C02797_aCO.N03726_a.RAINBOW;
                        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
                            bl4 = true;
                        } else {
                            C06908_U c06908_U = c02797_aCO.Ay();
                            n12 = c06908_U.getRed();
                            n13 = c06908_U.getGreen();
                            n14 = c06908_U.getBlue();
                        }
                    }
                    if (bl4) {
                        C06908_U c06908_U = new C06908_U(C06910_W.getChromaColor((int)f2, (int)f3));
                        n12 = c06908_U.getRed();
                        n13 = c06908_U.getGreen();
                        n14 = c06908_U.getBlue();
                    }
                    C01945_ML c01945_ML = c01949_MP.d(n17, n8, f4);
                    float f5 = c01945_ML.Ps().getAdvance();
                    if (n10 != 0) {
                        c01945_ML = c01949_MP.e(n17, n8, f4);
                        this.azN = true;
                    }
                    if (n17 != 32) {
                        c01949_MP.a(c01945_ML);
                        if (!c01945_ML.isEmpty()) {
                            C07028_cc.N08618_a n08618_a;
                            int n20 = n15 * 36;
                            if (this.customFontManager.Lx()) {
                                n20 = n20 / 4 * 6;
                            }
                            if (bl) {
                                n20 *= 2;
                            }
                            int n21 = c01945_ML.Ps().PU();
                            int n22 = c01945_ML.Ps().PV();
                            int n23 = n6 + c01945_ML.Ps().PW();
                            int n24 = -c01945_ML.Ps().PX();
                            int n25 = c01949_MP.Px().getSize();
                            float f6 = c01945_ML.Pt();
                            float f7 = c01945_ML.Pt() + (float)n21;
                            float f8 = c01945_ML.Pu();
                            float f9 = c01945_ML.Pu() + (float)n22;
                            float f10 = this.azI + (this.azy + (float)n23) * this.azG;
                            float f11 = this.azI + (this.azy + (float)n23 + (float)n21) * this.azG;
                            float f12 = this.azJ + (this.azz + (float)n24) * this.azH;
                            float f13 = this.azJ + (this.azz + (float)n24 + (float)n22) * this.azH;
                            int n26 = C02524_XH.cx(f10);
                            int n27 = C02524_XH.cy(f11);
                            int n28 = C02524_XH.cx(f12);
                            int n29 = C02524_XH.cy(f13);
                            C07028_cc.N08618_a n08618_a2 = n08618_a = this.amy == null ? null : this.amy.W(n26, n28, n27 - n26, n29 - n28);
                            if (n08618_a != C07028_cc.cJf) {
                                if (n08618_a != null) {
                                    boolean bl7;
                                    boolean bl8 = n08618_a.getX() != n26;
                                    boolean bl9 = n08618_a.getWidth() != n27 - n26;
                                    boolean bl10 = n08618_a.getY() != n28;
                                    boolean bl11 = bl7 = n08618_a.getHeight() != n29 - n28;
                                    if (bl8 || bl10 || bl9 || bl7) {
                                        float f14 = bl8 ? (f7 - f6) * ((float)n08618_a.getX() - f10) / (f11 - f10) + f6 : f6;
                                        float f15 = bl9 ? (f7 - f6) * ((float)(n08618_a.getX() + n08618_a.getWidth()) - f10) / (f11 - f10) + f6 : f7;
                                        float f16 = bl10 ? (f9 - f8) * ((float)n08618_a.getY() - f12) / (f13 - f12) + f8 : f8;
                                        float f17 = bl7 ? (f9 - f8) * ((float)(n08618_a.getY() + n08618_a.getHeight()) - f12) / (f13 - f12) + f8 : f9;
                                        f6 = f14;
                                        f7 = f15;
                                        f8 = f16;
                                        f9 = f17;
                                        f10 = n08618_a.getX();
                                        f12 = n08618_a.getY();
                                        f11 = f10 + (float)n08618_a.getWidth();
                                        f13 = f12 + (float)n08618_a.getHeight();
                                    }
                                }
                                f6 /= (float)n25;
                                f7 /= (float)n25;
                                f8 /= (float)n25;
                                f9 /= (float)n25;
                                float f18 = (float)n12 / 255.0f;
                                float f19 = (float)n13 / 255.0f;
                                float f20 = (float)n14 / 255.0f;
                                float f21 = (float)n4 / 255.0f;
                                if (bl) {
                                    this.azF[n20++] = f10 + 1.0f;
                                    this.azF[n20++] = f12 + 1.0f;
                                    this.azF[n20++] = this.azK;
                                    this.azF[n20++] = f6;
                                    this.azF[n20++] = f8;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = f21;
                                    this.azF[n20++] = f10 + 1.0f;
                                    this.azF[n20++] = f13 + 1.0f;
                                    this.azF[n20++] = this.azK;
                                    this.azF[n20++] = f6;
                                    this.azF[n20++] = f9;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = f21;
                                    this.azF[n20++] = f11 + 1.0f;
                                    this.azF[n20++] = f13 + 1.0f;
                                    this.azF[n20++] = this.azK;
                                    this.azF[n20++] = f7;
                                    this.azF[n20++] = f9;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = f21;
                                    if (this.customFontManager.Lx()) {
                                        this.azF[n20++] = f11 + 1.0f;
                                        this.azF[n20++] = f13 + 1.0f;
                                        this.azF[n20++] = this.azK;
                                        this.azF[n20++] = f7;
                                        this.azF[n20++] = f9;
                                        this.azF[n20++] = 0.0f;
                                        this.azF[n20++] = 0.0f;
                                        this.azF[n20++] = 0.0f;
                                        this.azF[n20++] = f21;
                                    }
                                    this.azF[n20++] = f11 + 1.0f;
                                    this.azF[n20++] = f12 + 1.0f;
                                    this.azF[n20++] = this.azK;
                                    this.azF[n20++] = f7;
                                    this.azF[n20++] = f8;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = 0.0f;
                                    this.azF[n20++] = f21;
                                    if (this.customFontManager.Lx()) {
                                        this.azF[n20++] = f10 + 1.0f;
                                        this.azF[n20++] = f12 + 1.0f;
                                        this.azF[n20++] = this.azK;
                                        this.azF[n20++] = f6;
                                        this.azF[n20++] = f8;
                                        this.azF[n20++] = 0.0f;
                                        this.azF[n20++] = 0.0f;
                                        this.azF[n20++] = 0.0f;
                                        this.azF[n20++] = f21;
                                    }
                                }
                                this.azF[n20++] = f10;
                                this.azF[n20++] = f12;
                                this.azF[n20++] = this.azK;
                                this.azF[n20++] = f6;
                                this.azF[n20++] = f8;
                                this.azF[n20++] = f18;
                                this.azF[n20++] = f19;
                                this.azF[n20++] = f20;
                                this.azF[n20++] = f21;
                                this.azF[n20++] = f10;
                                this.azF[n20++] = f13;
                                this.azF[n20++] = this.azK;
                                this.azF[n20++] = f6;
                                this.azF[n20++] = f9;
                                this.azF[n20++] = f18;
                                this.azF[n20++] = f19;
                                this.azF[n20++] = f20;
                                this.azF[n20++] = f21;
                                this.azF[n20++] = f11;
                                this.azF[n20++] = f13;
                                this.azF[n20++] = this.azK;
                                this.azF[n20++] = f7;
                                this.azF[n20++] = f9;
                                this.azF[n20++] = f18;
                                this.azF[n20++] = f19;
                                this.azF[n20++] = f20;
                                this.azF[n20++] = f21;
                                if (this.customFontManager.Lx()) {
                                    this.azF[n20++] = f11;
                                    this.azF[n20++] = f13;
                                    this.azF[n20++] = this.azK;
                                    this.azF[n20++] = f7;
                                    this.azF[n20++] = f9;
                                    this.azF[n20++] = f18;
                                    this.azF[n20++] = f19;
                                    this.azF[n20++] = f20;
                                    this.azF[n20++] = f21;
                                }
                                this.azF[n20++] = f11;
                                this.azF[n20++] = f12;
                                this.azF[n20++] = this.azK;
                                this.azF[n20++] = f7;
                                this.azF[n20++] = f8;
                                this.azF[n20++] = f18;
                                this.azF[n20++] = f19;
                                this.azF[n20++] = f20;
                                this.azF[n20++] = f21;
                                if (this.customFontManager.Lx()) {
                                    this.azF[n20++] = f10;
                                    this.azF[n20++] = f12;
                                    this.azF[n20++] = this.azK;
                                    this.azF[n20++] = f6;
                                    this.azF[n20++] = f8;
                                    this.azF[n20++] = f18;
                                    this.azF[n20++] = f19;
                                    this.azF[n20++] = f20;
                                    this.azF[n20] = f21;
                                }
                                ++n15;
                            } else {
                                ++this.azM;
                                if (bl) {
                                    ++this.azM;
                                }
                            }
                        } else {
                            float f22 = (float)n02761_a.PA() / 7.0f;
                            ++this.azM;
                            if (bl) {
                                ++this.azM;
                            }
                            char[] cArray = new char[4];
                            int n30 = 0;
                            if (n10 != 0) {
                                cArray[0] = 167;
                                cArray[1] = 107;
                                n30 += 2;
                            }
                            n30 += Character.toChars(n17, cArray, n30);
                            String string2 = new String(cArray, 0, n30);
                            if (bl) {
                                this.azR.add(new N02768_a(string2, f22, this.azy + (float)n6 + 1.0f, this.azz - (float)n02761_a.PA() + 1.0f, C06910_W.S(n4, 0, 0, 0), null));
                            }
                            this.azR.add(new N02768_a(string2, f22, this.azy + (float)n6, this.azz - (float)n02761_a.PA(), C06910_W.S(n4, n12, n13, n14), null));
                            f5 = (float)C05125_db.minecraft.UP().cq(string2) * f22;
                        }
                    }
                    if (bl5) {
                        if (c01956_MW != C01956_MW.azS) {
                            c01956_MW.bK(f5);
                        } else {
                            float f23 = n02761_a.PC();
                            float f24 = n02761_a.getUnderlineThickness();
                            if (f24 > 0.0f) {
                                f24 = Math.max(1.0f, f24);
                                float f25 = this.azz - f23 - f24 * 0.5f;
                                float f26 = f25 + f24;
                                float f27 = this.azy + (float)n6;
                                float f28 = f27 + f5;
                                c01956_MW = new C01956_MW(f25, f26, f27, f28);
                            }
                        }
                    }
                    if (bl6) {
                        if (c01956_MW2 != C01956_MW.azS) {
                            c01956_MW2.bK(f5);
                        } else {
                            float f29 = (float)n02761_a.PA() * 0.5f;
                            float f30 = n02761_a.getUnderlineThickness();
                            if (f30 > 0.0f) {
                                f30 = Math.max(1.0f, f30);
                                float f31 = this.azz - f29 - f30 * 0.5f;
                                float f32 = f31 + f30;
                                float f33 = this.azy + (float)n6;
                                float f34 = f33 + f5;
                                c01956_MW2 = new C01956_MW(f31, f32, f33, f34);
                            }
                        }
                    }
                    n6 = (int)((float)n6 + f5);
                    n16 += Character.charCount(n17);
                }
                if (c01956_MW != C01956_MW.azS) {
                    c01956_MW.m(n4, n12, n13, n14);
                    arrayList.add(c01956_MW);
                }
                if (c01956_MW2 != C01956_MW.azS) {
                    c01956_MW2.m(n4, n12, n13, n14);
                    arrayList.add(c01956_MW2);
                }
                this.azP = arrayList.size();
                n9 = this.azP * 36;
                if (this.customFontManager.Lx()) {
                    n9 = n9 / 4 * 6;
                }
                this.azO = new float[n9];
                this.azQ = 0;
                n16 = 0;
                if (arrayList.isEmpty()) continue;
                C01945_ML c01945_ML = c01949_MP.Py();
                n7 = c01949_MP.Px().getSize();
                for (C01956_MW c01956_MW3 : arrayList) {
                    if (c01956_MW3.a(this.customFontManager, c01945_ML, this.amy, this.azO, n16, this.azI, this.azJ, this.azK, this.azG, this.azH, n7)) {
                        ++n16;
                        continue;
                    }
                    ++this.azQ;
                }
            }
            this.width = n6;
            return true;
        }
        return false;
    }

    public int PE() {
        return this.azL - this.azM;
    }

    public float[] PF() {
        return this.azF;
    }

    public int PG() {
        return this.azP - this.azQ;
    }

    public float[] PH() {
        return this.azO;
    }

    public boolean PI() {
        return this.azN;
    }

    public float getWidth() {
        return this.width;
    }

    public void aq(int n, int n2) {
        int n3;
        int n4;
        if (this.azF != null) {
            n4 = this.azF.length;
            for (n3 = 0; n3 < n4; ++n3) {
                if (n3 % 9 != 3 && n3 % 9 != 4) continue;
                this.azF[n3] = this.azF[n3] * (float)n / (float)n2;
            }
        }
        if (this.azO != null) {
            n4 = this.azO.length;
            for (n3 = 0; n3 < n4; ++n3) {
                if (n3 % 9 != 3 && n3 % 9 != 4) continue;
                this.azO[n3] = this.azO[n3] * (float)n / (float)n2;
            }
        }
    }

    public void PJ() {
        float f2;
        boolean bl;
        if (this.azR.isEmpty()) {
            return;
        }
        C06920_aF.glPushMatrix();
        C06920_aF.identity();
        if (this.amy != null) {
            C07028_cc.V(this.amy.getX(), this.amy.getY(), this.amy.getWidth(), this.amy.getHeight());
        }
        C06920_aF.glTranslatef(this.azI, this.azJ, (bl = C05125_db.getInstance().fr().is1_17AndUp()) ? 1000.0f : this.azK);
        if (bl) {
            int n = C05125_db.minecraft.getGameSettings().ahp();
            int n2 = C05125_db.minecraft.UI();
            int n3 = C05125_db.minecraft.UJ();
            for (f2 = 1.0f; f2 != (float)n && f2 < (float)n2 && f2 < (float)n3 && (float)n2 / (f2 + 1.0f) >= 320.0f && (float)n3 / (f2 + 1.0f) >= 240.0f; f2 += 1.0f) {
            }
            if (C05125_db.minecraft.isUnicode() && f2 % 2.0f != 0.0f) {
                f2 += 1.0f;
            }
        }
        C06920_aF.glScalef(this.azG / f2, this.azH / f2, 1.0f);
        for (N02768_a n02768_a : this.azR) {
            n02768_a.render();
        }
        if (this.amy != null) {
            C07028_cc.bCZ();
        }
        C06920_aF.glPopMatrix();
    }

    private static class N02768_a {
        private final String string;
        private final float scale;
        private final float x;
        private final float y;
        private final int color;

        private N02768_a(String string, float f2, float f3, float f4, int n) {
            this.string = string;
            this.scale = f2;
            this.x = f3;
            this.y = f4;
            this.color = n;
        }

        private void render() {
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslatef(this.x, this.y, 0.0f);
            C06920_aF.glScalef(this.scale, this.scale, 1.0f);
            C05125_db.minecraft.UP().c(this.string, 0.0f, 0.0f, this.color, false);
            C06920_aF.glPopMatrix();
        }

        /* synthetic */ N02768_a(String string, float f2, float f3, float f4, int n, C01955_MV c01955_MV) {
            this(string, f2, f3, f4, n);
        }
    }
}

