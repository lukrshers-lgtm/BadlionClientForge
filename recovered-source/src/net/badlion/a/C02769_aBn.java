/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02358_UA;
import org.joml.Vector3f;

public class C02769_aBn {
    public Vector3f crx;
    public Vector3f cry;
    public List<N03688_a> crz;

    public C02769_aBn(Vector3f vector3f, Vector3f vector3f2, List<N03688_a> list) {
        this.crx = vector3f;
        this.cry = vector3f2;
        this.crz = list;
    }

    public static class N03688_a {
        public C02358_UA aYi;
        public int crA;
        public float[] crB;

        public N03688_a(C02358_UA c02358_UA, int n, float[] fArray) {
            this.aYi = c02358_UA;
            this.crA = n;
            this.crB = fArray;
        }
    }
}

