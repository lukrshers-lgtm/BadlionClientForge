/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package net.badlion.a;

import net.badlion.a.C02492_Wc;
import org.joml.Matrix4f;

public interface C02491_Wb {
    public void b(String var1, int var2, int var3);

    public void a(N03367_a var1, float var2);

    public void b(N03367_a var1, float var2);

    public void a(C02492_Wc var1);

    public C02492_Wc a(N03367_a var1);

    public Matrix4f p(String var1);

    public static enum N03367_a {
        BIPED_HEAD,
        BIPED_HEADWEAR,
        BIPED_BODY,
        BIPED_RIGHT_ARM,
        BIPED_LEFT_ARM,
        BIPED_RIGHT_LEG,
        BIPED_LEFT_LEG,
        PLAYER_LEFT_ARMWEAR,
        PLAYER_RIGHT_ARMWEAR,
        PLAYER_LEFT_LEGWEAR,
        PLAYER_RIGHT_LEGWEAR,
        PLAYER_BODY_WEAR,
        PLAYER_CLOAK;

        public static final N03367_a[] BODY_PARTS;

        static {
            BODY_PARTS = N03367_a.values();
        }
    }
}

