/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Consumer;
import net.badlion.a.C01829_KB;
import net.badlion.a.C01834_KG;
import net.badlion.a.C01836_KI;
import net.badlion.a.C01839_KL;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01879_Kz;

public class C01840_KM
extends C01879_Kz {
    private final C01839_KL apW = new C01839_KL();
    private final C01834_KG apX = new C01834_KG(true);
    private final C01834_KG apY = new C01834_KG(true, C01834_KG.N02625_a.END);
    private final C01836_KI apZ = new C01836_KI(new C01834_KG().b(this.apX).b(C01834_KG.apD).b(this.apY).l(() -> Float.valueOf(this.apW.getWidth() - this.apZ.Lj())));

    public C01840_KM() {
        C01834_KG c01834_KG = new C01834_KG(C01834_KG.N02625_a.CENTER).b(C01834_KG.apD).b(this.apW).b(C01834_KG.apD).l(this.apZ::getWidth);
        this.apg = new C01834_KG(true).b(c01834_KG).b(this.apZ);
    }

    public C01840_KM d(C01878_Ky c01878_Ky) {
        this.apW.a(c01878_Ky);
        return this;
    }

    public C01840_KM a(C01878_Ky c01878_Ky, C01878_Ky c01878_Ky2) {
        this.apX.b(c01878_Ky);
        this.apY.b(c01878_Ky2);
        return this;
    }

    public C01840_KM a(int n, C01878_Ky c01878_Ky, C01878_Ky c01878_Ky2) {
        this.apX.a(n, c01878_Ky);
        this.apY.a(n, c01878_Ky2);
        return this;
    }

    public C01840_KM Ll() {
        this.apX.Lh();
        this.apY.Lh();
        return this;
    }

    public C01829_KB Lm() {
        return this.apZ;
    }

    public C01840_KM b(Consumer<C01829_KB> consumer) {
        consumer.accept(this.apZ);
        return this;
    }
}

