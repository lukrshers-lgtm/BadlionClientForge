/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04703_aud;
import net.badlion.a.C04706_aug;

public class C04704_aue {
    @C02746_aBQ
    private List<C04703_aud> boxes = new ArrayList<C04703_aud>();

    public C04704_aue kP(String string) {
        this.boxes.add(new C04703_aud(string));
        return this;
    }

    public C04704_aue d(String string, C02797_aCO c02797_aCO) {
        this.boxes.add(new C04703_aud(string, c02797_aCO));
        return this;
    }

    public C04704_aue a(C04706_aug c04706_aug) {
        this.boxes.add(new C04703_aud(c04706_aug));
        return this;
    }

    public C04704_aue a(C04706_aug c04706_aug, C02797_aCO c02797_aCO) {
        this.boxes.add(new C04703_aud(c04706_aug, c02797_aCO));
        return this;
    }

    public List<C04703_aud> getBoxes() {
        return this.boxes;
    }

    public C04703_aud bhM() {
        return this.boxes.get(this.boxes.size() - 1);
    }

    public int hashCode() {
        return Objects.hash(this.boxes);
    }
}

