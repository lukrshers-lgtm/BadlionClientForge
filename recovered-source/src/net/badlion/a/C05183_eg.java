/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.Map;
import net.badlion.a.C05125_db;
import net.badlion.a.C05180_ed;

class C05183_eg
implements Function<Boolean, Boolean> {
    final /* synthetic */ Map.Entry oE;
    final /* synthetic */ C05180_ed oJ;

    C05183_eg(C05180_ed c05180_ed, Map.Entry entry) {
        this.oJ = c05180_ed;
        this.oE = entry;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue()) {
            for (String string : C05180_ed.a(this.oJ)) {
                if (!string.equals(this.oE.getKey())) continue;
                C05125_db.getInstance().eY().bsF().a(this.oJ.Z((String)this.oE.getKey()));
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

