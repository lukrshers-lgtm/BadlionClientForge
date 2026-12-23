/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.badlion.a.C04304_anB;
import net.badlion.a.C04305_anC;
import net.badlion.a.C04308_anF;
import net.badlion.a.C04309_anG;

public class C04310_anH
implements C04305_anC<C04309_anG> {
    @Override
    public Stream<C04309_anG> aQa() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new C04308_anF(), 0), false);
    }

    public C04309_anG ai(int n, int n2, int n3) {
        return new C04309_anG(n, n2, n3);
    }

    @Override
    public /* synthetic */ C04304_anB ah(int n, int n2, int n3) {
        return this.ai(n, n2, n3);
    }
}

