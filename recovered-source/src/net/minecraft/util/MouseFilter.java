/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public class MouseFilter {
    private float field_76336_a;
    private float field_76334_b;
    private float field_76335_c;

    public float smooth(float f2, float f3) {
        this.field_76336_a += f2;
        f2 = (this.field_76336_a - this.field_76334_b) * f3;
        this.field_76335_c += (f2 - this.field_76335_c) * 0.5f;
        if (f2 > 0.0f && f2 > this.field_76335_c || f2 < 0.0f && f2 < this.field_76335_c) {
            f2 = this.field_76335_c;
        }
        this.field_76334_b += f2;
        return f2;
    }

    public void reset() {
        this.field_76336_a = 0.0f;
        this.field_76334_b = 0.0f;
        this.field_76335_c = 0.0f;
    }
}

