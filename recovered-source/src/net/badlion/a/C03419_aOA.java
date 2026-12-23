/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02380_UW;
import net.minecraft.event.ClickEvent;

public class C03419_aOA
implements C02380_UW {
    private ClickEvent cUl;

    public C03419_aOA(ClickEvent clickEvent) {
        this.cUl = clickEvent;
    }

    @Override
    public boolean ZG() {
        return this.cUl.getAction() == ClickEvent.Action.OPEN_URL;
    }

    @Override
    public boolean ZH() {
        return this.cUl.getAction() == ClickEvent.Action.OPEN_FILE;
    }

    @Override
    public boolean ZI() {
        return this.cUl.getAction() == ClickEvent.Action.SUGGEST_COMMAND;
    }

    @Override
    public boolean ZJ() {
        return this.cUl.getAction() == ClickEvent.Action.RUN_COMMAND;
    }

    @Override
    public boolean ZK() {
        return false;
    }

    @Override
    public Runnable ZL() {
        return null;
    }

    @Override
    public boolean ZM() {
        return this.cUl.getAction() == ClickEvent.Action.TWITCH_USER_INFO;
    }

    @Override
    public String getValue() {
        return this.cUl.getValue();
    }
}

