/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C02105_PM;

public class C02104_PL {
    private final List<C02105_PM> aGv = new ArrayList<C02105_PM>();
    private final int aGw;
    private final int aGx;
    private int width;
    private int height;

    public C02104_PL(int n, int n2, int n3, int n4) {
        this.aGw = n3;
        this.aGx = n4;
        this.width = n;
        this.height = n2;
        this.aGv.add(new C02105_PM(0, 0, this.width, this.height));
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public C02105_PM aF(int n, int n2) {
        C02105_PM c02105_PM;
        int n3 = this.a(this.aGv, new C02105_PM(0, 0, n, n2));
        while (true) {
            if (n3 >= this.aGv.size()) {
                return this.aG(n, n2);
            }
            c02105_PM = this.aGv.get(n3);
            if (c02105_PM.getWidth() >= n && c02105_PM.getHeight() >= n2) break;
            ++n3;
        }
        while (c02105_PM.getWidth() != n || c02105_PM.getHeight() != n2) {
            n3 = this.I(n3, n, n2);
            c02105_PM = this.aGv.get(n3);
        }
        return this.aGv.remove(n3);
    }

    private int I(int n, int n2, int n3) {
        C02105_PM c02105_PM;
        C02105_PM c02105_PM2;
        if ((c02105_PM2 = this.aGv.remove(n--)).getWidth() - n2 < c02105_PM2.getHeight() - n3) {
            c02105_PM = new C02105_PM(c02105_PM2.getX(), c02105_PM2.getY() + n3, c02105_PM2.getWidth(), c02105_PM2.getHeight() - n3);
            c02105_PM2 = new C02105_PM(c02105_PM2.getX(), c02105_PM2.getY(), c02105_PM2.getWidth(), n3);
        } else {
            c02105_PM = new C02105_PM(c02105_PM2.getX() + n2, c02105_PM2.getY(), c02105_PM2.getWidth() - n2, c02105_PM2.getHeight());
            c02105_PM2 = new C02105_PM(c02105_PM2.getX(), c02105_PM2.getY(), n2, c02105_PM2.getHeight());
        }
        List<C02105_PM> list = this.aGv.subList(0, n + 1);
        list.add(this.a(list, c02105_PM), c02105_PM);
        int n4 = this.a(list, c02105_PM2);
        list.add(n4, c02105_PM2);
        return n4;
    }

    private C02105_PM aG(int n, int n2) {
        if (this.width + n <= this.aGw && n2 <= this.aGx) {
            if (this.height > 0) {
                if (this.height > n2) {
                    this.aGv.add(new C02105_PM(this.width, n2, n, this.height - n2));
                } else if (this.height < n2) {
                    this.aGv.add(new C02105_PM(0, this.height, this.width, n2 - this.height));
                }
            }
            int n3 = this.width;
            this.width += n;
            this.height = Math.max(this.height, n2);
            return new C02105_PM(n3, 0, n, n2);
        }
        if (n <= this.aGw && this.height + n2 <= this.aGx) {
            if (this.width > 0) {
                if (this.width > n) {
                    this.aGv.add(new C02105_PM(n, this.height, this.width - n, n2));
                } else if (this.width < n) {
                    this.aGv.add(new C02105_PM(this.width, 0, n - this.width, this.height));
                }
            }
            int n4 = this.height;
            this.height += n2;
            this.width = Math.max(this.width, n);
            return new C02105_PM(0, n4, n, n2);
        }
        return null;
    }

    private int a(List<C02105_PM> list, C02105_PM c02105_PM) {
        int n = Collections.binarySearch(list, c02105_PM);
        if (n < 0) {
            n = -(n + 1);
        }
        return n;
    }

    public void reset() {
        this.aGv.clear();
        this.width = 0;
        this.height = 0;
    }
}

