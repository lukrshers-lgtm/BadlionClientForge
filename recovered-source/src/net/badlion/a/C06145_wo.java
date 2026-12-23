/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C06136_wf;
import net.badlion.a.RenderDirection;

class C06145_wo
implements Function<RenderDirection, String> {
    final /* synthetic */ C06136_wf QT;

    C06145_wo(C06136_wf c06136_wf) {
        this.QT = c06136_wf;
    }

    public String b(RenderDirection renderDirection) {
        return renderDirection.getDisplayName();
    }

    public /* synthetic */ Object apply(Object object) {
        return this.b((RenderDirection)((Object)object));
    }
}

