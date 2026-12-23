/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01536_Ea;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.emotes.emotes.Emote;

class C01537_Eb
implements C01343_At.N02094_a {
    final /* synthetic */ Emote adq;
    final /* synthetic */ C01536_Ea adr;

    C01537_Eb(C01536_Ea c01536_Ea, Emote emote) {
        this.adr = c01536_Ea;
        this.adq = emote;
    }

    @Override
    public void onClick() {
        C05125_db.ji.r(this.adq.id);
        C05125_db.getInstance().fI().zW();
    }
}

