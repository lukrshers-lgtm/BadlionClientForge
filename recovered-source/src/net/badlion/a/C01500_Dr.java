/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01495_Dm;
import net.badlion.a.C01499_Dq;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01824_Jx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C01500_Dr
implements C07049_cx<Boolean> {
    final /* synthetic */ C01499_Dq acG;

    C01500_Dr(C01499_Dq c01499_Dq) {
        this.acG = c01499_Dq;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            boolean bl2 = C01495_Dm.b(this.acG.acE).HX() == this.acG.Si;
            C01739_IR c01739_IR = C01495_Dm.b(this.acG.acE).cD(this.acG.Si.Hy().getName());
            if (c01739_IR == null) {
                c01739_IR = C01495_Dm.b(this.acG.acE).cD("Lite");
            }
            if (c01739_IR != null) {
                C01739_IR c01739_IR2 = c01739_IR.Hy();
                String string = C05125_db.iR.toJson((Object)c01739_IR);
                C01824_Jx c01824_Jx = (C01824_Jx)C05125_db.iR.fromJson(string, C01824_Jx.class);
                c01824_Jx.setName(this.acG.Si.getName());
                c01824_Jx.i(c01739_IR2);
                c01824_Jx.cJ(true);
                c01824_Jx.cK(C05125_db.eX());
                c01739_IR2.h(c01824_Jx);
                c01824_Jx.GI();
                C01495_Dm.b(this.acG.acE).k(this.acG.Si);
                C01495_Dm.b(this.acG.acE).j(c01824_Jx);
                C01495_Dm.b(this.acG.acE).l(c01824_Jx);
                if (bl2) {
                    C01495_Dm.b(this.acG.acE).cE(this.acG.Si.getName());
                    C05125_db.getInstance().fu().O(c01824_Jx.getName());
                    C05125_db.getInstance().fB();
                }
            }
            C01495_Dm.a(this.acG.acE).yl();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

