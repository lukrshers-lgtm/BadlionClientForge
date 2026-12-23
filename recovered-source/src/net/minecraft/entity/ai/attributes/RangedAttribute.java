/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai.attributes;

import net.minecraft.entity.ai.attributes.BaseAttribute;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.util.MathHelper;

public class RangedAttribute
extends BaseAttribute {
    private final double minimumValue;
    private final double maximumValue;
    private String description;

    public RangedAttribute(IAttribute iAttribute, String string, double d2, double d3, double d4) {
        super(iAttribute, string, d2);
        this.minimumValue = d3;
        this.maximumValue = d4;
        if (d3 > d4) {
            throw new IllegalArgumentException("Minimum value cannot be bigger than maximum value!");
        }
        if (d2 < d3) {
            throw new IllegalArgumentException("Default value cannot be lower than minimum value!");
        }
        if (d2 > d4) {
            throw new IllegalArgumentException("Default value cannot be bigger than maximum value!");
        }
    }

    public RangedAttribute setDescription(String string) {
        this.description = string;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    @Override
    public double clampValue(double d2) {
        d2 = MathHelper.clamp_double(d2, this.minimumValue, this.maximumValue);
        return d2;
    }
}

