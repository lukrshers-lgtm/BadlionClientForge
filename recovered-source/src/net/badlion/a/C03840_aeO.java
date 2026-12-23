/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Objects;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03838_aeM;

public class C03840_aeO
implements Comparable<C03840_aeO> {
    private C02444_Vh itemStack;
    private C03838_aeM baC;
    private List<C03840_aeO> baD;

    public C03840_aeO(C02444_Vh c02444_Vh, C03838_aeM c03838_aeM) {
        this.itemStack = c02444_Vh;
        this.baC = c03838_aeM;
    }

    public C03840_aeO(C02444_Vh c02444_Vh) {
        this.itemStack = c02444_Vh;
    }

    public C02444_Vh BB() {
        return this.itemStack;
    }

    public void x(C02444_Vh c02444_Vh) {
        this.itemStack = c02444_Vh;
    }

    public C03838_aeM avZ() {
        return this.baC;
    }

    public void L(List<C03840_aeO> list) {
        this.baD = list;
    }

    public List<C03840_aeO> awa() {
        return this.baD;
    }

    public void a(C03838_aeM c03838_aeM) {
        this.baC = c03838_aeM;
    }

    public int e(C03840_aeO c03840_aeO) {
        int n;
        C02444_Vh c02444_Vh = this.itemStack;
        C02444_Vh c02444_Vh2 = c03840_aeO.itemStack;
        int n2 = c02444_Vh.kC().aaq();
        if (n2 > (n = c02444_Vh2.kC().aaq())) {
            return 1;
        }
        if (n2 == n) {
            return 0;
        }
        return -1;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof C03840_aeO)) {
            return false;
        }
        C03840_aeO c03840_aeO = (C03840_aeO)object;
        if (!this.itemStack.equals(c03840_aeO.itemStack)) {
            return false;
        }
        return Objects.equals(this.baC, c03840_aeO.baC);
    }

    public int hashCode() {
        int n = this.itemStack.hashCode();
        n = 31 * n + (this.baC != null ? this.baC.hashCode() : 0);
        return n;
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.e((C03840_aeO)object);
    }
}

