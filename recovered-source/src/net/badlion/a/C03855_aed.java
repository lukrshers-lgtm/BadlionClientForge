/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import net.badlion.a.C02358_UA;
import net.badlion.a.C03856_aee;
import net.badlion.a.C03857_aef;

public class C03855_aed {
    private final ByteBuffer aYg;
    private final int scale;
    private final C03856_aee[] aYh;
    private C02358_UA aYi;
    private boolean aaf;

    public C03855_aed(ByteBuffer byteBuffer, int n) {
        this.scale = n;
        this.aYg = byteBuffer;
        this.aYh = new C03856_aee[1847296 / n / n];
    }

    public int a(int n, int n2, int n3, int n4, C02358_UA c02358_UA) {
        this.aYi = c02358_UA;
        this.aaf = c02358_UA == C02358_UA.DOWN || c02358_UA == C02358_UA.EAST || c02358_UA == C02358_UA.SOUTH;
        Arrays.fill(this.aYh, null);
        ArrayList<C03856_aee> arrayList = new ArrayList<C03856_aee>();
        for (int i = 0; i < n; ++i) {
            int n5 = i + n2;
            C03856_aee c03856_aee2 = this.et(n5);
            this.a(c03856_aee2, n3, n4);
            arrayList.add(c03856_aee2);
        }
        for (C03856_aee c03856_aee3 : arrayList) {
            if (c03856_aee3.removed) continue;
            this.a(c03856_aee3);
        }
        arrayList.removeIf(c03856_aee -> c03856_aee.removed);
        this.aYg.position(n2 * 10 * 4);
        for (C03856_aee c03856_aee4 : arrayList) {
            this.b(c03856_aee4);
        }
        return arrayList.size();
    }

    private void a(C03856_aee c03856_aee) {
        boolean bl;
        ArrayList<C03856_aee> arrayList;
        c03856_aee.aYr = true;
        while (c03856_aee.d(c03856_aee.aYo)) {
            c03856_aee = c03856_aee.aYo;
        }
        ArrayList<C03856_aee> arrayList2 = new ArrayList<C03856_aee>();
        ArrayList<C03856_aee> arrayList3 = new ArrayList<C03856_aee>();
        arrayList2.add(c03856_aee.aYp);
        arrayList3.add(c03856_aee.aYq);
        while (c03856_aee.d(c03856_aee.aYn)) {
            arrayList = c03856_aee.aYn;
            ((C03856_aee)((Object)arrayList)).removed = true;
            c03856_aee.aYk = ((C03856_aee)((Object)arrayList)).aYk;
            c03856_aee.aYj = ((C03856_aee)((Object)arrayList)).aYj;
            c03856_aee.aYn = ((C03856_aee)((Object)arrayList)).aYn;
            if (((C03856_aee)((Object)arrayList)).aYp != null) {
                ((C03856_aee)((Object)arrayList)).aYp.aYq = c03856_aee;
            }
            if (((C03856_aee)((Object)arrayList)).aYq != null) {
                ((C03856_aee)((Object)arrayList)).aYq.aYp = c03856_aee;
            }
            arrayList2.add(((C03856_aee)((Object)arrayList)).aYp);
            arrayList3.add(((C03856_aee)((Object)arrayList)).aYq);
        }
        block2: while (true) {
            for (C03856_aee c03856_aee2 : arrayList2) {
                bl = c03856_aee.e(c03856_aee2);
                if (bl) continue;
                break block2;
            }
            arrayList = new ArrayList();
            for (C03856_aee c03856_aee3 : arrayList2) {
                c03856_aee.aYk = c03856_aee3.aYk;
                c03856_aee3.removed = true;
                if (c03856_aee3.aYp == null) continue;
                arrayList.add(c03856_aee3.aYp);
            }
            c03856_aee.aYl = ((C03856_aee)arrayList2.get((int)0)).aYl;
            if (arrayList2.size() != arrayList.size()) break;
            arrayList2 = arrayList;
        }
        block5: while (true) {
            for (C03856_aee c03856_aee4 : arrayList3) {
                bl = c03856_aee.e(c03856_aee4);
                if (bl) continue;
                break block5;
            }
            arrayList = new ArrayList<C03856_aee>();
            for (C03856_aee c03856_aee5 : arrayList3) {
                c03856_aee.aYj = c03856_aee5.aYj;
                c03856_aee5.removed = true;
                if (c03856_aee5.aYq == null) continue;
                arrayList.add(c03856_aee5.aYq);
            }
            c03856_aee.aYm = ((C03856_aee)arrayList3.get((int)0)).aYm;
            if (arrayList3.size() != arrayList.size()) break;
            arrayList3 = arrayList;
        }
    }

