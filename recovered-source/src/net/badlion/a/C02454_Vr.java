/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface C02454_Vr {
    public void a(N03326_a var1);

    public void b(N03326_a var1);

    public boolean dS(String var1);

    @NotNull
    public List<String> dT(String var1);

    public static interface N03326_a {
        public String getCommandName();

        public int abL();

        public String abM();

        public List<String> abN();

        public void i(String[] var1);

        @NotNull
        public List<String> j(String[] var1);

        public boolean isEnabled();
    }
}

