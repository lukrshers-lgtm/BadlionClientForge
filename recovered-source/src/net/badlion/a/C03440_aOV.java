/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02454_Vr;
import org.jetbrains.annotations.NotNull;

public class C03440_aOV
implements C02454_Vr {
    private final Map<String, C02454_Vr.N03326_a> cUG = new HashMap<String, C02454_Vr.N03326_a>();

    @Override
    public void a(C02454_Vr.N03326_a n03326_a) {
        this.cUG.put(n03326_a.getCommandName(), n03326_a);
        List<String> list = n03326_a.abN();
        if (list != null) {
            for (String string : list) {
                this.cUG.put(string, n03326_a);
            }
        }
    }

    @Override
    public void b(C02454_Vr.N03326_a n03326_a) {
        this.cUG.remove(n03326_a.getCommandName());
        List<String> list = n03326_a.abN();
        if (list != null) {
            for (String string : list) {
                this.cUG.remove(string);
            }
        }
    }

    @Override
    public boolean dS(String string) {
        if (!string.startsWith("/")) {
            return false;
        }
        String[] stringArray = string.split(" ");
        C02454_Vr.N03326_a n03326_a = this.cUG.get(stringArray[0].toLowerCase().substring(1));
        if (n03326_a == null) {
            return false;
        }
        if (!n03326_a.isEnabled()) {
            return false;
        }
        try {
            n03326_a.i(Arrays.copyOfRange(stringArray, 1, stringArray.length));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return true;
    }

    @Override
    @NotNull
    public List<String> dT(String string) {
        if (!string.startsWith("/")) {
            return Collections.emptyList();
        }
        String[] stringArray = string.split(" ", -1);
        C02454_Vr.N03326_a n03326_a = this.cUG.get(stringArray[0].toLowerCase().substring(1));
        if (n03326_a == null) {
            return Collections.emptyList();
        }
        try {
            return n03326_a.j(Arrays.copyOfRange(stringArray, 1, stringArray.length));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return Collections.emptyList();
        }
    }
}

