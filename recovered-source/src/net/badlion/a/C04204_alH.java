/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C04209_alM;
import net.badlion.a.C04211_alO;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04277_amb;

public class C04204_alH {
    private final C04277_amb bwg;
    private final C04277_amb bwh;
    private final C04246_alx btH;
    private C04209_alM type;
    private List<C04211_alO> bwi = new ArrayList<C04211_alO>();
    private int bwj = -1;

    public C04204_alH(C04246_alx c04246_alx, C04209_alM c04209_alM, C04277_amb c04277_amb, C04277_amb c04277_amb2) {
        this.btH = c04246_alx;
        this.type = null;
        this.bwg = c04277_amb;
        this.bwh = c04277_amb2;
        this.a(c04209_alM);
    }

    public C04209_alM aLB() {
        return this.type;
    }

    public C04277_amb aLC() {
        return this.bwg;
    }

    public C04277_amb aLD() {
        return this.bwh;
    }

    public void a(C04209_alM c04209_alM) {
        if (this.type == c04209_alM) {
            return;
        }
        this.bwi.add(new C04211_alO(this.type, c04209_alM));
        this.type = c04209_alM;
        if (this.type == C04209_alM.BLOOD || this.type == C04209_alM.WITHER) {
            this.btH.a(this);
        } else {
            this.btH.b(this);
        }
    }

    public void b(C04209_alM c04209_alM) {
        this.type = c04209_alM;
    }

    public void af(List<C04211_alO> list) {
        this.bwi = list;
    }

    public void v(long l) {
        while (this.N(l)) {
        }
    }

    private boolean N(long l) {
        C04211_alO c04211_alO;
        if (this.bwj >= 0 && (c04211_alO = this.bwi.get(this.bwj)).getTimestamp() > l) {
            --this.bwj;
            c04211_alO.e(this);
            return true;
        }
        if (this.bwi.size() <= this.bwj + 1) {
            return false;
        }
        c04211_alO = this.bwi.get(this.bwj + 1);
        if (c04211_alO.getTimestamp() < l) {
            ++this.bwj;
            c04211_alO.d(this);
            return true;
        }
        return false;
    }

    public List<C04211_alO> aLE() {
        return this.bwi;
    }
}

