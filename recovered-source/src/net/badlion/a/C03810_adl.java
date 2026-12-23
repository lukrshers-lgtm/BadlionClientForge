/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03810_adl {
    private final Matcher matcher;

    public C03810_adl(Pattern pattern, String string) {
        this.matcher = pattern.matcher(string);
    }

    public boolean matches() {
        return this.matcher.matches();
    }

    public int getInt(String string) {
        try {
            return Integer.parseInt(this.getString(string));
        }
        catch (NumberFormatException numberFormatException) {
            throw new IllegalArgumentException("Group " + string + " is not of type int.");
        }
    }

    public String getString(String string) {
        return this.matcher.group(string);
    }
}

