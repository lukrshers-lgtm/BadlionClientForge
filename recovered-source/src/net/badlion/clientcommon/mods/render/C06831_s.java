/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import net.badlion.clientcommon.mods.render.C06805_g;
import net.badlion.clientcommon.mods.render.C06827_o;

class C06831_s
implements Function<C06805_g.N08350_a, String> {
    final /* synthetic */ C06827_o bZB;

    C06831_s(C06827_o c06827_o) {
        this.bZB = c06827_o;
    }

    public String b(C06805_g.N08350_a n08350_a) {
        return n08350_a.getText();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.b((C06805_g.N08350_a)((Object)object));
    }
}

