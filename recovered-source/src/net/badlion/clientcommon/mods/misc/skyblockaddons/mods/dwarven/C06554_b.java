/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import java.util.HashMap;
import net.badlion.a.C04614_asu;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;

final class C06554_b
extends HashMap<C04614_asu, DwarvenMinesData.State> {
    C06554_b() {
        this.put(C04614_asu.CONTROL_SWITCH, DwarvenMinesData.State.COLLECTED);
        this.put(C04614_asu.FTX_3070, DwarvenMinesData.State.MISSING);
        this.put(C04614_asu.ELECTRON_TRANSMITTER, DwarvenMinesData.State.MISSING);
        this.put(C04614_asu.ROBOTRON_REFLECTOR, DwarvenMinesData.State.GIVEN);
        this.put(C04614_asu.SYNTHETIC_HEART, DwarvenMinesData.State.GIVEN);
        this.put(C04614_asu.SUPERLITE_MOTOR, DwarvenMinesData.State.MISSING);
    }
}

