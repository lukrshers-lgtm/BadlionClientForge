/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04115_ajY;
import net.badlion.a.C04361_aoF;
import net.badlion.a.C04602_asi;
import net.badlion.a.C04617_asx;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.FairySoulWaypoints;

public class C04359_aoD {
    @C02746_aBQ
    private Map<String, Map<C04115_ajY, C04602_asi.N05844_a>> skillsExpMap = new HashMap<String, Map<C04115_ajY, C04602_asi.N05844_a>>();
    @C02746_aBQ
    private Map<String, Map<C04617_asx, List<FairySoulWaypoints.FairySoul>>> fairySouls = new HashMap<String, Map<C04617_asx, List<FairySoulWaypoints.FairySoul>>>();
    @C02746_aBQ
    private Map<String, C04361_aoF> skyblockStats = new HashMap<String, C04361_aoF>();

    public Map<C04115_ajY, C04602_asi.N05844_a> aRD() {
        if (C04083_ait.bhB.getProfileName() == null) {
            return new HashMap<C04115_ajY, C04602_asi.N05844_a>();
        }
        return this.skillsExpMap.computeIfAbsent(C04083_ait.bhB.getProfileName(), string -> new HashMap());
    }

    public Map<String, Map<C04617_asx, List<FairySoulWaypoints.FairySoul>>> aRE() {
        return this.fairySouls;
    }

    public Map<C04617_asx, List<FairySoulWaypoints.FairySoul>> iq(String string) {
        return this.fairySouls.get(string);
    }

    public C04361_aoF ir(String string) {
        if (string == null) {
            return new C04361_aoF();
        }
        C04361_aoF c04361_aoF = this.skyblockStats.get(string);
        if (c04361_aoF == null) {
            c04361_aoF = new C04361_aoF();
            this.skyblockStats.put(string, c04361_aoF);
        }
        return c04361_aoF;
    }
}

