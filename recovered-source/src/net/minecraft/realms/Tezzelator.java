/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.realms.RealmsBufferBuilder;
import net.minecraft.realms.RealmsVertexFormat;

public class Tezzelator {
    public static Tessellator t = Tessellator.getInstance();
    public static final Tezzelator instance = new Tezzelator();

    public void end() {
        t.draw();
    }

    public Tezzelator vertex(double d2, double d3, double d4) {
        t.getWorldRenderer().pos(d2, d3, d4);
        return this;
    }

    public void color(float f2, float f3, float f4, float f5) {
        t.getWorldRenderer().color(f2, f3, f4, f5);
    }

    public void tex2(short s, short s2) {
        t.getWorldRenderer().lightmap(s, s2);
    }

    public void normal(float f2, float f3, float f4) {
        t.getWorldRenderer().normal(f2, f3, f4);
    }

    public void begin(int n, RealmsVertexFormat realmsVertexFormat) {
        t.getWorldRenderer().begin(n, realmsVertexFormat.getVertexFormat());
    }

    public void endVertex() {
        t.getWorldRenderer().endVertex();
    }

    public void offset(double d2, double d3, double d4) {
        t.getWorldRenderer().setTranslation(d2, d3, d4);
    }

    public RealmsBufferBuilder color(int n, int n2, int n3, int n4) {
        return new RealmsBufferBuilder(t.getWorldRenderer().color(n, n2, n3, n4));
    }

    public Tezzelator tex(double d2, double d3) {
        t.getWorldRenderer().tex(d2, d3);
        return this;
    }
}

