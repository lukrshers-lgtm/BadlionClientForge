/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.RenderDirection;

public enum C03306_aLu {
    NONE("none"),
    OPPOSITE("opposite"),
    ALL("all");

    final String key;

    private C03306_aLu(String string2) {
        this.key = string2;
    }

    public String toString() {
        return this.key;
    }

    public int getOrdinalFacing(RenderDirection renderDirection) {
        switch (this) {
            case NONE: {
                return renderDirection.ordinal();
            }
            case OPPOSITE: {
                return renderDirection.ordinal() / 2;
            }
        }
        return 0;
    }
}

