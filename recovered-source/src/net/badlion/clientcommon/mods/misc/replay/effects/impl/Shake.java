/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.misc.replay.effects.impl;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Random;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03951_agT;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C05996_ty;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableDouble;

@C02746_aBQ
public class Shake
extends C03951_agT {
    private final Random random = new Random();
    @C02746_aBQ
    private final MutableDouble intensity = new MutableDouble(1.0);

    public Shake(long l, long l2) {
        super(l, l2);
        this.effectFrameColor.setColor(-11114078);
    }

    @Override
    public C06310_zu<?> getSettings(boolean bl) {
        Object t = new C06309_zt().bT("replay-effects-effect-entry");
        C05996_ty c05996_ty = new C05996_ty(this, C01883_LC.cW("Shake Effect"));
        C06309_zt c06309_zt = c05996_ty.a(C01883_LC.cW("Intensity"), this.intensity, -2.5f, 2.5f, 0.01f);
        if (bl) {
            return c06309_zt;
        }
        ((C05996_ty)c05996_ty.d(c06309_zt)).wF();
        ((C06310_zu)t).d(c05996_ty);
        return t;
    }

    @Override
    public void applyEffect(long l) {
        if (this.isNotInRange(l)) {
            return;
        }
        C04006_ahV.cS(C04006_ahV.aBD() + (float)this.random.nextInt(2) - this.intensity.floatValue());
    }

    @Override
    public String getEffectSettings() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("intensity", (Number)Float.valueOf(this.intensity.floatValue()));
        return jsonObject.toString();
    }

    @Override
    public void deserialize(String string) {
        JsonObject jsonObject = new JsonParser().parse(string).getAsJsonObject();
        this.intensity.setValue(jsonObject.get("intensity").getAsDouble());
    }
}

