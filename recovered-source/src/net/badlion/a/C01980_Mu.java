/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedHashSet;
import java.util.Set;
import net.badlion.a.C01979_Mt;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C02143_Py;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C05125_db;

public class C01980_Mu {
    public static final C01980_Mu awC = new C01980_Mu();
    private final Set<C01979_Mt> awD = new LinkedHashSet<C01979_Mt>();
    private final C02143_Py awA = new C02143_Py();

    private C01980_Mu() {
    }

    void a(C01979_Mt c01979_Mt) {
        this.awD.add(c01979_Mt);
    }

    void b(C01979_Mt c01979_Mt) {
        this.awD.remove(c01979_Mt);
    }

    C02143_Py NZ() {
        return this.awA;
    }

    public void resize(int n, int n2) {
        for (C01979_Mt c01979_Mt : this.awD) {
            c01979_Mt.resize(n, n2);
        }
    }

    public void cleanUp() {
        for (C01979_Mt c01979_Mt : this.awD) {
            c01979_Mt.cleanUp();
        }
        this.awD.clear();
    }

    public boolean isEnabled() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        boolean bl = c02608_Ym != null && c02608_Ym.getBetterframesConfig().getGuiPreRender().booleanValue();
        return bl && C02018_Nf.isSupported();
    }
}

