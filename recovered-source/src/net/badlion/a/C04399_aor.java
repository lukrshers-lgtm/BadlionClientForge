/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.stream.Stream;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04377_aoV;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public abstract class C04399_aor
extends C04054_aiQ {
    protected Optional<C02367_UJ> aGS() {
        if (!C04083_ait.bhG.aGR() || C04083_ait.bhG.aGK() != C04377_aoV.RIFTSTALKER_BLOODFIEND) {
            return Optional.empty();
        }
        return C04083_ait.bhG.aGS();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C04617_asx.isInTheRift() && C04617_asx.getCurrentRiftArea() == C04617_asx.N05869_a.STILLGORE_CHATEAU;
    }

    protected Stream<String> aRs() {
        return this.P(0.2, 2.0, 1.0).map(C02367_UJ::WR);
    }

    protected Stream<C02367_UJ> P(double d2, double d3, double d4) {
        return this.Q(d2, d3, d4).filter(c02367_UJ -> c02367_UJ.WP() && c02367_UJ.WQ() && c02367_UJ.WR() != null);
    }

    protected Stream<C02367_UJ> Q(double d2, double d3, double d4) {
        if (!C04083_ait.bhG.aGR() || C04083_ait.bhG.aGK() != C04377_aoV.RIFTSTALKER_BLOODFIEND) {
            return Stream.empty();
        }
        C02367_UJ c02367_UJ = C04083_ait.bhG.aGT().orElse(null);
        if (c02367_UJ == null) {
            return Stream.empty();
        }
        double d5 = c02367_UJ.lO() - d2 / 2.0;
        double d6 = c02367_UJ.lP() - d3;
        double d7 = c02367_UJ.lQ() - d2 / 2.0;
        double d8 = d3 + d4;
        return C05125_db.minecraft.kA().e(d5, d6, d7, d5 + d2, d6 + d8, d7 + d2).stream();
    }
}

