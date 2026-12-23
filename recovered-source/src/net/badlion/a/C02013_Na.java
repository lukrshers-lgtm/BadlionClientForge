/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01841_KN;
import net.badlion.a.C01945_ML;
import net.badlion.a.C01947_MN;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01949_MP;
import net.badlion.a.C01956_MW;
import net.badlion.a.C02014_Nb;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;

public class C02013_Na {
    private final C01841_KN customFontManager;
    private C02555_Xm qE = C06942_ab.bBb();
    private float azy;
    private float azz;
    private float[] azF;
    private float azG;
    private float azH;
    private float azI;
    private float azJ;
    private float azK;
    private int azL = 0;
    private int azM;
    private int aAg;
    private boolean azN;
    private float[] azO;
    private int azP;
    private int azQ;
    private final List<N02852_a> azR;

    public C02013_Na(C01841_KN c01841_KN, C01949_MP c01949_MP, float f2, C02555_Xm c02555_Xm, float f3, float f4, C02797_aCO c02797_aCO, boolean bl) {
        this.customFontManager = c01841_KN;
        this.azR = new ArrayList<N02852_a>();
        this.azN = false;
        this.a(c01949_MP, f2, c02555_Xm, f3, f4, c02797_aCO, true, bl);
    }

    private boolean PD() {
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
        return bl;
    }

