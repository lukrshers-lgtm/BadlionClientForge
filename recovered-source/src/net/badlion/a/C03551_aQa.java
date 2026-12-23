/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C03495_aPX;
import net.minecraft.scoreboard.Score;

final class C03551_aQa
implements Function<Score, C02513_Wx> {
    C03551_aQa() {
    }

    public C02513_Wx b(Score score) {
        return new C03495_aPX(score);
    }

    public /* synthetic */ Object apply(Object object) {
        return this.b((Score)object);
    }
}

