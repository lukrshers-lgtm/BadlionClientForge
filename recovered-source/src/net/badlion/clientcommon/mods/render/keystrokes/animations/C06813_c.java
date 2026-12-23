/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.keystrokes.animations;

import net.badlion.a.C01883_LC;
import net.badlion.a.C04727_avA;
import net.badlion.a.C04728_avB;
import net.badlion.a.C04729_avC;
import net.badlion.a.C04730_avD;
import net.badlion.a.C04731_avE;
import net.badlion.a.C04732_avF;
import net.badlion.a.C04733_avG;
import net.badlion.a.C04734_avH;
import net.badlion.a.C04735_avI;
import net.badlion.a.C04769_avq;
import net.badlion.a.C04770_avr;
import net.badlion.a.C04771_avs;
import net.badlion.a.C04772_avt;
import net.badlion.a.C04773_avu;
import net.badlion.a.C04774_avv;
import net.badlion.a.C04775_avw;
import net.badlion.a.C04776_avx;
import net.badlion.a.C04777_avy;
import net.badlion.a.C04778_avz;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06815_e;
import net.badlion.clientcommon.util.C07040_co;

public enum C06813_c {
    FILL(C01883_LC.cW("Fill"), C04775_avw::new),
    SMOOTH_FILL(C01883_LC.cW("Smooth Fill"), C04730_avD::new),
    RIPPLE(C01883_LC.cW("Ripple"), C04728_avB::new),
    COLLAPSE(C01883_LC.cW("Collapse"), C04770_avr::new),
    ZIPPER(C01883_LC.cW("Zipper"), C04735_avI::new),
    TRIANGULATE(C01883_LC.cW("Triangulate"), C04732_avF::new),
    SPIRAL(C01883_LC.cW("Spiral"), C04731_avE::new),
    SAND(C01883_LC.cW("Sand"), C04729_avC::new),
    CIRCULAR_FILL(C01883_LC.cW("Circular Fill"), C04769_avq::new),
    MULTI_SQUARE_FILL(C01883_LC.cW("Multi Square Fill"), C04727_avA::new),
    HEAD_FILL(C01883_LC.cW("Head Fill"), C04776_avx::new),
    CROSS_COLLAPSE(C01883_LC.cW("Cross Collapse"), C04771_avs::new),
    CROSS_GROW(C01883_LC.cW("Cross Grow"), C04772_avt::new),
    HORIZONTAL_COLLAPSE(C01883_LC.cW("Horizontal Collapse"), C04777_avy::new),
    HORIZONTAL_GROW(C01883_LC.cW("Horizontal Grow"), C04778_avz::new),
    VERTICAL_COLLAPSE(C01883_LC.cW("Vertical Collapse"), C04733_avG::new),
    VERTICAL_GROW(C01883_LC.cW("Vertical Grow"), C04734_avH::new),
    DIAGONAL_COLLAPSE(C01883_LC.cW("Diagonal Collapse"), C04773_avu::new),
    DIAGONAL_GROW(C01883_LC.cW("Diagonal Grow"), C04774_avv::new);

    private final String name;
    private final C07040_co<C06815_e> factory;

    private C06813_c(String string2, C07040_co<C06815_e> c07040_co) {
        this.name = string2;
        this.factory = c07040_co;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public C06815_e create() {
        return this.factory.get();
    }
}

