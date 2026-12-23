/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05184_eh;
import net.badlion.a.C05286_gd;
import net.badlion.a.C05287_ge;
import net.badlion.a.C05288_gf;
import net.badlion.a.C05289_gg;
import net.badlion.a.C05290_gh;
import net.badlion.a.C05291_gi;

public enum C05285_gc {
    MODE_1((Object)((Object)C02489_WZ.WHITE) + "[" + (Object)((Object)C02489_WZ.GOLD) + "K" + (Object)((Object)C02489_WZ.WHITE) + "] V", new C05286_gd()),
    MODE_2((Object)((Object)C02489_WZ.GOLD) + "K" + (Object)((Object)C02489_WZ.WHITE) + ": V", new C05287_ge()),
    MODE_3((Object)((Object)C02489_WZ.GOLD) + "K" + (Object)((Object)C02489_WZ.WHITE) + " > V", new C05288_gf()),
    MODE_4((Object)((Object)C02489_WZ.WHITE) + "(" + (Object)((Object)C02489_WZ.GOLD) + "K" + (Object)((Object)C02489_WZ.WHITE) + ") V", new C05289_gg()),
    MODE_5((Object)((Object)C02489_WZ.GOLD) + "K" + (Object)((Object)C02489_WZ.WHITE) + " - V", new C05290_gh()),
    MODE_6((Object)((Object)C02489_WZ.WHITE) + "<" + (Object)((Object)C02489_WZ.GOLD) + "K" + (Object)((Object)C02489_WZ.WHITE) + "> V", new C05291_gi());

    private final String exampleString;
    private final N06650_b consumer;

    private C05285_gc(String string2, N06650_b n06650_b) {
        this.exampleString = string2;
        this.consumer = n06650_b;
    }

    public String getExampleString() {
        return this.exampleString;
    }

    public String formatString(String string, String string2) {
        return this.consumer.getText(string, string2);
    }

    public int render(String string, String string2, C05184_eh c05184_eh, N06649_a n06649_a) {
        return this.consumer.render(c05184_eh.jP().getValue() != false ? string : null, string2, c05184_eh, n06649_a);
    }

    public static interface N06649_a {
        public int a(String var1, int var2, C02797_aCO var3);
    }

    public static interface N06650_b {
        public int render(String var1, String var2, C05184_eh var3, N06649_a var4);

        public String getText(String var1, String var2);
    }
}

