/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.concurrent.TimeUnit;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06473_o;

class C06475_q
implements C06473_o.N07940_e {
    final /* synthetic */ String blm;
    final /* synthetic */ String Lf;
    final /* synthetic */ C06473_o bll;

    C06475_q(C06473_o c06473_o, String string, String string2) {
        this.bll = c06473_o;
        this.blm = string;
        this.Lf = string2;
    }

    @Override
    public void c(long l, long l2) {
        String string;
        boolean bl;
        boolean bl2 = bl = l > 2500L;
        if (l != -1L) {
            string = bl ? "\n\n" + C01883_LC.b("NOTE: The service took too long to respond, your original chat message was not sent.", new Object[0]) : "";
            C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.SUCCESS).lM(C01883_LC.b("Share Item", new Object[0])).aC(TimeUnit.SECONDS.toMillis(15L)).lN(C01883_LC.b("Item share success: {1}{0}To share it in chat, use '{3}', or type '[item]' while holding it in your hand.{4}", "\n", this.blm, l2, "[blcitem-" + l2 + "]", string)).byT());
        }
        if (!bl) {
            string = this.Lf.replace("[item]", "[blcitem-" + l2 + "]");
            C05125_db.minecraft.UQ().dP(string);
        }
    }

    @Override
    public void aEZ() {
        C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Share Item", new Object[0])).lN(C01883_LC.b("Item share ({0}) failed due to a service error, your item was not shared with other users.", this.blm)).byT());
    }
}

