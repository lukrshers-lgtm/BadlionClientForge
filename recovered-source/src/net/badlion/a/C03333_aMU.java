/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.C03330_aMR;
import net.badlion.a.C03331_aMS;
import net.badlion.a.C03406_aNo;
import net.badlion.a.C03408_aNq;
import org.jetbrains.annotations.Nullable;

public class C03333_aMU {
    private final C03330_aMR cRu;

    public C03333_aMU(C03330_aMR c03330_aMR) {
        this.cRu = c03330_aMR;
    }

    @Nullable
    public String bGS() {
        if (this.cRu.bGK() == null || this.cRu.bGL() == null) {
            return null;
        }
        C03406_aNo c03406_aNo = this.cRu.bGL().cSI.get();
        if (c03406_aNo == null) {
            return null;
        }
        Map<String, List<C03408_aNq>> map = c03406_aNo.cSZ;
        for (String string : map.keySet()) {
            HashMap<String, String> hashMap = new HashMap<String, String>();
            this.a(hashMap, map, string);
            boolean bl = true;
            for (C03331_aMS c03331_aMS : this.cRu.bGK()) {
                String string2;
                String string3 = (String)hashMap.get(c03331_aMS.fieldName);
                if (string3 == null || Objects.equals(string3, string2 = c03331_aMS.bGP())) continue;
                bl = false;
                break;
            }
            if (!bl) continue;
            return string;
        }
        return null;
    }

    private void a(Map<String, String> map, Map<String, List<C03408_aNq>> map2, String string) {
        List<C03408_aNq> list = map2.get(string);
        if (list == null) {
            return;
        }
        for (C03408_aNq c03408_aNq : list) {
            if (c03408_aNq.cTa == C03408_aNq.N04457_a.SET_VALUE) {
                map.put(c03408_aNq.name, c03408_aNq.value);
                continue;
            }
            if (c03408_aNq.cTa != C03408_aNq.N04457_a.COPY_PROFILE) continue;
            this.a(map, map2, c03408_aNq.name);
        }
    }

    public boolean ni(String string) {
        if (this.cRu.bGL() == null) {
            return false;
        }
        C03406_aNo c03406_aNo = this.cRu.bGL().cSI.get();
        if (c03406_aNo == null) {
            return false;
        }
        List<C03408_aNq> list = c03406_aNo.cSZ.get(string);
        if (list == null) {
            return false;
        }
        HashMap<String, C03331_aMS> hashMap = new HashMap<String, C03331_aMS>();
        for (C03331_aMS c03331_aMS : this.cRu.bGK()) {
            hashMap.put(c03331_aMS.fieldName, c03331_aMS);
        }
        this.a(list, hashMap, c03406_aNo);
        return true;
    }

    private void a(List<C03408_aNq> list, Map<String, C03331_aMS> map, C03406_aNo c03406_aNo) {
        if (list == null) {
            return;
        }
        for (C03408_aNq c03408_aNq : list) {
            switch (c03408_aNq.cTa) {
                case SET_VALUE: {
                    if (!map.containsKey(c03408_aNq.name)) break;
                    map.get(c03408_aNq.name).setValue(c03408_aNq.value);
                    break;
                }
                case DISABLE_PROGRAM: {
                    this.cRu.ng(c03408_aNq.name);
                    break;
                }
                case COPY_PROFILE: {
                    List<C03408_aNq> list2 = c03406_aNo.cSZ.get(c03408_aNq.name);
                    this.a(list2, map, c03406_aNo);
                }
            }
        }
    }
}

