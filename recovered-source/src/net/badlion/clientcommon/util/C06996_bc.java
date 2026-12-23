/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C05125_db;

public class C06996_bc
implements Iterator<String> {
    private final float agb;
    private final float cGA;
    private final String text;
    private final float azA;
    private final C01953_MT azx;
    private final boolean cGB;
    private int cGC;
    private String cGD;

    public C06996_bc(float f2, C01953_MT c01953_MT, String string, float f3, float f4) {
        this(f2, c01953_MT, string, f3, f4, false);
    }

    public C06996_bc(float f2, C01953_MT c01953_MT, String string, float f3, float f4, boolean bl) {
        this.agb = f3;
        this.cGA = f4;
        this.text = string;
        this.azA = f2;
        this.azx = c01953_MT;
        this.cGB = bl;
        this.cGD = "";
    }

    @Override
    public boolean hasNext() {
        return this.cGC < this.text.length();
    }

    @Override
    public String next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        return this.bBN();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }

    private String bBN() {
        String string;
        boolean bl;
        int n;
        int n2;
        block16: {
            float f2 = this.cGA;
            int n3 = n2 = this.cGC;
            n = n2;
            int n4 = -1;
            int n5 = -1;
            bl = false;
            string = this.cGD;
            while (true) {
                if (this.cGC >= this.text.length()) {
                    n = this.text.length();
                    break block16;
                }
                char c2 = this.text.charAt(this.cGC);
                if (n5 != -1) {
                    if (c2 != '\u0378') {
                        ++this.cGC;
                        continue;
                    }
                    n5 = -1;
                    if ((f2 += 30.0f) <= this.agb) {
                        n3 = ++this.cGC;
                        continue;
                    }
                } else {
                    if (c2 == '\u0378') {
                        n3 = this.cGC;
                        n5 = this.cGC++;
                        continue;
                    }
                    if (c2 == '\n') break block16;
                    if (c2 == '\u00a7' && this.text.length() > this.cGC + 1) {
                        this.cGC += 2;
                        continue;
                    }
                    f2 += this.f(c2);
                }
                if (Character.isWhitespace(c2)) {
                    n3 = this.cGC + 1;
                } else if (n4 != -1) {
                    if (f2 > this.agb) {
                        if (n3 == n2) {
                            bl = this.d(f2, n4);
                        } else {
                            this.cGC = n3;
                        }
                        n = this.cGC;
                        break block16;
                    }
                } else {
                    n4 = this.cGC;
                }
                ++this.cGC;
                if (this.cGC >= this.text.length()) break;
            }
            n = this.text.length();
        }
        if (n == n2) {
            n = this.cGC++;
        }
        String string2 = string + this.text.substring(n2, n) + (bl ? "-" : "");
        this.cGD = C02489_WZ.getLastColors(string2);
        return string2;
    }

    private boolean d(float f2, int n) {
        if (this.text.charAt(this.cGC - 1) == '\u0378') {
            return false;
        }
        f2 += this.f('-');
        boolean bl = false;
        while (this.cGC > n) {
            if (this.bBO()) {
                --this.cGC;
            } else {
                if (bl) break;
                if ((f2 -= this.f(this.text.charAt(this.cGC))) <= this.agb) {
                    bl = true;
                }
            }
            --this.cGC;
        }
        ++this.cGC;
        return true;
    }

    private boolean bBO() {
        if (this.cGC == 0) {
            return false;
        }
        return this.text.charAt(this.cGC - 1) == '\u00a7';
    }

    private float f(char c2) {
        if (this.cGB) {
            int n = C05125_db.minecraft.UP().h(c2);
            float f2 = C05125_db.minecraft.UP().abV();
            int n2 = Math.round(this.azA / f2);
            return n * n2;
        }
        return C05125_db.customFontManager.a(this.azx, this.azA, c2);
    }
}

