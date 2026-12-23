/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04970_azf;
import net.badlion.a.C05125_db;

public class C04967_azc {
    private final long handle;
    private final UUID mcUuid;
    private C04970_azf coG;
    private boolean coH;

    public C04967_azc(long l, UUID uUID) {
        this.handle = l;
        this.mcUuid = uUID;
    }

    public long getHandle() {
        return this.handle;
    }

    public UUID bnE() {
        return this.mcUuid;
    }

    public Optional<C04970_azf> bnF() {
        return this.coG == null ? Optional.empty() : Optional.of(this.coG);
    }

    public boolean bnG() {
        return this.coH && !this.bni() && !this.bnj();
    }

    public boolean bni() {
        if (this.bnH()) {
            return C04966_azb.bnB().bni();
        }
        return this.bnF().map(C04970_azf::bnN).orElse(false);
    }

    public boolean bnj() {
        if (this.bnH()) {
            return C04966_azb.bnB().bnj();
        }
        return this.bnF().map(C04970_azf::bnO).orElse(false);
    }

    public boolean bnH() {
        return Objects.equals(this.mcUuid, C05125_db.minecraft.lT().getPlayerUUID());
    }

    void a(C04970_azf c04970_azf) {
        this.coG = c04970_azf;
    }

    void gU(boolean bl) {
        this.coH = bl;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C04967_azc c04967_azc = (C04967_azc)object;
        return this.handle == c04967_azc.handle && Objects.equals(this.mcUuid, c04967_azc.mcUuid);
    }

    public int hashCode() {
        return Objects.hash(this.handle, this.mcUuid);
    }
}

