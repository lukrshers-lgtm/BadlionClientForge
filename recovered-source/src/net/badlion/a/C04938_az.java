/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package net.badlion.a;

import net.badlion.a.C02115_PW;
import net.badlion.a.C04726_av;
import net.badlion.clientcommon.util.C06943_ac;
import org.lwjgl.input.Mouse;

class C04938_az
implements C06943_ac<C02115_PW> {
    final /* synthetic */ int eR;
    final /* synthetic */ int eS;
    final /* synthetic */ C04726_av eQ;

    C04938_az(C04726_av c04726_av, int n, int n2) {
        this.eQ = c04726_av;
        this.eR = n;
        this.eS = n2;
    }

    public void a(C02115_PW c02115_PW) {
        int n = 0;
        if (c02115_PW.aK(this.eR, this.eS)) {
            n = Mouse.getDWheel();
        }
        c02115_PW.a(this.eQ.width, this.eQ.height, this.eR, this.eS, n, C04726_av.a(this.eQ));
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.a((C02115_PW)object);
    }
}

