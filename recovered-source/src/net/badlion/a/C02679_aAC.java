/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.joml.Vector2i
 */
package net.badlion.a;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import org.joml.Vector2i;

public enum C02679_aAC {
    UP(new Vector2i(0, 1)),
    DOWN(new Vector2i(0, -1)),
    RIGHT(new Vector2i(1, 0)),
    LEFT(new Vector2i(-1, 0));

    private static final Collection<C02679_aAC> DIRECTIONS;
    private final Vector2i vector;

    private C02679_aAC(Vector2i vector2i) {
        this.vector = vector2i;
    }

    public Vector2i getVector() {
        return this.vector;
    }

    public static Collection<C02679_aAC> directions() {
        return DIRECTIONS;
    }

    static {
        DIRECTIONS = ImmutableList.copyOf((Object[])C02679_aAC.values());
    }
}

