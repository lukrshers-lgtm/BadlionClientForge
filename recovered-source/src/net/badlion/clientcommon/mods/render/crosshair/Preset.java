/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.crosshair;

import java.util.Objects;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.crosshair.PresetSnapshot;

@C02746_aBQ
public class Preset {
    @C02746_aBQ
    private final String id;
    @C02746_aBQ
    private final PresetSnapshot snapshot;
    private transient C02474_WK texture;

    public Preset(String string) {
        this(string, null);
    }

    public Preset(String string, PresetSnapshot presetSnapshot) {
        this.id = string;
        this.snapshot = presetSnapshot;
    }

    public PresetSnapshot getSnapshot() {
        return this.snapshot;
    }

    public C02474_WK getTexture() {
        if (this.snapshot != null) {
            return null;
        }
        if (this.texture == null) {
            this.texture = C05125_db.jd.dY(this.id);
        }
        return this.texture;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        Preset preset = (Preset)object;
        return this.id.equals(preset.id) && Objects.equals(this.snapshot, preset.snapshot);
    }

    public int hashCode() {
        if (this.snapshot == null) {
            return Objects.hash(this.id);
        }
        return Objects.hash(this.id, this.snapshot);
    }
}

