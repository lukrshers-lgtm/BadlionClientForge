/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.Map;
import net.badlion.a.C05106_dI;
import net.badlion.a.C05125_db;

class C05109_dL
implements Function<Boolean, Boolean> {
    final /* synthetic */ Map.Entry oE;
    final /* synthetic */ C05106_dI oD;

    C05109_dL(C05106_dI c05106_dI, Map.Entry entry) {
        this.oD = c05106_dI;
        this.oE = entry;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue()) {
            for (String string : C05106_dI.a(this.oD)) {
                if (!string.equals(this.oE.getKey())) continue;
                C05125_db.ji.r((String)this.oE.getKey());
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

