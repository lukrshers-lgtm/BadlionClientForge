/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01733_IL;
import net.badlion.a.C01869_Kp;
import net.badlion.a.C01872_Ks;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;

public class C05445_jd
extends C06223_yM {
    public C05445_jd(int n) {
        String string2 = "https://store.badlion.net/checkout/quick?productId=" + n;
        C01733_IL c01733_IL = ((C01733_IL)((C01733_IL)new C01733_IL(string2).a(new C01869_Kp(1250.0f), new C01869_Kp(800.0f))).a(C01872_Ks.N02669_a.CENTER, C01872_Ks.N02669_a.CENTER)).g(() -> C05125_db.getInstance().fI().o(C05445_jd.class)).a((String string) -> {
            if (string.contains("/checkout/quick")) {
                return;
            }
            C05125_db.getInstance().fI().o(C05445_jd.class);
        });
        this.p(c01733_IL);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

