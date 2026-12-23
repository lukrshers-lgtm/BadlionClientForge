/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.HashMap;
import net.badlion.a.C03258_aKz;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04176_akg;

class C04177_akh
extends HashMap<String, Boolean> {
    final /* synthetic */ C04176_akg bqU;

    C04177_akh(C04176_akg c04176_akg) {
        this.bqU = c04176_akg;
        C04083_ait.bgX.a("chocoupgrades-einstein-checks", c04324_anV -> c04324_anV.allProfiles.forEach((? super T n05496_a) -> this.put(n05496_a.cuteName, new C03258_aKz((JsonElement)n05496_a.thePlayer).mN("events").mN("easter").mN("rabbits").mN("einstein").bEu().orElse(0) >= 1)));
    }
}

