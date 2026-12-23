/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01988_NB;
import net.badlion.a.C02550_Xh;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C03906_afb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07056_h;

final class C01990_ND
implements C02550_Xh<C01988_NB> {
    C01990_ND() {
    }

    public void i(C01988_NB c01988_NB) {
        c01988_NB.aBQ = false;
        c01988_NB.aBR = 0.0f;
        c01988_NB.aBS = false;
        c01988_NB.aBT = 0.0f;
        c01988_NB.aBU = 0.0f;
        c01988_NB.aBV = 0.0f;
        c01988_NB.aBW = 0.0f;
        if (C01988_NB.d(c01988_NB)) {
            String string = C01988_NB.e(c01988_NB).ajq();
            c01988_NB.aBZ = Math.max(0, string.indexOf(C03906_afb.getSelfName()) - 1);
            c01988_NB.aCa = c01988_NB.aBZ + C03906_afb.getSelfName().length();
        } else {
            c01988_NB.aCa = -1;
            c01988_NB.aBZ = -1;
        }
        c01988_NB.aCb = 0;
    }

    @Override
    public boolean a(int n, C02564_Xv c02564_Xv, C01988_NB c01988_NB) {
        int n2;
        boolean bl = c02564_Xv.ajS();
        boolean bl2 = c02564_Xv.ajR();
        boolean bl3 = c02564_Xv.ajQ();
        boolean bl4 = c02564_Xv.isItalic();
        boolean bl5 = c02564_Xv.isBold();
        if (bl2) {
            if (!c01988_NB.aBQ) {
                c01988_NB.aBR = c01988_NB.aBW;
            }
            c01988_NB.aBQ = true;
        } else if (c01988_NB.aBQ) {
            c01988_NB.aBQ = false;
            C01988_NB.a(c01988_NB, c01988_NB.aBR, c01988_NB.aBW, (int)C01988_NB.f(c01988_NB), C01988_NB.c(c01988_NB));
        }
        if (bl3) {
            if (!c01988_NB.aBS) {
                c01988_NB.aBT = c01988_NB.aBW;
            }
            c01988_NB.aBS = true;
        } else if (c01988_NB.aBS) {
            c01988_NB.aBS = false;
            C01988_NB.b(c01988_NB, c01988_NB.aBT, c01988_NB.aBW, (int)C01988_NB.f(c01988_NB), C01988_NB.c(c01988_NB));
        }
        if (c01988_NB.aCb >= c01988_NB.aBZ && c01988_NB.aCb < c01988_NB.aCa) {
            C01988_NB.b(c01988_NB, C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().awK().brd() | 0xFF000000);
            C01988_NB.c(c01988_NB, C01988_NB.g(c01988_NB));
        } else if (c02564_Xv.hasColor()) {
            n2 = c02564_Xv.getColor();
            C01988_NB.b(c01988_NB, n2 | 0xFF000000);
            C01988_NB.c(c01988_NB, n2 | 0xFF000000);
        } else {
            C01988_NB.b(c01988_NB, C01988_NB.h(c01988_NB));
            C01988_NB.c(c01988_NB, C01988_NB.h(c01988_NB));
        }
        int n3 = n2 = n == 32 ? 1 : 0;
        if (n2 != 0 && C01988_NB.aBz) {
            c01988_NB.aBW += 4.0f;
            if (bl5) {
                c01988_NB.aBW += 1.0f;
            }
        } else if (n2 != 0) {
            c01988_NB.aBW += C05125_db.badlionFontRenderer.x(n);
            if (bl5) {
                c01988_NB.aBW += c01988_NB.aBY;
            }
        } else {
            int n4;
            int n5;
            int n6 = C07056_h.ib(n);
            if (n6 == -1) {
                float f = C01988_NB.a(c01988_NB, new String(Character.toChars(n)), n, c01988_NB.aBW + C01988_NB.a(c01988_NB), (int)C01988_NB.f(c01988_NB), C01988_NB.c(c01988_NB), c02564_Xv);
                if (bl5) {
                    f += c01988_NB.aBY;
                }
                c01988_NB.aBW += f;
                ++c01988_NB.aCb;
                return true;
            }
            if (bl) {
                C01988_NB.a(c01988_NB, true);
                n5 = (int)C05125_db.badlionFontRenderer.x(n6);
                while (n5 != (int)C05125_db.badlionFontRenderer.x(n4 = C01988_NB.QJ().nextInt("\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".length()))) {
                }
                n6 = n4;
            }
            if (C01988_NB.c(c01988_NB)) {
                for (n5 = 1; n5 < (bl5 ? 3 : 2); ++n5) {
                    n4 = C01988_NB.g(c01988_NB);
                    C01988_NB.b(c01988_NB, (n4 & 0xFCFCFC) >> 2 | n4 & 0xFF000000);
                    C01988_NB c01988_NB2 = c01988_NB;
                    C01988_NB.a(c01988_NB2, C01988_NB.f(c01988_NB2) + 1.0f);
                    C01988_NB.b(c01988_NB, 0.001f);
                    C01988_NB.a(c01988_NB, n6, bl4, c01988_NB.aBW + 1.0f + (n5 == 2 ? c01988_NB.aBY : 0.0f), c01988_NB.aBX);
                    C01988_NB.b(c01988_NB, 0.0f);
                    C01988_NB.b(c01988_NB, n4);
                    c01988_NB2 = c01988_NB;
                    C01988_NB.a(c01988_NB2, C01988_NB.f(c01988_NB2) - 1.0f);
                }
            }
            float f = C01988_NB.a(c01988_NB, n6, bl4, c01988_NB.aBW, c01988_NB.aBX);
            ++c01988_NB.aCb;
            if (bl5) {
                C01988_NB.a(c01988_NB, n6, bl4, c01988_NB.aBW + c01988_NB.aBY, c01988_NB.aBX);
                f += c01988_NB.aBY;
            }
            c01988_NB.aBW += f;
        }
        return true;
    }

    public void j(C01988_NB c01988_NB) {
        if (c01988_NB.aBQ) {
            C01988_NB.a(c01988_NB, c01988_NB.aBR, c01988_NB.aBW, (int)C01988_NB.f(c01988_NB), C01988_NB.c(c01988_NB));
        }
        if (c01988_NB.aBS) {
            C01988_NB.b(c01988_NB, c01988_NB.aBT, c01988_NB.aBW, (int)C01988_NB.f(c01988_NB), C01988_NB.c(c01988_NB));
        }
        C01988_NB.b(c01988_NB, C01988_NB.h(c01988_NB));
        C01988_NB.c(c01988_NB, C01988_NB.h(c01988_NB));
    }

    @Override
    public /* synthetic */ void n(Object object) {
        this.j((C01988_NB)object);
    }

    @Override
    public /* synthetic */ void o(Object object) {
        this.i((C01988_NB)object);
    }
}

