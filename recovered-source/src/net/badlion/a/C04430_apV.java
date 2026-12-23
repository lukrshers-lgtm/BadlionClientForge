/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C03258_aKz;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04428_apT;
import net.badlion.a.C04429_apU;

class C04430_apV
extends HashMap<String, Map<C04428_apT, Long>> {
    final /* synthetic */ C04429_apU bMS;

    C04430_apV(C04429_apU c04429_apU) {
        this.bMS = c04429_apU;
        C04083_ait.bgX.a("caketime-expiry", c04324_anV -> c04324_anV.allProfiles.forEach((? super T n05496_a) -> {
            HashMap hashMap = new HashMap();
            for (C03258_aKz c03258_aKz : new C03258_aKz((JsonElement)n05496_a.thePlayer).mN("player_data").mN("temp_stat_buffs").asList()) {
                long l = c03258_aKz.mN("expire_at").bEv().orElse(0L);
                if (l == 0L) continue;
                C04428_apT.fromApi(c03258_aKz.mN("key").bEw().orElse(null)).ifPresent(c04428_apT -> hashMap.put(c04428_apT, l));
            }
            this.put(n05496_a.cuteName, hashMap);
        }));
    }
}

