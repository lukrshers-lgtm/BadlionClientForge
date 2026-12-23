/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public class C02102_PJ {
    public final int id;
    public String name;
    private boolean aGt;
    public boolean talking;
    public boolean micMuted;
    public boolean soundMuted;
    public boolean whispering;
    public boolean commander;
    public int userTalkPower;
    public boolean aGu;

    public C02102_PJ(int n, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, int n2) {
        this.id = n;
        this.name = string;
        this.aGt = bl;
        this.talking = bl2;
        this.micMuted = bl3;
        this.soundMuted = bl4;
        this.whispering = bl5;
        this.commander = bl6;
        this.userTalkPower = n2;
        this.aGu = false;
    }

    public String getName() {
        if (this.aGt) {
            return C01883_LC.translate(this.name, new Object[0]);
        }
        return this.name;
    }
}

