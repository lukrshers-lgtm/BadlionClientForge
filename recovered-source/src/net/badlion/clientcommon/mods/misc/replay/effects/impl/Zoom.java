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
import net.badlion.a.C01883_LC;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03951_agT;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C05996_ty;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableDouble;

@C02746_aBQ
public class Zoom
extends C03951_agT {
    private final double initialFOV = C04006_ahV.aBF();
    @C02746_aBQ
    private final MutableDouble cameraZoom = new MutableDouble(30.0);

    public Zoom(long l, long l2) {
        super(l, l2);
        this.effectFrameColor.setColor(-11678004);
    }

    @Override
    public C06310_zu<?> getSettings(boolean bl) {
        Object t = new C06309_zt().bT("replay-effects-effect-entry");
        C05996_ty c05996_ty = new C05996_ty(this, C01883_LC.cW("Zoom Effect"));
        C06309_zt c06309_zt = c05996_ty.a(C01883_LC.cW("Zoom"), this.cameraZoom, 30.0f, 110.0f, 0.01f);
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
        float f2 = (float)this.initialFOV;
        float f3 = this.cameraZoom.floatValue();
        long l2 = this.start.longValue();
        long l3 = this.end.longValue();
        float f4 = f2 + (f3 - f2) / (float)(l3 - l2) * (float)(l - l2);
        C04006_ahV.cT(f4);
    }

    @Override
    public String getEffectSettings() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("cameraZoom", (Number)this.cameraZoom.doubleValue());
        return jsonObject.toString();
    }

    @Override
    public void deserialize(String string) {
        JsonObject jsonObject = new JsonParser().parse(string).getAsJsonObject();
        this.cameraZoom.setValue(jsonObject.get("cameraZoom").getAsDouble());
    }
}

