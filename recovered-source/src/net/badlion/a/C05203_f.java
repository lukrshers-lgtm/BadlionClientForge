/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05521_l;

public interface C05203_f {
    public C05203_f matchesIdentifier(String var1);

    public void setIdentifier(String var1);

    public String getIdentifier();

    public void handleResize(int var1, int var2);

    public C05521_l getQuadrant();

    public float getXPercentage();

    public float getYPercentage();

    public float getX();

    public float getY();

    public float getActualXPos(float var1);

    public float getActualYPos(float var1);

    public float getWidth();

    public float getHeight();

    public void setPosition(C05521_l var1, float var2, float var3);

    public void setSize(float var1, float var2);

    public C05203_f clone();
}