    private void a(C03856_aee c03856_aee, int n, int n2) {
        C03856_aee c03856_aee2;
        C03856_aee c03856_aee3;
        C03856_aee c03856_aee4;
        C03856_aee c03856_aee5;
        int n3 = this.scale;
        int n4 = c03856_aee.aYl.x - n;
        short s = c03856_aee.aYl.y;
        int n5 = c03856_aee.aYl.aYt - n2;
        if (this.aaf) {
            int n6 = n4;
            n4 = n5;
            n5 = n6;
        }
        this.aYh[this.u((int)n4, (int)s, (int)n5)] = c03856_aee;
        if (n5 >= n3 + 1 && (c03856_aee5 = this.aYh[this.u(n4, s, n5 - n3)]) != null) {
            c03856_aee.aYp = c03856_aee5;
            c03856_aee5.aYq = c03856_aee;
        }
        if (n5 <= 64 - n3 - 1 && (c03856_aee4 = this.aYh[this.u(n4, s, n5 + n3)]) != null) {
            c03856_aee.aYq = c03856_aee4;
            c03856_aee4.aYp = c03856_aee;
        }
        if (n4 >= n3 + 1 && (c03856_aee3 = this.aYh[this.u(n4 - n3, s, n5)]) != null) {
            c03856_aee.aYo = c03856_aee3;
            c03856_aee3.aYn = c03856_aee;
        }
        if (n4 < 64 - n3 - 1 && (c03856_aee2 = this.aYh[this.u(n4 + n3, s, n5)]) != null) {
            c03856_aee.aYn = c03856_aee2;
            c03856_aee2.aYo = c03856_aee;
        }
    }

    private C03856_aee et(int n) {
        int n2 = n * 10 * 4;
        C03857_aef c03857_aef = this.eu(n2);
        C03857_aef c03857_aef2 = this.eu(n2 + 10);
        C03857_aef c03857_aef3 = this.eu(n2 + 20);
        C03857_aef c03857_aef4 = this.eu(n2 + 30);
        return new C03856_aee(c03857_aef, c03857_aef2, c03857_aef3, c03857_aef4);
    }

    private void b(C03856_aee c03856_aee) {
        this.a(c03856_aee.aYj);
        this.a(c03856_aee.aYk);
        this.a(c03856_aee.aYl);
        this.a(c03856_aee.aYm);
    }

    private C03857_aef eu(int n) {
        byte by = this.aYg.get(n);
        byte by2 = this.aYg.get(n + 1);
        byte by3 = this.aYg.get(n + 2);
        short s = this.aYg.getShort(n + 3);
        short s2 = this.aYg.getShort(n + 5);
        short s3 = this.aYg.getShort(n + 7);
        byte by4 = this.aYg.get(n + 9);
        return new C03857_aef(by, by2, by3, s, s2, s3, by4);
    }

    private void a(C03857_aef c03857_aef) {
        this.aYg.put(c03857_aef.aYs);
        this.aYg.put(c03857_aef.g);
        this.aYg.put(c03857_aef.b);
        this.aYg.putShort(c03857_aef.x);
        this.aYg.putShort(c03857_aef.y);
        this.aYg.putShort(c03857_aef.aYt);
        this.aYg.put(c03857_aef.aYu);
    }

    private int u(int n, int n2, int n3) {
        int n4 = n / this.scale;
        int n5 = n2 / this.scale;
        int n6 = n3 / this.scale;
        return (n5 - -68) * 16 * 16 * 4 * 4 / this.scale / this.scale + n4 * 16 * 4 / this.scale + n6;
    }
}

