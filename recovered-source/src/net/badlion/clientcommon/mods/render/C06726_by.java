/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01529_ET;
import net.badlion.clientcommon.mods.render.C06724_bw;

class C06726_by
implements C01529_ET {
    final /* synthetic */ C06724_bw ccC;

    C06726_by(C06724_bw c06724_bw) {
        this.ccC = c06724_bw;
    }

    @Override
    public boolean a(CharSequence charSequence) {
        for (int i = 0; i < charSequence.length(); ++i) {
            char c = charSequence.charAt(i);
            if (this.g(c)) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean g(char c) {
        return Character.isDigit(c);
    }
}

