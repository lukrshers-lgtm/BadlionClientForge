/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Maps
 *  org.joml.Vector3i
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02524_XH;
import org.joml.Vector3i;

public enum RenderDirection {
    DOWN(1, -1, "Down", N03430_b.NEGATIVE, N03429_a.Y, new Vector3i(0, -1, 0)),
    UP(0, -1, "Up", N03430_b.POSITIVE, N03429_a.Y, new Vector3i(0, 1, 0)),
    NORTH(3, 2, "North", N03430_b.NEGATIVE, N03429_a.Z, new Vector3i(0, 0, -1)),
    SOUTH(2, 0, "South", N03430_b.POSITIVE, N03429_a.Z, new Vector3i(0, 0, 1)),
    WEST(5, 1, "West", N03430_b.NEGATIVE, N03429_a.X, new Vector3i(-1, 0, 0)),
    EAST(4, 3, "East", N03430_b.POSITIVE, N03429_a.X, new Vector3i(1, 0, 0));

    private static final RenderDirection[] HORIZONTALS;
    public static final RenderDirection[] VALUES;
    private final String displayName;
    private final N03429_a axis;
    private final N03430_b axisDirection;
    private final Vector3i vector;
    private final int oppositeDirection;
    private final int horizontalIndex;

    private RenderDirection(int n2, int n3, String string2, N03430_b n03430_b, N03429_a n03429_a, Vector3i vector3i) {
        this.oppositeDirection = n2;
        this.horizontalIndex = n3;
        this.displayName = string2;
        this.axis = n03429_a;
        this.axisDirection = n03430_b;
        this.vector = vector3i;
    }

    public static RenderDirection getHorizontal(int n) {
        return HORIZONTALS[(int)C02524_XH.abs(n % HORIZONTALS.length)];
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public N03429_a getAxis() {
        return this.axis;
    }

    public N03430_b getAxisDirection() {
        return this.axisDirection;
    }

    public Vector3i getVector() {
        return this.vector;
    }

    public RenderDirection getClockWise() {
        switch (this) {
            case NORTH: {
                return EAST;
            }
            case EAST: {
                return SOUTH;
            }
            case SOUTH: {
                return WEST;
            }
            case WEST: {
                return NORTH;
            }
        }
        throw new IllegalStateException("Unable to get Y-rotated facing of " + (Object)((Object)this));
    }

    public RenderDirection getOpposite() {
        return VALUES[this.oppositeDirection];
    }

    public static RenderDirection fromMinecraftFacing(Enum<?> enum_) {
        if (enum_ == null) {
            return null;
        }
        return RenderDirection.fromMinecraftFacing(enum_.ordinal());
    }

    public static RenderDirection fromMinecraftFacing(int n) {
        return VALUES[n];
    }

    static {
        HORIZONTALS = new RenderDirection[4];
        for (RenderDirection renderDirection : VALUES = RenderDirection.values()) {
            if (!renderDirection.getAxis().isHorizontal()) continue;
            RenderDirection.HORIZONTALS[renderDirection.horizontalIndex] = renderDirection;
        }
    }

    public static enum N03431_c implements Predicate<RenderDirection>,
    Iterable<RenderDirection>
    {
        HORIZONTAL,
        VERTICAL;


        public RenderDirection[] facings() {
            switch (this) {
                case HORIZONTAL: {
                    return new RenderDirection[]{NORTH, EAST, SOUTH, WEST};
                }
                case VERTICAL: {
                    return new RenderDirection[]{UP, DOWN};
                }
            }
            throw new Error("Someone's been tampering with the universe!");
        }

        public RenderDirection random(Random random) {
            RenderDirection[] renderDirectionArray = this.facings();
            return renderDirectionArray[random.nextInt(renderDirectionArray.length)];
        }

        public boolean apply(RenderDirection renderDirection) {
            return renderDirection != null && renderDirection.getAxis().getPlane() == this;
        }

        @Override
        public Iterator<RenderDirection> iterator() {
            return Iterators.forArray((Object[])this.facings());
        }
    }

    public static enum N03430_b {
        POSITIVE(1, C01883_LC.cW("Towards positive")),
        NEGATIVE(-1, C01883_LC.cW("Towards negative"));

        private final int offset;
        private final String description;

        private N03430_b(int n2, String string2) {
            this.offset = n2;
            this.description = string2;
        }

        public int getOffset() {
            return this.offset;
        }

        public String toString() {
            return C01883_LC.translate(this.description, new Object[0]);
        }
    }

    public static enum N03429_a implements Predicate<RenderDirection>
    {
        X("x", N03431_c.HORIZONTAL),
        Y("y", N03431_c.VERTICAL),
        Z("z", N03431_c.HORIZONTAL);

        private static final Map<String, N03429_a> NAME_LOOKUP;
        private final String name;
        private final N03431_c plane;

        private N03429_a(String string2, N03431_c n03431_c) {
            this.name = string2;
            this.plane = n03431_c;
        }

        public static N03429_a byName(String string) {
            return string == null ? null : NAME_LOOKUP.get(string.toLowerCase(Locale.ROOT));
        }

        public String getName2() {
            return this.name;
        }

        public boolean isVertical() {
            return this.plane == N03431_c.VERTICAL;
        }

        public boolean isHorizontal() {
            return this.plane == N03431_c.HORIZONTAL;
        }

        public String toString() {
            return this.name;
        }

        public boolean apply(RenderDirection renderDirection) {
            return renderDirection != null && renderDirection.getAxis() == this;
        }

        public N03431_c getPlane() {
            return this.plane;
        }

        public String getName() {
            return this.name;
        }

        static {
            NAME_LOOKUP = Maps.newHashMap();
            for (N03429_a n03429_a : N03429_a.values()) {
                NAME_LOOKUP.put(n03429_a.getName2().toLowerCase(Locale.ROOT), n03429_a);
            }
        }
    }
}

