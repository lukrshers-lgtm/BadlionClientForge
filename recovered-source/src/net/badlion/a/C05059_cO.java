/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.util.C06936_aV;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;

public class C05059_cO {
    @C02746_aBQ
    public static C06936_aV from(ItemCameraTransforms.TransformType transformType) {
        switch (transformType) {
            case THIRD_PERSON: {
                return C06936_aV.THIRD_PERSON_RIGHT_HAND;
            }
            case FIRST_PERSON: {
                return C06936_aV.FIRST_PERSON_RIGHT_HAND;
            }
        }
        return null;
    }
}

