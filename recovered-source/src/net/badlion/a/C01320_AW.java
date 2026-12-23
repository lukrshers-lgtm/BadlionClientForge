/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01313_AP;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C02818_aCj;
import net.badlion.a.C05367_iE;

public class C01320_AW
extends C01313_AP {
    public C01320_AW(C05367_iE c05367_iE, C02818_aCj c02818_aCj) {
        super(c05367_iE, c02818_aCj);
        c02818_aCj.init();
        C01328_Ae c01328_Ae = (C01328_Ae)new C01328_Ae(c02818_aCj.bqj()).bT("chat-dm-menu-open-chat-flag");
        if (c02818_aCj.getChannel().equals("LC:INSIDER")) {
            c01328_Ae.bT("chat-dm-menu-open-chat-insider");
        }
        this.b(c01328_Ae, c02818_aCj.getName());
    }
}

