/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02468_WE;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;

public class C03559_aQi
implements C02468_WE {
    private final KeyBinding cWZ;

    public C03559_aQi(KeyBinding keyBinding) {
        this.cWZ = keyBinding;
    }

    @Override
    public String getDescription() {
        return I18n.format(this.cWZ.getKeyDescription(), new Object[0]);
    }

    @Override
    public String mq() {
        return this.cWZ.getKeyCategory();
    }

    @Override
    public boolean ahX() {
        return this.cWZ.isKeyDown();
    }

    @Override
    public boolean isPressed() {
        return this.cWZ.isPressed();
    }

    @Override
    public void setPressed(boolean bl) {
        this.cWZ.setPressed(bl);
    }

    @Override
    public String ahY() {
        return GameSettings.getKeyDisplayString(this.cWZ.getKeyCode());
    }

    @Override
    public int getKeyCode() {
        return this.cWZ.getKeyCode();
    }

    @Override
    public void n(int n, boolean bl) {
        if (bl) {
            n = -100 + n;
        }
        this.cWZ.setKeyCode(n);
    }

    @Override
    public int ahZ() {
        return this.cWZ.getKeyCodeDefault();
    }

    @Override
    public void aia() {
        this.cWZ.setKeyCode(this.cWZ.getKeyCodeDefault());
    }

    @Override
    public boolean aib() {
        return this.cWZ.getKeyCode() != 0;
    }
}

