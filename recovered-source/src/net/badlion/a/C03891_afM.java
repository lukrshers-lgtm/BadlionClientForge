/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02565_Xw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05295_gm;
import org.apache.commons.lang3.mutable.MutableBoolean;

@C02744_aBO
public class C03891_afM {
    private final MutableBoolean partModePickable = new MutableBoolean(true);
    private final String mainGameName;
    private final String name;
    private final String joinCommand;
    private C02565_Xw.N03455_a keyBind = C02565_Xw.N03455_a.KEY_UNKNOWN;
    private boolean migratedKeys = false;
    private C05295_gm keybinding = new C05295_gm();

    public C03891_afM(String string, String string2, String string3) {
        this.mainGameName = string;
        this.name = string2;
        this.joinCommand = string3;
    }

    public MutableBoolean ayc() {
        return this.partModePickable;
    }

    public String getName() {
        return this.name;
    }

    public String ayd() {
        return this.joinCommand;
    }

    public String aye() {
        return this.mainGameName;
    }

    public C05295_gm ayf() {
        if (this.keybinding == null) {
            this.keybinding = new C05295_gm();
        }
        if (!this.migratedKeys) {
            this.keybinding.b(this.keyBind);
            this.migratedKeys = true;
        }
        return this.keybinding;
    }
}

