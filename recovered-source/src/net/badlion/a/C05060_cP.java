/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;

class C05060_cP {
    static final /* synthetic */ int[] iz;

    static {
        iz = new int[ItemCameraTransforms.TransformType.values().length];
        try {
            C05060_cP.iz[ItemCameraTransforms.TransformType.THIRD_PERSON.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C05060_cP.iz[ItemCameraTransforms.TransformType.FIRST_PERSON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

