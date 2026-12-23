/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public abstract class C06622_a {
    @C02746_aBQ
    protected MutableDouble opacity = new MutableDouble(0.0);
    @C02746_aBQ
    protected MutableBoolean enabled = new MutableBoolean(false);

    public boolean isEnabled() {
        boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().isEnabled();
        return bl && this.enabled.getValue() != false;
    }

    public void reset() {
        this.enabled.setValue(false);
        this.opacity.setValue(0.0);
    }

    @C02746_aBQ
    public abstract void setupWaterFog(Object var1);

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public MutableDouble getOpacity() {
        return this.opacity;
    }
}

