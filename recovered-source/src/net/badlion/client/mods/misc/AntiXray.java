/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.misc;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03647_aah;
import net.minecraft.client.Minecraft;

@C02746_aBQ
public class AntiXray
extends C03647_aah {
    @Override
    protected void set(boolean bl) {
        Minecraft.getMinecraft().modelManager.setAntiXray(bl);
    }
}

