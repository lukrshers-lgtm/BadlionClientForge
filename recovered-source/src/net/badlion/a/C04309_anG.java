/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Stream;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02603_Yh;
import net.badlion.a.C04304_anB;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;

public class C04309_anG
implements C04304_anB<C04309_anG> {
    private final int x;
    private final int y;
    private final int z;

    public C04309_anG(int n, int n2, int n3) {
        this.x = n;
        this.y = n2;
        this.z = n3;
    }

    @Override
    public int getX() {
        return this.x;
    }

    @Override
    public int getY() {
        return this.y;
    }

    @Override
    public int getZ() {
        return this.z;
    }

    @Override
    public Stream<C04309_anG> aPZ() {
        C02525_XI c02525_XI = new C02525_XI(this.x, this.y, this.z);
        return Arrays.stream(RenderDirection.VALUES).map(renderDirection -> {
            C02554_Xl c02554_Xl = c02525_XI.a((RenderDirection)((Object)renderDirection), 1);
            C02603_Yh c02603_Yh = C05125_db.minecraft.kA().m(c02554_Xl);
            C04309_anG c04309_anG = null;
            if (c02603_Yh.isLoaded() && C05125_db.minecraft.kA().k(c02554_Xl).akL()) {
                c04309_anG = new C04309_anG(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
            }
            return c04309_anG;
        }).filter(Objects::nonNull);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C04309_anG c04309_anG = (C04309_anG)object;
        return this.x == c04309_anG.x && this.y == c04309_anG.y && this.z == c04309_anG.z;
    }

    public int hashCode() {
        return Objects.hash(this.x, this.y, this.z);
    }
}

