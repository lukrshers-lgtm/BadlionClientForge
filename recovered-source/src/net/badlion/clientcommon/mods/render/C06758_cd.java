/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import net.badlion.clientcommon.mods.render.C06700_bY;

class C06758_cd
implements Function<C06700_bY.N08228_b, String> {
    final /* synthetic */ C06700_bY cdw;

    C06758_cd(C06700_bY c06700_bY) {
        this.cdw = c06700_bY;
    }

    public String b(C06700_bY.N08228_b n08228_b) {
        return n08228_b.getDisplay();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.b((C06700_bY.N08228_b)((Object)object));
    }
}

