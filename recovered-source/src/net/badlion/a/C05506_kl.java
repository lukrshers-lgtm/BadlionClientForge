/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05504_kj;

class C05506_kl
implements Function<String, String> {
    final /* synthetic */ C05504_kj CK;

    C05506_kl(C05504_kj c05504_kj) {
        this.CK = c05504_kj;
    }

    public String apply(String string) {
        String string2 = this.CK.aH(string);
        this.CK.aI(string);
        return string2;
    }
}

