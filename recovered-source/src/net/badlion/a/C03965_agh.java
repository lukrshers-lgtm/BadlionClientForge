/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03964_agg;
import net.badlion.a.C05125_db;

class C03965_agh
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03964_agg bdH;

    C03965_agh(C03964_agg c03964_agg) {
        this.bdH = c03964_agg;
    }

    public Boolean d(Boolean bl) {
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (bl.booleanValue() && this.bdH.isEnabled() && !c03897_afS.ayw() && C05125_db.minecraft.kA() != null) {
            if (c03897_afS.isRecording()) {
                c03897_afS.stopRecording();
            } else {
                c03897_afS.startRecording();
            }
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

