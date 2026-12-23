/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.util.ResourceLocation;

public class SoundPoolEntry {
    private final ResourceLocation location;
    private final boolean streamingSound;
    private double pitch;
    private double volume;

    public SoundPoolEntry(ResourceLocation resourceLocation, double d2, double d3, boolean bl) {
        this.location = resourceLocation;
        this.pitch = d2;
        this.volume = d3;
        this.streamingSound = bl;
    }

    public SoundPoolEntry(SoundPoolEntry soundPoolEntry) {
        this.location = soundPoolEntry.location;
        this.pitch = soundPoolEntry.pitch;
        this.volume = soundPoolEntry.volume;
        this.streamingSound = soundPoolEntry.streamingSound;
    }

    public ResourceLocation getSoundPoolEntryLocation() {
        return this.location;
    }

    public double getPitch() {
        return this.pitch;
    }

    public void setPitch(double d2) {
        this.pitch = d2;
    }

    public double getVolume() {
        return this.volume;
    }

    public void setVolume(double d2) {
        this.volume = d2;
    }

    public boolean isStreamingSound() {
        return this.streamingSound;
    }
}

