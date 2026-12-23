/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03951_agT;
import net.badlion.a.C03952_agU;
import net.badlion.a.C03954_agW;
import net.badlion.a.C03963_agf;
import net.badlion.a.C03988_ahD;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04073_aij;
import net.badlion.a.C04075_ail;
import net.badlion.a.C04076_aim;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.response.C06875_g;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.NotNull;

@C02744_aBO
public class C04070_aig {
    private final List<C04073_aij> playerUpdates = new LinkedList<C04073_aij>();
    private final Map<String, C04076_aim> jumpFrames = new HashMap<String, C04076_aim>();
    private final Map<String, C04075_ail> effectFrames = new HashMap<String, C04075_ail>();
    private final Set<Long> pauses = new HashSet<Long>();

    public void a(C06875_g c06875_g) {
        this.playerUpdates.add(new C04073_aij(System.currentTimeMillis() - C05125_db.getInstance().fC().ayA(), c06875_g));
    }

    public void p(Map<String, C03993_ahI> map) {
        for (Map.Entry<String, C03993_ahI> entry : map.entrySet()) {
            C03993_ahI c03993_ahI = entry.getValue();
            String string = entry.getKey();
            for (C03988_ahD c03988_ahD : c03993_ahI.aBn()) {
                this.jumpFrames.put(string, new C04076_aim(c03988_ahD.getTime(), c03988_ahD.getTarget()));
            }
            for (Pair pair : c03993_ahI.aBm()) {
                C03951_agT c03951_agT = ((C03952_agU)pair.getA()).aAC();
                this.effectFrames.put(string, new C04075_ail(c03951_agT.getClassName(), c03951_agT.start.longValue(), c03951_agT.end.longValue(), c03951_agT.getEffectSettings()));
            }
        }
    }

    public void d(@NotNull C03963_agf c03963_agf) {
        C03935_agD c03935_agD;
        for (Map.Entry<String, C04075_ail> entry : this.effectFrames.entrySet()) {
            C03951_agT c03951_agT;
            c03935_agD = c03963_agf.gc(entry.getKey());
            if (c03935_agD == null || (c03951_agT = entry.getValue().aAC()) == null) continue;
            C03954_agW.a(entry.getValue().aAC(), c03935_agD);
        }
        for (Map.Entry<String, Object> entry : this.jumpFrames.entrySet()) {
            c03935_agD = c03963_agf.gc(entry.getKey());
            if (c03935_agD == null) continue;
            c03935_agD.a(((C04076_aim)entry.getValue()).aCm());
        }
    }

    public List<C04073_aij> aCi() {
        return this.playerUpdates;
    }

    public Collection<Long> aCj() {
        return this.pauses;
    }
}

