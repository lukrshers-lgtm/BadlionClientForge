/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04849_axQ;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04918_ayg;
import net.badlion.a.C04920_ayi;
import net.badlion.a.C04934_ayw;

@C02744_aBO
public class C04919_ayh {
    private static final Map<String, C04617_asx.N05870_b> SKYTILS_ISLAND_NAMES = new C04920_ayi();
    private String name;
    private List<C04918_ayg> waypoints;
    private String island;

    public C04852_axT bmK() {
        C04852_axT c04852_axT = new C04852_axT();
        c04852_axT.lc(this.name);
        C04849_axQ c04849_axQ = c04852_axT.bmy();
        if (this.island != null) {
            Object object = SKYTILS_ISLAND_NAMES.get(this.island);
            if (object != null) {
                c04849_axQ.a((C04617_asx.N05870_b)((Object)object));
            } else {
                c04849_axQ.b(C04934_ayw.TYPE).setValue(false);
            }
        } else {
            c04849_axQ.b(C04934_ayw.TYPE).setValue(false);
        }
        for (C04918_ayg c04918_ayg : this.waypoints) {
            c04852_axT.a(c04918_ayg.bmI());
        }
        return c04852_axT;
    }

    public void lg(String string) {
        this.island = string;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void a(C04918_ayg c04918_ayg) {
        if (this.waypoints == null) {
            this.waypoints = new ArrayList<C04918_ayg>();
        }
        this.waypoints.add(c04918_ayg);
    }
}