    public boolean a(C01949_MP c01949_MP, float f2, C02555_Xm c02555_Xm, float f3, float f4, C02797_aCO c02797_aCO, boolean bl, boolean bl2) {
        boolean bl3 = this.PD();
        f3 = Math.round(f3);
        f4 = Math.round(f4);
        int n = C06910_W.c(c02797_aCO.Ay());
        if (c02797_aCO.bqW() || this.azy != f3 || this.azz != f4 || bl3 || bl || this.aAg != n || !this.qE.equals(c02555_Xm)) {
            int n2;
            int n3;
            int n4;
            int n5;
            int n6;
            this.aAg = n;
            this.qE = c02555_Xm;
            this.azL = 0;
            this.azM = 0;
            for (C02555_Xm.N03441_a n03441_a : c02555_Xm) {
                n6 = n03441_a.text.codePointCount(0, n03441_a.text.length());
                for (n4 = 0; n4 < n6; n4 += Character.charCount(n5)) {
                    n5 = n03441_a.text.codePointAt(n4);
                    if (n5 == 167 && n4 < n6 - 1) {
                        n3 = n03441_a.text.codePointAt(n4 + 1);
                        n4 += Character.charCount(n3);
                        continue;
                    }
                    if (n5 == 32) continue;
                    ++this.azL;
                }
            }
            int n7 = this.azL * 36;
            this.azF = new float[n7];
            this.azR.clear();
            this.azy = f3;
            this.azz = f4;
            boolean bl4 = false;
            n6 = 0;
            n4 = n;
            n5 = 0;
            n3 = 0;
            C01956_MW c01956_MW = C01956_MW.azS;
            C01956_MW c01956_MW2 = C01956_MW.azS;
            ArrayList<C01956_MW> arrayList = new ArrayList<C01956_MW>();
            int n8 = 0;
            int n9 = 0;
            float f5 = Math.max((float)C02524_XH.cx(this.azH * 2.0f) / 2.0f, 1.0f);
            float f6 = f5 * (float)C01947_MN.ayR;
            float f7 = c01949_MP.a(f6, C01948_MO.ASCENT);
            C01949_MP.N02761_a n02761_a = c01949_MP.bJ(f6);
            float f8 = f2 /= f5;
            int n10 = 0;
            int n11 = c02555_Xm.ajq().length();
            for (Object object : c02555_Xm) {
                n2 = ((C02555_Xm.N03441_a)object).text.codePointCount(0, ((C02555_Xm.N03441_a)object).text.length());
                String string = ((C02555_Xm.N03441_a)object).text.toLowerCase(Locale.ROOT);
                int n12 = 0;
                while (n12 < n2) {
                    float f9;
                    float f10;
                    int n13 = ((C02555_Xm.N03441_a)object).text.codePointAt(n12);
                    if (c02797_aCO.bqV() != C02797_aCO.N03726_a.GRADIENT && n13 == 167 && n12 < n2 - 1) {
                        int n14 = string.codePointAt(n12 + 1);
                        int n15 = "0123456789abcdefklmnor".indexOf(n14);
                        if (n15 != -1) {
                            if (n15 < 16) {
                                if (c01956_MW != C01956_MW.azS) {
                                    c01956_MW.setColor(n4);
                                    arrayList.add(c01956_MW);
                                    c01956_MW = C01956_MW.azS;
                                }
                                if (c01956_MW2 != C01956_MW.azS) {
                                    c01956_MW2.setColor(n4);
                                    arrayList.add(c01956_MW2);
                                    c01956_MW2 = C01956_MW.azS;
                                }
                                n4 = this.customFontManager.Lv()[n15];
                                n5 = 0;
                                n3 = 0;
                                bl4 = false;
                                n6 = 0;
                            } else if (n15 == 16) {
                                bl4 = true;
                            } else if (n15 == 17) {
                                n6 |= 1;
                            } else if (n15 == 18) {
                                n3 = 1;
                            } else if (n15 == 19) {
                                n5 = 1;
                            } else if (n15 == 20) {
                                n6 |= 2;
                            } else {
                                if (c01956_MW != C01956_MW.azS) {
                                    c01956_MW.setColor(n4);
                                    arrayList.add(c01956_MW);
                                    c01956_MW = C01956_MW.azS;
                                }
                                if (c01956_MW2 != C01956_MW.azS) {
                                    c01956_MW2.setColor(n4);
                                    arrayList.add(c01956_MW2);
                                    c01956_MW2 = C01956_MW.azS;
                                }
                                n5 = 0;
                                n3 = 0;
                                bl4 = false;
                                n6 = 0;
                                n4 = n;
                            }
                        }
                        n12 += Character.charCount(n14) + Character.charCount(n13);
                        continue;
                    }
                    C01945_ML c01945_ML = c01949_MP.d(n13, n6, f6);
                    float f11 = c01945_ML.Ps().getAdvance();
                    if (bl4) {
                        c01945_ML = c01949_MP.e(n13, n6, f6);
                        this.azN = true;
                    }
                    if (n13 != 32) {
                        c01949_MP.a(c01945_ML);
                        int n16 = n4;
                        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
                            n16 = c02797_aCO.Y(n10++, n11 - 1);
                        }
                        if (!c01945_ML.isEmpty()) {
                            int n17 = n8 * 36;
                            int n18 = c01945_ML.Ps().PU();
                            int n19 = c01945_ML.Ps().PV();
                            f10 = (float)(n9 + c01945_ML.Ps().PW()) * f8 - 1.0f;
                            f9 = ((float)(-c01945_ML.Ps().PX()) + f7) * f8 - 2.0f;
                            int n20 = c01949_MP.Px().getSize();
                            float f12 = c01945_ML.Pt() / (float)n20;
                            float f13 = (c01945_ML.Pt() + (float)n18) / (float)n20;
                            float f14 = c01945_ML.Pu() / (float)n20;
                            float f15 = (c01945_ML.Pu() + (float)n19) / (float)n20;
                            float f16 = (float)(n16 >> 16 & 0xFF) / 255.0f;
                            float f17 = (float)(n16 >> 8 & 0xFF) / 255.0f;
                            float f18 = (float)(n16 & 0xFF) / 255.0f;
                            this.azF[n17++] = this.azI + (this.azy + f10) * this.azG;
                            this.azF[n17++] = this.azJ + (this.azz + f9) * this.azH;
                            this.azF[n17++] = this.azK;
                            this.azF[n17++] = f12;
                            this.azF[n17++] = f14;
                            this.azF[n17++] = f16;
                            this.azF[n17++] = f17;
                            this.azF[n17++] = f18;
                            this.azF[n17++] = 1.0f;
                            this.azF[n17++] = this.azI + (this.azy + f10) * this.azG;
                            this.azF[n17++] = this.azJ + (this.azz + f9 + (float)n19 * f8) * this.azH;
                            this.azF[n17++] = this.azK;
                            this.azF[n17++] = f12;
                            this.azF[n17++] = f15;
                            this.azF[n17++] = f16;
                            this.azF[n17++] = f17;
                            this.azF[n17++] = f18;
                            this.azF[n17++] = 1.0f;
                            this.azF[n17++] = this.azI + (this.azy + f10 + (float)n18 * f8) * this.azG;
                            this.azF[n17++] = this.azJ + (this.azz + f9 + (float)n19 * f8) * this.azH;
                            this.azF[n17++] = this.azK;
                            this.azF[n17++] = f13;
                            this.azF[n17++] = f15;
                            this.azF[n17++] = f16;
                            this.azF[n17++] = f17;
                            this.azF[n17++] = f18;
                            this.azF[n17++] = 1.0f;
                            this.azF[n17++] = this.azI + (this.azy + f10 + (float)n18 * f8) * this.azG;
                            this.azF[n17++] = this.azJ + (this.azz + f9) * this.azH;
                            this.azF[n17++] = this.azK;
                            this.azF[n17++] = f13;
                            this.azF[n17++] = f14;
                            this.azF[n17++] = f16;
                            this.azF[n17++] = f17;
                            this.azF[n17++] = f18;
                            this.azF[n17] = 1.0f;
                            ++n8;
                        } else {
                            ++this.azM;
                            char[] cArray = new char[4];
                            int n21 = 0;
                            if (bl4) {
                                cArray[0] = 167;
                                cArray[1] = 107;
                                n21 += 2;
                            }
                            n21 += Character.toChars(n13, cArray, n21);
                            String string2 = new String(cArray, 0, n21);
                            this.azR.add(new N02852_a(string2, f3 + (float)n9 * f8, f4, n16, null));
                            f11 = (float)C05125_db.minecraft.UP().cq(string2) / f8;
                        }
                    }
                    if (n5 != 0) {
                        if (c01956_MW != C01956_MW.azS) {
                            c01956_MW.bK(f11 * f8);
                        } else {
                            float f19 = n02761_a.PC();
                            float f20 = n02761_a.getUnderlineThickness();
                            if (f20 > 0.0f) {
                                f20 = Math.max(1.0f, f20);
                                float f21 = this.azz + (f7 - f19 - f20 * 0.5f) * f8 - 2.0f;
                                float f22 = f21 + f20 * f8;
                                f10 = this.azy + (float)n9 * f8 - 1.0f;
                                f9 = f10 + f11 * f8;
                                c01956_MW = new C01956_MW(f21, f22, f10, f9);
                            }
                        }
                    }
                    if (n3 != 0) {
                        if (c01956_MW2 != C01956_MW.azS) {
                            c01956_MW2.bK(f11 * f8);
                        } else {
                            float f23 = (float)n02761_a.PA() * 0.5f;
                            float f24 = n02761_a.getUnderlineThickness();
                            if (f24 > 0.0f) {
                                f24 = Math.max(1.0f, f24);
                                float f25 = this.azz + (f7 - f23 - f24 * 0.5f) * f8 - 2.0f;
                                float f26 = f25 + f24 * f8;
                                f10 = this.azy + (float)n9 * f8 - 1.0f;
                                f9 = f10 + f11 * f8;
                                c01956_MW2 = new C01956_MW(f25, f26, f10, f9);
                            }
                        }
                    }
                    n9 = (int)((float)n9 + f11);
                    n12 += Character.charCount(n13);
                }
                if (c01956_MW != C01956_MW.azS) {
                    c01956_MW.setColor(n4);
                    arrayList.add(c01956_MW);
                }
                if (c01956_MW2 == C01956_MW.azS) continue;
                c01956_MW2.setColor(n4);
                arrayList.add(c01956_MW2);
            }
            this.azP = arrayList.size();
            n7 = this.azP * 36;
            this.azO = new float[n7];
            this.azQ = 0;
            int n22 = 0;
            if (!arrayList.isEmpty()) {
                Object object;
                object = c01949_MP.Py();
                n2 = c01949_MP.Px().getSize();
                for (C01956_MW c01956_MW3 : arrayList) {
                    if (c01956_MW3.a(this.customFontManager, (C01945_ML)object, null, this.azO, n22, this.azI, this.azJ, this.azK, this.azG, this.azH, n2)) {
                        ++n22;
                        continue;
                    }
                    ++this.azQ;
                }
            }
            return true;
        }
        return false;
    }

    public boolean PI() {
        return this.azN;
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
        if (this.azR.isEmpty()) {
            return;
        }
        C05125_db.iW.aet();
        C05125_db.iW.s(this.azI, this.azJ, this.azK);
        C05125_db.iW.r(this.azG, this.azH, 1.0f);
        for (N02852_a n02852_a : this.azR) {
            n02852_a.render();
        }
        C05125_db.iW.aeu();
    }

    private static class N02852_a {
        private final String string;
        private final float x;
        private final float y;
        private final int color;

        private N02852_a(String string, float f2, float f3, int n) {
            this.string = string;
            this.x = f2;
            this.y = f3;
            this.color = n;
        }

        private void render() {
            C05125_db.iW.aet();
            C05125_db.iW.s(this.x, this.y, 0.0f);
            C05125_db.minecraft.UP().c(this.string, 0.0f, 0.0f, this.color, false);
            C05125_db.iW.aeu();
        }

        /* synthetic */ N02852_a(String string, float f2, float f3, int n, C02014_Nb c02014_Nb) {
            this(string, f2, f3, n);
        }
    }
}

