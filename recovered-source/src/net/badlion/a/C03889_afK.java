/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C03887_afI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05725_os;

class C03889_afK
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03887_afI bca;

    C03889_afK(C03887_afI c03887_afI) {
        this.bca = c03887_afI;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && !C05125_db.getInstance().fC().ayw() && this.bca.isEnabled() && C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB() && C05125_db.minecraft.UT() == null) {
            C05125_db.getInstance().fI().k(C05725_os.class);
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

