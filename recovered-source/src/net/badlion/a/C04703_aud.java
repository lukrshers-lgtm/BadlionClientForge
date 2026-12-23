/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04706_aug;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04703_aud {
    @C02746_aBQ
    private String text = null;
    @C02746_aBQ
    private C04706_aug variable = null;
    @C02746_aBQ
    private C02797_aCO modColor = new C02797_aCO(-1);
    private transient MutableInt renderStringId = new MutableInt(-1);

    public C04703_aud() {
        this.renderStringId = new MutableInt(-1);
    }

    public C04703_aud(String string) {
        this.text = string;
    }

    public C04703_aud(C04706_aug c04706_aug) {
        this.variable = c04706_aug;
    }

    public C04703_aud(C04706_aug c04706_aug, C02797_aCO c02797_aCO) {
        this.variable = c04706_aug;
        this.modColor = c02797_aCO;
    }

    public C04703_aud(String string, C02797_aCO c02797_aCO) {
        this.text = string;
        this.modColor = c02797_aCO;
    }

    public boolean bhI() {
        return this.text != null;
    }

    public boolean bhJ() {
        return this.variable != null;
    }

    public String getText() {
        return this.text;
    }

    public C04706_aug bhK() {
        return this.variable;
    }

    public String bfY() {
        return this.text != null ? this.text : "%" + this.variable.toString() + "%";
    }

    public String bhL() {
        if (this.bhJ()) {
            return this.variable.getText();
        }
        if (this.bhI()) {
            return this.text;
        }
        return "";
    }

    public C02797_aCO getModColor() {
        return this.modColor;
    }

    public void setText(String string) {
        this.text = string;
    }

    public void G(C02797_aCO c02797_aCO) {
        this.modColor = c02797_aCO;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.text, this.variable, this.modColor});
    }

    public MutableInt getRenderStringId() {
        return this.renderStringId;
    }
}

