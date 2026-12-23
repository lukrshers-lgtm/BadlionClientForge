/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.C04942_azD;
import net.badlion.a.C04967_azc;
import org.jetbrains.annotations.NotNull;

public class C04968_azd {
    private final long handle;
    private final C04942_azD roomData;
    private final Set<C04967_azc> coI = new LinkedHashSet<C04967_azc>();

    public C04968_azd(long l, @NotNull C04942_azD c04942_azD) {
        this.handle = l;
        this.roomData = c04942_azD;
    }

    public long getHandle() {
        return this.handle;
    }

    public C04942_azD bnI() {
        return this.roomData;
    }

    public Set<C04967_azc> bnJ() {
        return this.coI;
    }

    public Optional<C04967_azc> as(long l) {
        return this.coI.stream().filter(c04967_azc -> c04967_azc.getHandle() == l).findFirst();
    }

    public boolean bnK() {
        return this.roomData.bnK();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C04968_azd c04968_azd = (C04968_azd)object;
        return this.handle == c04968_azd.handle && Objects.equals(this.roomData, c04968_azd.roomData);
    }

    public int hashCode() {
        return Objects.hash(this.handle, this.roomData);
    }
}

