/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03935_agD;
import net.badlion.a.C03963_agf;
import net.badlion.a.C03988_ahD;
import net.badlion.a.C05125_db;
import net.badlion.a.C05893_sA;

public class C04026_ahp
implements C03988_ahD {
    private long time;
    private String aiS;

    public C04026_ahp(long l, String string) {
        this.time = l;
        this.aiS = string;
    }

    @Override
    public String getTarget() {
        return this.aiS;
    }

    @Override
    public void setTarget(String string) {
        this.aiS = string;
    }

    @Override
    public long getTime() {
        return this.time;
    }

    @Override
    public void setTime(long l) {
        this.time = l;
    }

    @Override
    public void c(C03963_agf c03963_agf) {
        C03935_agD c03935_agD = c03963_agf.gc(this.aiS);
        c03963_agf.gb(this.aiS);
        c03963_agf.a(c03935_agD);
        C05893_sA c05893_sA = C05125_db.getInstance().fI().r(C05893_sA.class);
        if (c05893_sA != null) {
            c05893_sA.bs(this.aiS);
        }
    }
}

