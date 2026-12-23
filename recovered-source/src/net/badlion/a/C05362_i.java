/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C05203_f;
import net.badlion.a.C05309_h;
import net.badlion.a.C05521_l;
import net.badlion.a.C05574_m;

@C05574_m
public class C05362_i
implements C05203_f {
    private transient C05309_h parent;
    protected String identifier;
    private final float xPos;
    private final float yPos;
    private final float widthPercent;
    private final float heightPercent;
    private transient float x;
    private transient float y;
    private transient float width;
    private transient float height;

    public C05362_i(float f2, float f3, float f4, float f5) {
        this.xPos = f2;
        this.yPos = f3;
        this.widthPercent = f4;
        this.heightPercent = f5;
    }

    void setParent(C05309_h c05309_h) {
        this.parent = c05309_h;
    }

    public C05309_h getParent() {
        return this.parent;
    }

    @Override
    public C05203_f matchesIdentifier(String string) {
        if (this.identifier != null && this.identifier.equalsIgnoreCase(string.toLowerCase(Locale.ROOT))) {
            return this;
        }
        return null;
    }

    @Override
    public void setIdentifier(String string) {
        this.identifier = string.toLowerCase(Locale.ROOT);
    }

    @Override
    public String getIdentifier() {
        return this.identifier;
    }

    @Override
    public void handleResize(int n, int n2) {
        this.x = this.parent.getX() + this.parent.getWidth() * this.xPos;
        this.y = this.parent.getY() + this.parent.getHeight() * this.yPos;
        this.width = this.parent.getWidth() * this.widthPercent;
        this.height = this.parent.getHeight() * this.heightPercent;
    }

    @Override
    public C05521_l getQuadrant() {
        return this.parent.getQuadrant();
    }

    @Override
    public float getXPercentage() {
        return this.xPos;
    }

    @Override
    public float getYPercentage() {
        return this.yPos;
    }

    @Override
    public float getX() {
        return this.x;
    }

    @Override
    public float getY() {
        return this.y;
    }

    @Override
    public float getWidth() {
        return this.width;
    }

    @Override
    public float getHeight() {
        return this.height;
    }

    @Override
    public void setPosition(C05521_l c05521_l, float f2, float f3) {
        throw new UnsupportedOperationException("Sub box position is determined by the parent grouped box");
    }

    @Override
    public void setSize(float f2, float f3) {
        throw new UnsupportedOperationException("Sub box size is determined by the parent grouped box");
    }

    @Override
    public float getActualXPos(float f2) {
        float f3 = f2 - this.width;
        if (this.parent != null) {
            switch (this.parent.getQuadrant()) {
                case TOP_LEFT: 
                case MIDDLE_LEFT: 
                case BOTTOM_LEFT: {
                    return this.x;
                }
                case TOP_CENTER: 
                case MIDDLE_CENTER: 
                case BOTTOM_CENTER: {
                    return this.x - f3 / 2.0f;
                }
                case TOP_RIGHT: 
                case MIDDLE_RIGHT: 
                case BOTTOM_RIGHT: {
                    return this.x - f3;
                }
            }
        }
        return this.x;
    }

    @Override
    public float getActualYPos(float f2) {
        float f3 = f2 - this.height;
        if (this.parent != null) {
            switch (this.parent.getQuadrant()) {
                case TOP_LEFT: 
                case TOP_CENTER: 
                case TOP_RIGHT: {
                    return this.y;
                }
                case MIDDLE_LEFT: 
                case MIDDLE_CENTER: 
                case MIDDLE_RIGHT: {
                    return this.y - f3 / 2.0f;
                }
                case BOTTOM_LEFT: 
                case BOTTOM_CENTER: 
                case BOTTOM_RIGHT: {
                    return this.y - f3;
                }
            }
        }
        return this.y;
    }

    @Override
    public C05203_f clone() {
        return new C05362_i(this.xPos, this.yPos, this.widthPercent, this.heightPercent);
    }
}

