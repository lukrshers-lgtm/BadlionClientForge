/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import com.mlomb.freetypejni.Library;
import java.util.List;
import net.badlion.a.C01841_KN;
import net.badlion.a.C01841_KN$N02635_a;
import net.badlion.a.C01846_KS;
import net.badlion.a.C01947_MN;
import net.badlion.a.C01949_MP;
import net.badlion.a.C05125_db;

class C01845_KR
implements Runnable {
    final /* synthetic */ List aqC;
    final /* synthetic */ C01841_KN aqz;

    C01845_KR(C01841_KN c01841_KN, List list) {
        this.aqz = c01841_KN;
        this.aqC = list;
    }

    @Override
    public void run() {
        try {
            C01947_MN c01947_MN;
            Library library = C01841_KN.LB();
            C01947_MN c01947_MN2 = C01947_MN.a(library, C01841_KN$N02635_a.a((C01841_KN$N02635_a)this.aqC.get(0)));
            C01841_KN$N02635_a c01841_KN$N02635_a = (C01841_KN$N02635_a)this.aqC.get(1);
            C01947_MN c01947_MN3 = c01841_KN$N02635_a == null ? null : C01947_MN.a(library, C01841_KN$N02635_a.a(c01841_KN$N02635_a));
            C01841_KN$N02635_a c01841_KN$N02635_a2 = (C01841_KN$N02635_a)this.aqC.get(2);
            C01947_MN c01947_MN4 = c01841_KN$N02635_a2 == null ? null : C01947_MN.a(library, C01841_KN$N02635_a.a(c01841_KN$N02635_a2));
            C01841_KN$N02635_a c01841_KN$N02635_a3 = (C01841_KN$N02635_a)this.aqC.get(3);
            C01947_MN c01947_MN5 = c01947_MN = c01841_KN$N02635_a3 == null ? null : C01947_MN.a(library, C01841_KN$N02635_a.a(c01841_KN$N02635_a3));
            if (c01947_MN2 == null) {
                return;
            }
            C01949_MP c01949_MP = new C01949_MP(c01947_MN2, c01947_MN3, c01947_MN4, c01947_MN, 0);
            C05125_db.minecraft.q(new C01846_KS(this, c01949_MP));
        }
        catch (Exception exception) {
            C01841_KN.LC().error("Failed to load font : " + exception.getMessage(), (Throwable)exception);
        }
    }
}

