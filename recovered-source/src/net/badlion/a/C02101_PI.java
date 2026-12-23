/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02102_PJ;

public class C02101_PI {
    public final int channelId;
    public final List<C02101_PI> aGm;
    public final List<C02102_PJ> aGn;
    public final Object aGo = new Object();
    public int channelOrder;
    public boolean aGp;
    public String name;
    public boolean visible;
    public int aGq;
    public boolean aGr;
    public int aGs;
    public int y;
    public boolean toggled = false;

    public C02101_PI(int n, int n2, String string, boolean bl, int n3, boolean bl2, int n4) {
        this.channelId = n;
        this.channelOrder = n2;
        this.aGm = new ArrayList<C02101_PI>();
        this.aGn = new ArrayList<C02102_PJ>();
        this.aGp = string.matches("\\[.*spacer.*\\].*");
        this.name = string;
        this.visible = bl;
        this.aGq = n3;
        this.aGr = bl2;
        this.aGs = n4;
        this.y = -1;
    }
}

