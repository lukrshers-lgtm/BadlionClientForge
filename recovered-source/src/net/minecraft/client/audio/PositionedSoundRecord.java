/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSound;
import net.minecraft.util.ResourceLocation;

public class PositionedSoundRecord
extends PositionedSound {
    public static PositionedSoundRecord create(ResourceLocation resourceLocation, float f2) {
        return new PositionedSoundRecord(resourceLocation, 0.25f, f2, false, 0, ISound.AttenuationType.NONE, 0.0f, 0.0f, 0.0f);
    }

    public static PositionedSoundRecord create(ResourceLocation resourceLocation) {
        return new PositionedSoundRecord(resourceLocation, 1.0f, 1.0f, false, 0, ISound.AttenuationType.NONE, 0.0f, 0.0f, 0.0f);
    }

    public static PositionedSoundRecord create(ResourceLocation resourceLocation, float f2, float f3, float f4) {
        return new PositionedSoundRecord(resourceLocation, 4.0f, 1.0f, false, 0, ISound.AttenuationType.LINEAR, f2, f3, f4);
    }

    public PositionedSoundRecord(ResourceLocation resourceLocation, float f2, float f3, float f4, float f5, float f6) {
        this(resourceLocation, f2, f3, false, 0, ISound.AttenuationType.LINEAR, f4, f5, f6);
    }

    private PositionedSoundRecord(ResourceLocation resourceLocation, float f2, float f3, boolean bl, int n, ISound.AttenuationType attenuationType, float f4, float f5, float f6) {
        super(resourceLocation);
        this.volume = f2;
        this.pitch = f3;
        this.xPosF = f4;
        this.yPosF = f5;
        this.zPosF = f6;
        this.repeat = bl;
        this.repeatDelay = n;
        this.attenuationType = attenuationType;
    }
}

