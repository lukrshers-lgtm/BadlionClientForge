/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.C02057_OR;
import net.badlion.a.C02062_OW;
import net.badlion.a.C02063_OX;
import net.badlion.a.C02064_OY;

public class C02060_OU {
    private final Map<C02062_OW, C02057_OR> aEF = new EnumMap<C02062_OW, C02057_OR>(C02062_OW.class);
    private C02062_OW aEG = null;
    private C02057_OR aEH = null;

    public C02060_OU() {
        C02064_OY c02064_OY = new C02064_OY();
        C02063_OX c02063_OX = new C02063_OX();
        this.a(C02062_OW.CHUNK_SHADOW, c02064_OY);
        this.a(C02062_OW.CHUNK_SHADOW_CUTOUT, c02064_OY);
        this.a(C02062_OW.SOLID, c02063_OX);
        this.a(C02062_OW.CUTOUT, c02063_OX);
        this.a(C02062_OW.CUTOUT_MIPPED, c02063_OX);
        this.a(C02062_OW.TRANSLUCENT, c02063_OX);
    }

    public void a(C02062_OW c02062_OW) {
        if (this.aEG != null) {
            String string = String.format("Trying to start stage %s while %s has not ended yet!", new Object[]{c02062_OW, this.aEG});
            throw new IllegalStateException(string);
        }
        C02057_OR c02057_OR = this.aEF.get((Object)c02062_OW);
        if (c02057_OR != null) {
            c02057_OR.enable();
            this.aEH = c02057_OR;
        }
        this.aEG = c02062_OW;
    }

    public void b(C02062_OW c02062_OW) {
        if (this.aEG != c02062_OW) {
            String string = String.format("Trying to end stage %s but it was never started!", new Object[]{c02062_OW});
            throw new IllegalStateException(string);
        }
        if (this.aEH != null) {
            this.aEH.disable();
            this.aEH = null;
        }
        this.aEG = null;
    }

    public <T extends C02057_OR> T c(C02062_OW c02062_OW) {
        return (T)this.aEF.get((Object)c02062_OW);
    }

    public void a(C02062_OW c02062_OW, C02057_OR c02057_OR) {
        this.aEF.put(c02062_OW, c02057_OR);
    }

    public void d(C02062_OW c02062_OW) {
        this.aEF.remove((Object)c02062_OW);
    }

    public <T extends C02057_OR> T RN() {
        return (T)this.aEH;
    }

    public C02062_OW RO() {
        return this.aEG;
    }

    public void reload() {
        for (C02057_OR c02057_OR : this.aEF.values()) {
            c02057_OR.reload();
        }
    }
}

