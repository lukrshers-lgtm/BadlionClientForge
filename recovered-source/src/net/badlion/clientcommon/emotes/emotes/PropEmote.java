/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05158_eH;
import net.badlion.a.C05193_eq;
import net.badlion.clientcommon.emotes.emotes.Emote;

@C02746_aBQ
public class PropEmote
extends Emote {
    @C02746_aBQ
    public List<String> props = new ArrayList<String>();

    public PropEmote() {
    }

    public PropEmote props(String ... stringArray) {
        this.props.addAll(Arrays.asList(stringArray));
        return this;
    }

    public PropEmote(String string, String string2, List<String> list) {
        this.title = string;
        this.id = string2;
        this.props.addAll(list);
    }

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        super.startAnimation(c05158_eH);
        this.setVisible(c05158_eH, true);
    }

    @Override
    public void stopAnimation(C05158_eH c05158_eH) {
        super.stopAnimation(c05158_eH);
        this.setVisible(c05158_eH, false);
    }

    public void setVisible(C05158_eH c05158_eH, boolean bl) {
        for (String string : this.props) {
            C05125_db.getInstance().fk().ah(string);
            C05193_eq c05193_eq = c05158_eH.q(string);
            if (c05193_eq == null) continue;
            c05193_eq.visible = bl;
        }
    }
}

