/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.function.Function;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;

public enum C04300_amy {
    PICKAXE(C02540_XX::akF, C02442_Vf::aai),
    AXE(C02540_XX::akG, C02442_Vf::aaj),
    SHOVEL(C02540_XX::akH, C02442_Vf::aan);

    private final Function<C02540_XX, Boolean> isCorrectTool;
    private final Function<C02442_Vf, Boolean> isToolType;

    private C04300_amy(Function<C02540_XX, Boolean> function, Function<C02442_Vf, Boolean> function2) {
        this.isCorrectTool = function;
        this.isToolType = function2;
    }

    public static Optional<C04300_amy> of(C02442_Vf c02442_Vf) {
        for (C04300_amy c04300_amy : C04300_amy.values()) {
            if (!c04300_amy.isToolType.apply(c02442_Vf).booleanValue()) continue;
            return Optional.of(c04300_amy);
        }
        return Optional.empty();
    }

    public boolean isCorrectFor(C02541_XY c02541_XY) {
        return this.isCorrectTool.apply(c02541_XY.alX());
    }
}

