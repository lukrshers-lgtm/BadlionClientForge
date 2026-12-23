/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import net.badlion.a.C04280_ame;
import net.badlion.a.C04284_ami;

public class C04294_ams {
    private final String bxt;
    private final int bxu;

    public C04294_ams(String string, int n) {
        this.bxt = string;
        this.bxu = n;
    }

    public static List<C04294_ams> hN(String string) {
        if (string == null) {
            return null;
        }
        return Arrays.stream(string.split(";")).map(C04294_ams::hO).filter(Objects::nonNull).collect(Collectors.toList());
    }

    public static C04294_ams hO(String string) {
        String[] stringArray = string.split(":");
        if (stringArray.length != 2) {
            return null;
        }
        try {
            return new C04294_ams(stringArray[0], Integer.parseInt(stringArray[1]));
        }
        catch (NullPointerException nullPointerException) {
            return null;
        }
    }

    public Optional<C04284_ami> a(C04280_ame c04280_ame) {
        return c04280_ame.hH(this.bxt).filter(c04278_amc -> c04278_amc.aMi().size() > this.bxu).map(c04278_amc -> c04278_amc.aMi().get(this.bxu));
    }

    public String aNf() {
        return this.bxt;
    }

    public int aNg() {
        return this.bxu;
    }
}

