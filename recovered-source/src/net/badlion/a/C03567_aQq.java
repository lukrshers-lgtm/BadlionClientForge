/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.ResourceLocation;

public class C03567_aQq {
    public static final ResourceLocation[] cXg;

    private C03567_aQq() {
    }

    static {
        EnumDyeColor[] enumDyeColorArray = EnumDyeColor.values();
        cXg = new ResourceLocation[enumDyeColorArray.length];
        for (EnumDyeColor enumDyeColor : enumDyeColorArray) {
            ResourceLocation resourceLocation;
            String string = enumDyeColor.getName();
            if (string.equals("silver")) {
                string = "light_gray";
            }
            C03567_aQq.cXg[enumDyeColor.getMetadata()] = resourceLocation = new ResourceLocation("textures/entity/bed/" + string + ".png");
        }
    }
}

