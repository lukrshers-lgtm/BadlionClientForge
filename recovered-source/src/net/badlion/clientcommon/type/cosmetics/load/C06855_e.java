/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.load;

import java.util.Objects;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05270_gN;

public final class C06855_e
implements C05270_gN {
    private final C03374_aNI type;
    private final int id;
    private final String cuW;
    private final int cuX;
    private final String suffix;
    private String cuY;

    public C06855_e(C03374_aNI c03374_aNI, int n, String string, int n2, String string2) {
        this.type = c03374_aNI;
        this.id = n;
        this.cuW = string;
        this.cuX = n2;
        this.suffix = string2;
    }

    public C06855_e(C03374_aNI c03374_aNI, int n, String string, String string2) {
        this(c03374_aNI, n, string, -1, string2);
    }

    public C06855_e(C03374_aNI c03374_aNI, int n, String string, int n2) {
        this(c03374_aNI, n, string, n2, null);
    }

    public C06855_e(C03374_aNI c03374_aNI, int n, String string) {
        this(c03374_aNI, n, string, -1, null);
    }

    public C03374_aNI buJ() {
        return this.type;
    }

    public int getId() {
        return this.id;
    }

    public String getModel() {
        return this.cuW;
    }

    public int buK() {
        return this.cuX;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public String getAsString() {
        String string = this.cuY;
        if (string == null) {
            int n;
            String string2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.type.name()).append('-').append(this.id);
            String string3 = this.cuW;
            if (string3 != null) {
                stringBuilder.append('-').append(string3);
            }
            if ((string2 = this.suffix) != null) {
                stringBuilder.append('-').append(string2);
            }
            if ((n = this.cuX) != -1) {
                stringBuilder.append('-').append(n);
            }
            this.cuY = stringBuilder.toString();
            return this.cuY;
        }
        return string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C06855_e c06855_e = (C06855_e)object;
        if (this.id != c06855_e.id) {
            return false;
        }
        if (this.cuX != c06855_e.cuX) {
            return false;
        }
        if (this.type != c06855_e.type) {
            return false;
        }
        if (!Objects.equals(this.cuW, c06855_e.cuW)) {
            return false;
        }
        return Objects.equals(this.suffix, c06855_e.suffix);
    }

    public int hashCode() {
        int n = this.type.hashCode();
        n = 31 * n + this.id;
        n = 31 * n + Objects.hashCode(this.cuW);
        n = 31 * n + this.cuX;
        n = 31 * n + Objects.hashCode(this.suffix);
        return n;
    }

    @Override
    public String nz() {
        return this.getAsString();
    }
}

