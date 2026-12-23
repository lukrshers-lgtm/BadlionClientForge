/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;
import net.badlion.a.C04499_aql;
import net.badlion.a.C04500_aqm;
import net.badlion.a.C04503_aqp;
import org.jetbrains.annotations.NotNull;

public class C04509_aqv
extends C04496_aqi {
    private final Map<String, Map<String, C04499_aql>> bOx = new HashMap<String, Map<String, C04499_aql>>();
    private long bOy = 0L;

    public C04509_aqv(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    public void aWB() {
        Map<String, C04499_aql> map = this.bOx.get(this.aWi());
        if (map != null) {
            for (C04499_aql c04499_aql : map.values()) {
                if (!c04499_aql.selected) continue;
                c04499_aql.bOe = true;
            }
        }
    }

    public boolean S(String string, String string2) {
        return this.V((String)string, (String)string2).selected;
    }

    public void T(String string, String string2) {
        this.V((String)string, (String)string2).selected = true;
    }

    public boolean jo(String string) {
        Map<String, C04499_aql> map = this.bOx.get(string);
        if (map != null) {
            for (C04499_aql c04499_aql : map.values()) {
                if (!c04499_aql.selected) continue;
                return true;
            }
        }
        return false;
    }

    public void ji(String string) {
        this.bOx.remove(string);
    }

    public String a(String string, int n, int n2, int n3, int n4, String string2, boolean bl) {
        C04499_aql c04499_aql = this.V("textinput", string);
        c04499_aql.width = n3;
        c04499_aql.height = n4;
        int n5 = bl ? 2 : 1;
        this.a(n, n2, n3, n4, c04499_aql, n5);
        if (c04499_aql.selected) {
            this.a(c04499_aql);
        }
        boolean bl2 = (System.currentTimeMillis() - this.bOy) % 650L < 325L;
        boolean bl3 = (c04499_aql.bOi < c04499_aql.text.length() || c04499_aql.text.length() >= c04499_aql.bOf) && c04499_aql.selected;
        String string3 = this.a(string2, c04499_aql, bl2, bl3);
        if (this.aWe().bNZ) {
            this.a(n, n2, n3, n4, bl, c04499_aql, bl2, bl3, string3);
        }
        if (c04499_aql.bOe) {
            c04499_aql.selected = false;
            c04499_aql.bOe = false;
        }
        if (this.bNT.D(n - 4 * n5, n2 - 4 * n5, n3 + 8 * n5, n4 + 8 * n5)) {
            this.aWl().au(null);
        }
        return c04499_aql.text;
    }

    private void a(int n, int n2, int n3, int n4, boolean bl, C04499_aql c04499_aql, boolean bl2, boolean bl3, String string) {
        if (bl) {
            this.bNT.z(n - 2, n2 - 2, n3 + 4, n4 + 4);
        }
        this.bNT.A(n, n2, n3, n4);
        double d2 = (double)n4 / 10.0;
        this.bNT.pushState();
        this.bNT.w(n, n2, n3, n4);
        int n5 = (int)((double)n + (double)this.bNT.cq(c04499_aql.text.substring(c04499_aql.bOg, Math.max(c04499_aql.bOg, c04499_aql.bOi))) * d2);
        if (c04499_aql.selected && c04499_aql.bOh != c04499_aql.bOi) {
            int n6 = (int)((double)n + (double)this.bNT.cq(c04499_aql.text.substring(c04499_aql.bOg, Math.max(c04499_aql.bOg, c04499_aql.bOh))) * d2);
            this.bNT.f(n6 + 1, n2, n5 - n6, n4, -865704193);
        }
        this.bNT.b(string, n + 1, n2 + 1, !c04499_aql.text.equals("") || c04499_aql.selected, (float)d2);
        this.bNT.aWf();
        if (bl2 && bl3) {
            this.bNT.f(n5, n2, 1, n4, -3750202);
        }
    }

    @NotNull
    private String a(String string, C04499_aql c04499_aql, boolean bl, boolean bl2) {
        String string2 = c04499_aql.text;
        if (string2.equals("") && !c04499_aql.selected) {
            string2 = (Object)((Object)C02489_WZ.GRAY) + string;
        } else if (c04499_aql.selected) {
            string2 = c04499_aql.bOh != c04499_aql.bOi ? c04499_aql.text.substring(c04499_aql.bOg, Math.max(c04499_aql.bOg, Math.min(c04499_aql.bOi, c04499_aql.bOh))) + (Object)((Object)C02489_WZ.BLUE) + c04499_aql.text.substring(Math.min(c04499_aql.bOi, c04499_aql.bOh), Math.max(c04499_aql.bOi, c04499_aql.bOh)) + (Object)((Object)C02489_WZ.RESET) + c04499_aql.text.substring(Math.max(c04499_aql.bOi, c04499_aql.bOh)) : c04499_aql.text.substring(c04499_aql.bOg);
            if (bl && !bl2) {
                string2 = string2 + "_";
            }
        }
        return string2;
    }

    private void a(C04499_aql c04499_aql) {
        for (C04500_aqm c04500_aqm : this.aWt().aWx()) {
            if (!c04500_aqm.bOj) continue;
            if (c04500_aqm.key == 1) {
                c04499_aql.selected = false;
            }
            this.bNT.aWg().handleKeyPressOnState(c04499_aql, c04500_aqm.azr, c04500_aqm.key);
            this.bOy = System.currentTimeMillis();
        }
        this.aWt().aWx().clear();
    }

    private void a(int n, int n2, int n3, int n4, C04499_aql c04499_aql, int n5) {
        C04503_aqp c04503_aqp = this.bNT.B(n - 4 * n5, n2 - 4 * n5, n3 + 8 * n5, n4 + 8 * n5);
        if (c04503_aqp != null) {
            if (c04499_aql.selected) {
                this.bNT.aWg().handleMousePressOnState(c04499_aql, c04503_aqp.getButton(), c04503_aqp.x - n + 6, c04503_aqp.y - n2);
            }
            c04499_aql.selected = true;
            c04499_aql.bOe = false;
            this.bOy = System.currentTimeMillis();
        }
    }

    private C04499_aql V(String string, String string2) {
        C04499_aql c04499_aql;
        Map<String, C04499_aql> map = this.bOx.get(this.aWi());
        if (map == null) {
            map = new HashMap<String, C04499_aql>();
            this.bOx.put(this.aWi(), map);
        }
        if ((c04499_aql = map.get(string + "-" + string2)) == null) {
            c04499_aql = new C04499_aql(0, 0, 1000);
            map.put(string + "-" + string2, c04499_aql);
        }
        return c04499_aql;
    }
}

