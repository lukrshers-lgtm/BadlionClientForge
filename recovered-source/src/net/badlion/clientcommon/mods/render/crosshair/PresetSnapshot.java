/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.crosshair;

import java.util.Objects;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.mods.render.C06665_aq;

@C02746_aBQ
public class PresetSnapshot {
    @C02746_aBQ
    public final C06665_aq.N08190_b type;
    @C02746_aBQ
    public final C06665_aq.N08189_a dotType;
    @C02746_aBQ
    public final float width;
    @C02746_aBQ
    public final float height;
    @C02746_aBQ
    public final float gap;
    @C02746_aBQ
    public final float thickness;
    @C02746_aBQ
    public final float outlineThickness;
    @C02746_aBQ
    public final float dotSize;
    @C02746_aBQ
    public final float multiplier;
    @C02746_aBQ
    public final boolean outline;
    @C02746_aBQ
    public final boolean dot;
    @C02746_aBQ
    public final boolean dotOutline;
    @C02746_aBQ
    public final boolean guiModScale;
    @C02746_aBQ
    public final C02797_aCO crosshairColor;
    @C02746_aBQ
    public final C02797_aCO outlineColor;
    @C02746_aBQ
    public final C02797_aCO dotColor;
    private transient C06665_aq.N08190_b oldType;
    private transient C06665_aq.N08189_a oldDotType;
    private transient float oldWidth;
    private transient float oldHeight;
    private transient float oldGap;
    private transient float oldThickness;
    private transient float oldOutlineThickness;
    private transient float oldDotSize;
    private transient float oldMultiplier;
    private transient boolean oldOutline;
    private transient boolean oldDot;
    private transient boolean oldDotOutline;
    private transient boolean oldGuiModScale;
    private transient C02797_aCO oldCrosshairColor;
    private transient C02797_aCO oldOutlineColor;
    private transient C02797_aCO oldDotColor;

    public PresetSnapshot(C06665_aq.N08190_b n08190_b, C06665_aq.N08189_a n08189_a, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean bl, boolean bl2, boolean bl3, boolean bl4, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3) {
        this.type = n08190_b;
        this.dotType = n08189_a;
        this.width = f2;
        this.height = f3;
        this.gap = f4;
        this.thickness = f5;
        this.outlineThickness = f6;
        this.dotSize = f7;
        this.multiplier = f8;
        this.outline = bl;
        this.dot = bl2;
        this.dotOutline = bl3;
        this.guiModScale = bl4;
        this.crosshairColor = c02797_aCO;
        this.outlineColor = c02797_aCO2;
        this.dotColor = c02797_aCO3;
    }

    public void apply(C06665_aq c06665_aq) {
        this.oldType = c06665_aq.selected;
        this.oldDotType = c06665_aq.dotType;
        this.oldWidth = c06665_aq.width;
        this.oldHeight = c06665_aq.height;
        this.oldGap = c06665_aq.gap;
        this.oldThickness = c06665_aq.thickness;
        this.oldOutlineThickness = c06665_aq.outlineThickness.floatValue();
        this.oldDotSize = c06665_aq.dotSize.floatValue();
        this.oldMultiplier = c06665_aq.multiplier.floatValue();
        this.oldOutline = c06665_aq.outline.booleanValue();
        this.oldDot = c06665_aq.dot.booleanValue();
        this.oldDotOutline = c06665_aq.dotOutline.booleanValue();
        this.oldGuiModScale = c06665_aq.useGuiModScale.booleanValue();
        this.oldCrosshairColor = c06665_aq.crosshairColor;
        this.oldOutlineColor = c06665_aq.outlineColor;
        this.oldDotColor = c06665_aq.dotColor;
        c06665_aq.selected = this.type;
        c06665_aq.dotType = this.dotType;
        c06665_aq.width = this.width;
        c06665_aq.height = this.height;
        c06665_aq.gap = this.gap;
        c06665_aq.thickness = this.thickness;
        c06665_aq.outlineThickness.setValue((double)this.outlineThickness);
        c06665_aq.dotSize.setValue((double)this.dotSize);
        c06665_aq.multiplier.setValue((double)this.multiplier);
        c06665_aq.outline.setValue(this.outline);
        c06665_aq.dot.setValue(this.dot);
        c06665_aq.dotOutline.setValue(this.dotOutline);
        c06665_aq.useGuiModScale.setValue(this.guiModScale);
        c06665_aq.crosshairColor = this.crosshairColor;
        c06665_aq.outlineColor = this.outlineColor;
        c06665_aq.dotColor = this.dotColor;
    }

    public void restore(C06665_aq c06665_aq) {
        c06665_aq.selected = this.oldType;
        c06665_aq.dotType = this.oldDotType;
        c06665_aq.width = this.oldWidth;
        c06665_aq.height = this.oldHeight;
        c06665_aq.gap = this.oldGap;
        c06665_aq.thickness = this.oldThickness;
        c06665_aq.outlineThickness.setValue((double)this.oldOutlineThickness);
        c06665_aq.dotSize.setValue((double)this.oldDotSize);
        c06665_aq.multiplier.setValue((double)this.oldMultiplier);
        c06665_aq.outline.setValue(this.oldOutline);
        c06665_aq.dot.setValue(this.oldDot);
        c06665_aq.dotOutline.setValue(this.oldDotOutline);
        c06665_aq.useGuiModScale.setValue(this.oldGuiModScale);
        c06665_aq.crosshairColor = this.oldCrosshairColor;
        c06665_aq.outlineColor = this.oldOutlineColor;
        c06665_aq.dotColor = this.oldDotColor;
    }

    public void tickColors() {
        this.crosshairColor.awr();
        this.outlineColor.awr();
        this.dotColor.awr();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        PresetSnapshot presetSnapshot = (PresetSnapshot)object;
        return Float.compare(presetSnapshot.width, this.width) == 0 && Float.compare(presetSnapshot.height, this.height) == 0 && Float.compare(presetSnapshot.gap, this.gap) == 0 && Float.compare(presetSnapshot.thickness, this.thickness) == 0 && Float.compare(presetSnapshot.outlineThickness, this.outlineThickness) == 0 && Float.compare(presetSnapshot.dotSize, this.dotSize) == 0 && Float.compare(presetSnapshot.multiplier, this.multiplier) == 0 && this.outline == presetSnapshot.outline && this.dot == presetSnapshot.dot && this.dotOutline == presetSnapshot.dotOutline && this.guiModScale == presetSnapshot.guiModScale && this.type == presetSnapshot.type && this.dotType == presetSnapshot.dotType && this.crosshairColor.equals(presetSnapshot.crosshairColor) && this.outlineColor.equals(presetSnapshot.outlineColor) && this.dotColor.equals(presetSnapshot.dotColor);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.dotType, Float.valueOf(this.width), Float.valueOf(this.height), Float.valueOf(this.gap), Float.valueOf(this.thickness), Float.valueOf(this.outlineThickness), Float.valueOf(this.dotSize), Float.valueOf(this.multiplier), this.outline, this.dot, this.dotOutline, this.guiModScale, this.crosshairColor, this.outlineColor, this.dotColor});
    }
}

