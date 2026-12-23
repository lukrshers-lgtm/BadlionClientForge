/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02399_Up;
import net.badlion.a.C05125_db;

final class C02255_SD
extends C02399_Up {
    private final C02399_Up aJv = C02399_Up.dF(C02108_PP.aGB.translate("options.graphics.fast.tooltip", new Object[0]));
    private final C02399_Up aJw = C02399_Up.dF(C02108_PP.aGB.translate("options.graphics.fancy.tooltip", new Object[0]));
    private final C02399_Up aJx = C02399_Up.dF(C02108_PP.aGB.translate("options.graphics.fabulous.tooltip", C02108_PP.aGB.translate("options.graphics.fabulous", new Object[0])));

    C02255_SD(boolean bl) {
        super(bl);
    }

    @Override
    public String[] Ty() {
        switch (C05125_db.minecraft.getGameSettings().ahH()) {
            case 0: {
                return this.aJv.Ty();
            }
            case 1: {
                return this.aJw.Ty();
            }
            case 2: {
                return this.aJx.Ty();
            }
        }
        return null;
    }
}

