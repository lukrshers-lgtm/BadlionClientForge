/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01831_KD;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04055_aiR;
import net.badlion.a.C05097_d;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;

public class C04058_aiU
extends C04055_aiR {
    private final transient C01878_Ky apf = new C01831_KD(new C01837_KJ("Hello World!"));

    public C04058_aiU() {
        super("ExampleGuiComponentMod");
    }

    @C04045_aiH
    private void a(C05206_fC c05206_fC) {
    }

    @Override
    protected C05203_f aDY() {
        return new C05097_d(C05521_l.BOTTOM_CENTER, 0.2f, 0.2f, 2.0f);
    }

    @Override
    public String aDQ() {
        return "Example setting";
    }

    @Override
    public void disable() {
    }
}

