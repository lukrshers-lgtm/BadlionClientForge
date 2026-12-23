/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C03779_adG;
import net.badlion.a.C03784_adL;
import net.badlion.a.C03810_adl;
import net.badlion.a.C03814_adp;
import net.badlion.a.C03815_adq;
import net.badlion.a.C03816_adr;
import net.badlion.a.C03817_ads;
import net.badlion.a.C03818_adt;
import net.badlion.a.C03819_adu;
import net.badlion.a.C03820_adv;
import net.badlion.a.C03821_adw;
import net.badlion.a.C03822_adx;
import net.badlion.a.C03823_ady;

@C02744_aBO
public enum C03813_ado {
    NONE(new C03814_adp()),
    ONE_TIP_SENT(new C03816_adr()),
    TIPS_SENT(new C03817_ads()),
    TIPS_RECEIVED(new C03818_adt()),
    XP_SENT(new C03819_adu()),
    XP_TIPS_SENT(new C03820_adv()),
    XP_RECEIVED(new C03821_adw()),
    XP_TIPS_RECEIVED(new C03822_adx()),
    COINS_SENT(new C03823_ady()),
    COINS_RECEIVED(new C03815_adq());

    private final C03784_adL<C03779_adG, C03810_adl> consumer;

    private C03813_ado(C03784_adL<C03779_adG, C03810_adl> c03784_adL) {
        this.consumer = c03784_adL;
    }

    public C03784_adL<C03779_adG, C03810_adl> getConsumer() {
        return this.consumer;
    }
}

