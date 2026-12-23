/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04205_alI;

public class C04201_alE {
    private final List<C04199_alC> players;
    private final C04205_alI bwf;

    public C04201_alE(List<C04199_alC> list, C04205_alI c04205_alI) {
        this.players = list;
        this.bwf = c04205_alI;
    }

    public String c(C04199_alC c04199_alC) {
        String string = this.bwf.fu(false);
        C02489_WZ c02489_WZ = this.bwf.aLB().getChatColor();
        String string2 = (Object)((Object)c02489_WZ) + string + " (" + (Object)((Object)this.bwf.aLB()) + ")";
        if (!this.aLA()) {
            StringBuilder stringBuilder = new StringBuilder(" Stacked with ");
            boolean bl = true;
            for (C04199_alC c04199_alC2 : this.players) {
                if (c04199_alC2 == c04199_alC) continue;
                if (!bl) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(c04199_alC2.fs(true));
                bl = false;
            }
            string2 = string2 + stringBuilder.toString();
        }
        return string2;
    }

    public boolean aLA() {
        return this.players.size() == 1;
    }
}

