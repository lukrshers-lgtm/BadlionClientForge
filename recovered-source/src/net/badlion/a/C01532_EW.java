/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import java.util.regex.Pattern;
import net.badlion.a.C01529_ET;

public class C01532_EW
implements C01529_ET {
    private final Pattern afm;
    private final Predicate<Character> afn;

    public C01532_EW(String string, Predicate<Character> predicate) {
        this.afm = Pattern.compile(string);
        this.afn = predicate;
    }

    @Override
    public boolean a(CharSequence charSequence) {
        return this.afm.matcher(charSequence).matches();
    }

    @Override
    public boolean g(char c2) {
        return this.afn.apply((Object)Character.valueOf(c2));
    }
}

