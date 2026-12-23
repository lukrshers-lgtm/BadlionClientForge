/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04783_awD;
import net.badlion.a.C04786_awG;
import net.badlion.a.C04789_awJ;
import net.badlion.a.C04795_awP;
import net.badlion.a.C04796_awQ;
import net.badlion.a.RenderDirection;

public interface C04784_awE {
    public C04796_awQ createWorld(C04786_awG var1);

    public C04783_awD getRenderSchematic();

    public C04789_awJ getPrinter();

    public boolean flip(C04796_awQ var1, RenderDirection var2, boolean var3);

    public boolean rotate(C04796_awQ var1, RenderDirection var2, boolean var3);

    public List<C04795_awP> getMaterials(C02374_UQ var1, C04796_awQ var2, C02599_Yd var3);
}

