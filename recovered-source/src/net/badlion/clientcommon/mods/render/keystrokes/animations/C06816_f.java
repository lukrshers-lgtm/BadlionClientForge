/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.keystrokes.animations;

public interface C06816_f {
    public float bjt();

    public float bju();

    public void bjv();

    public void bjw();

    default public boolean isDone() {
        return this.bju() == 2.0f;
    }
}

