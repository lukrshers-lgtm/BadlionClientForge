/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06076_vY;
import net.badlion.a.C06132_wb;
import net.badlion.clientcommon.util.C07049_cx;

class C06133_wc
implements C07049_cx<String> {
    final /* synthetic */ C06132_wb QK;

    C06133_wc(C06132_wb c06132_wb) {
        this.QK = c06132_wb;
    }

    public void av(String string) {
        if (string != null && !string.isEmpty()) {
            C06076_vY.a(this.QK.QJ, string);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

