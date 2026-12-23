/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01739_IR;
import net.badlion.a.C04199_alC;

public class C04467_aqF
extends C01348_Ay<C04467_aqF> {
    private final C04199_alC bOT;

    public C04467_aqF(C04199_alC c04199_alC, boolean bl) {
        this.bOT = c04199_alC;
        boolean bl2 = c04199_alC.aJE() != null && !c04199_alC.isDead();
        this.bT("spirit-leap-button");
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah(this.getName()).bT("spirit-leap-button-text");
        this.y(c01331_Ah);
        if (!bl2) {
            c01331_Ah.bT("spirit-leap-button-dead");
        } else if (bl) {
            c01331_Ah.bT("spirit-leap-button-opener");
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        this.bOT.g(this.np(), this.nq(), this.getHeight(), this.getHeight());
    }

    public String getName() {
        char c2 = '?';
        if (this.bOT.aJE() != null) {
            c2 = this.bOT.aJE().getFirstLetter();
        }
        return "[" + c2 + "] " + this.bOT.fs(true);
    }
}

