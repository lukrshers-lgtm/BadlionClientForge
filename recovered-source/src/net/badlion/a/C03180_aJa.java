/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04087_aix;

@C02744_aBO
public class C03180_aJa {
    public boolean success = false;
    public String error = null;
    public N04201_b data = new N04201_b();

    @C02744_aBO
    public static class N04200_a {
        public List<C04087_aix.N05221_b> grids = new ArrayList<C04087_aix.N05221_b>();
    }

    @C02744_aBO
    public static class N04201_b {
        public List<C03119_aIS> profiles;
        public N04200_a bingoStats;
    }
}

