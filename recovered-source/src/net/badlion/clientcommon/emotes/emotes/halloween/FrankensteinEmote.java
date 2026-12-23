/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes.halloween;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import net.badlion.clientcommon.emotes.emotes.emoticons.LightningEmote;

@C02746_aBQ
public class FrankensteinEmote
extends PropEmote {
    public FrankensteinEmote() {
        this.props("prop_table", "prop_frankenstein_bolts");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n > 5 && n < 25) {
            LightningEmote.renderLightning(-1.3f, 0.0, -0.5);
        }
    }
}

