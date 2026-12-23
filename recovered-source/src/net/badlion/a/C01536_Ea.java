/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01537_Eb;
import net.badlion.a.C01544_Ei;
import net.badlion.a.C01739_IR;
import net.badlion.clientcommon.emotes.emotes.Emote;

public class C01536_Ea
extends C01544_Ei<C01536_Ea> {
    private final Emote emote;

    public C01536_Ea(Emote emote) {
        super(emote.icon == null ? "" : emote.icon.ks(), emote.title, null);
        this.emote = emote;
        this.f(new C01537_Eb(this, emote));
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.emote.icon.jI();
        super.a(c01739_IR);
    }
}

