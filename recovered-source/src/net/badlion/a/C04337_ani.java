/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C04337_ani {
    SPINE(new boolean[][]{{true, false, false}, {true, true, false}, {true, true, true}, {true, true, true}, {true, true, false}, {true, false, false}}),
    HELIX(new boolean[][]{{true, true, true, true}, {false, false, false, true}, {true, true, false, true}, {true, false, false, true}, {true, true, true, true}}),
    FOOTPRINT(new boolean[][]{{true, false, true, false, true}, {true, false, true, false, true}, {false, true, true, true, false}, {false, true, true, true, false}, {false, false, true, false, false}}),
    WEBBED(new boolean[][]{{false, false, false, true, false, false, false}, {true, false, false, true, false, false, true}, {false, true, false, true, false, true, false}, {false, false, true, true, true, false, false}}),
    CLAW(new boolean[][]{{false, true, false, true, false, false}, {true, false, true, false, true, false}, {false, true, false, true, true, false}, {false, false, true, true, true, true}, {false, false, false, false, true, false}}),
    TUSK(new boolean[][]{{false, false, true, false, false}, {false, true, false, true, false}, {true, false, false, false, false}, {false, true, false, false, false}, {false, false, true, true, true}}),
    CLUBBED(new boolean[][]{{false, true, true, true, true, false, false, false}, {true, false, false, false, false, true, false, false}, {false, true, false, false, false, false, true, true}, {false, false, false, false, false, false, true, true}}),
    UGLY(new boolean[][]{{false, true, false, false}, {true, true, true, false}, {true, true, true, true}, {true, true, true, true}, {true, true, true, false}, {false, true, false, false}});

    private final boolean[][] pattern;

    private C04337_ani(boolean[][] blArray) {
        this.pattern = blArray;
    }

    public int getWidth() {
        return this.pattern.length;
    }

    public int getHeight() {
        return this.pattern[0].length;
    }

    public boolean matches(int n, int n2) {
        return this.pattern[n][n2];
    }
}

