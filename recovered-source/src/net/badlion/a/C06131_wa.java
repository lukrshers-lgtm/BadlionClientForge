/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C04790_awK;
import net.badlion.a.C06076_vY;

class C06131_wa
implements Function<C04790_awK, String> {
    final /* synthetic */ C06076_vY QJ;

    C06131_wa(C06076_vY c06076_vY) {
        this.QJ = c06076_vY;
    }

    public String b(C04790_awK c04790_awK) {
        return c04790_awK.label;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.b((C04790_awK)((Object)object));
    }
}

