/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05768_pi;
import net.badlion.clientcommon.mods.render.C06793_dh;

class C05771_pl
implements C01343_At.N02094_a {
    final /* synthetic */ C05768_pi JP;

    C05771_pl(C05768_pi c05768_pi) {
        this.JP = c05768_pi;
    }

    @Override
    public void onClick() {
        int n;
        String string = C05768_pi.a(this.JP).Eg().DU();
        String string2 = C05768_pi.b(this.JP).Eg().DU();
        String string3 = C05768_pi.c(this.JP).Eg().DU();
        if (string.isEmpty() || string3.isEmpty()) {
            return;
        }
        String[] stringArray = string.split(":");
        if (stringArray.length > 1) {
            try {
                n = Integer.parseInt(stringArray[1]);
            }
            catch (NumberFormatException numberFormatException) {
                n = 9987;
            }
        } else {
            n = 9987;
        }
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("address", stringArray[0] + ":" + n);
        hashMap.put("password", string2);
        hashMap.put("nickname", string3);
        C05125_db.jJ.a("connect", hashMap);
        C05125_db.getInstance().getActiveModProfile().getTeamSpeak().a(new C06793_dh.N08332_a(stringArray[0] + ":" + n, string2, string3));
        C05125_db.getInstance().getModProfileManager().aof();
        this.JP.close();
    }
}

