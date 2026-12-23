/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05298_gp;
import net.badlion.clientcommon.mods.render.C06731_cC;
import net.badlion.clientcommon.util.C07049_cx;

class C06733_cE
implements C07049_cx<String> {
    final /* synthetic */ C06731_cC cel;

    C06733_cE(C06731_cC c06731_cC) {
        this.cel = c06731_cC;
    }

    public void av(String string) {
        C06731_cC.a(this.cel, string);
        C06731_cC.a(this.cel, new C05298_gp(string));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

