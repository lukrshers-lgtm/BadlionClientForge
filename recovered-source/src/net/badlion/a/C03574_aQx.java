/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02563_Xu;
import net.badlion.a.C03572_aQv;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.util.IChatComponent;

public class C03574_aQx
implements C02563_Xu {
    private List<ChatLine> cXn;
    private Iterator<ChatLine> cKw;

    public C03574_aQx(List<ChatLine> list) {
        this.cXn = list;
        this.cKw = this.cXn.iterator();
    }

    @Override
    public boolean isEmpty() {
        return this.cXn.isEmpty();
    }

    @Override
    public boolean hasNext() {
        return this.cKw.hasNext();
    }

    @Override
    public C02555_Xm ajJ() {
        return new C03572_aQv(this.cKw.next().getChatComponent());
    }

    @Override
    public void a(Function<C02555_Xm, C02555_Xm> function, int n) {
        while (this.cKw.hasNext()) {
            ChatLine chatLine = this.cKw.next();
            C02555_Xm c02555_Xm = (C02555_Xm)function.apply((Object)new C03572_aQv(chatLine.getChatComponent()));
            chatLine.lineString = (IChatComponent)c02555_Xm.aju();
            if (--n != 0) continue;
            break;
        }
        this.ajK();
    }

    @Override
    public void remove() {
        this.cKw.remove();
    }

    @Override
    public void ajK() {
        this.cKw = this.cXn.iterator();
    }
}

