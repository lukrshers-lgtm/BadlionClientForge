/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Pattern;

public class C03351_aMm {
    private final Pattern pattern;
    private final String value;
    private final boolean cQn;

    public C03351_aMm(String string) {
        this.cQn = string.startsWith("!");
        if (this.cQn) {
            string = string.substring(1);
        }
        String string2 = null;
        boolean bl = false;
        if (string.startsWith("pattern:") || string.startsWith("ipattern:")) {
            bl = string.startsWith("ipattern:");
            string2 = string.substring(string.indexOf(":") + 1);
            string2 = string2.replace("*", ".*");
            string2 = string2.replace("?", ".*");
        } else if (string.startsWith("regex:") || string.startsWith("iregex:")) {
            bl = string.startsWith("iregex:");
            string2 = string.substring(string.indexOf(":") + 1);
        }
        this.pattern = string2 == null ? null : Pattern.compile(string2, bl ? 2 : 0);
        this.value = string2 == null ? string : null;
    }

    public boolean matches(String string) {
        if (string == null) {
            return false;
        }
        boolean bl = this.value == null ? this.pattern.matcher(string).matches() : this.value.equals(string);
        return bl ^ this.cQn;
    }
}

