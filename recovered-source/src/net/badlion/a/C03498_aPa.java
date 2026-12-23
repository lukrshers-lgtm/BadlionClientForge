/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02447_Vk;
import net.badlion.a.C02458_Vv;
import net.badlion.a.C03438_aOT;
import net.minecraft.potion.Potion;

public class C03498_aPa
implements C02458_Vv {
    private final C03438_aOT cUO = new C03438_aOT(Potion.poison);
    private final C03438_aOT cUP = new C03438_aOT(Potion.wither);
    private final C03438_aOT cUQ = new C03438_aOT(Potion.blindness);

    @Override
    public int ach() {
        return 23;
    }

    @Override
    public C02447_Vk cV(int n) {
        return new C03438_aOT(Potion.potionTypes[n]);
    }

    @Override
    public C02447_Vk aci() {
        return new C03438_aOT(Potion.heal);
    }

    @Override
    public C02447_Vk acj() {
        return new C03438_aOT(Potion.nightVision);
    }

    @Override
    public C02447_Vk ack() {
        return new C03438_aOT(Potion.waterBreathing);
    }

    @Override
    public C02447_Vk acl() {
        return new C03438_aOT(Potion.moveSpeed);
    }

    @Override
    public C02447_Vk acm() {
        return new C03438_aOT(Potion.moveSlowdown);
    }

    @Override
    public C02447_Vk acn() {
        return new C03438_aOT(Potion.resistance);
    }

    @Override
    public C02447_Vk aco() {
        return this.cUO;
    }

    @Override
    public C02447_Vk acp() {
        return this.cUP;
    }

    @Override
    public C02447_Vk acq() {
        return this.cUQ;
    }

    @Override
    public boolean ea(String string) {
        return false;
    }

    @Override
    public List<String> acr() {
        return null;
    }
}

