/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C02425_VO;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04268_amS {
    public static final long bzd = 5000L;
    private final MutableInt renderStringId = new MutableInt(-1);
    private final String displayName;
    private final C02425_VO bze;
    private int amount;
    private long timestamp;

    public C04268_amS(String string, C02425_VO c02425_VO, int n) {
        this.displayName = string;
        this.bze = c02425_VO;
        this.amount = n;
        this.timestamp = System.currentTimeMillis();
    }

    public void add(int n) {
        this.amount += n;
        this.timestamp = this.amount == 0 ? (this.timestamp -= 5000L) : System.currentTimeMillis();
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public C02425_VO aOy() {
        return this.bze;
    }

    public int aOz() {
        return this.amount;
    }

    public long aOA() {
        return System.currentTimeMillis() - this.timestamp;
    }

    public MutableInt getRenderStringId() {
        return this.renderStringId;
    }
}

