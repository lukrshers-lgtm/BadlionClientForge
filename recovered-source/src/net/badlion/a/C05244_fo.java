/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C05125_db;
import net.badlion.a.C05227_fX;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05244_fo
extends Event {
    private final C02599_Yd qA;
    private final C02367_UJ qw;

    public C05244_fo(C02599_Yd c02599_Yd, C02367_UJ c02367_UJ) {
        super(C06391_a.WORLD_SWITCH);
        this.qA = c02599_Yd;
        this.qw = c02367_UJ;
        if (this.lb()) {
            C05125_db.getInstance().getActiveModProfile().passEvent(new C05227_fX());
        }
    }

    public C02599_Yd kA() {
        return this.qA;
    }

    public C02367_UJ kw() {
        return this.qw;
    }

    public boolean lb() {
        return Objects.equals(this.qw, C05125_db.minecraft.UQ());
    }
}

