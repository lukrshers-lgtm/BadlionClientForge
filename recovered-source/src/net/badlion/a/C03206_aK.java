/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Supplier
 */
package net.badlion.a;

import com.google.common.base.Supplier;
import net.badlion.a.C02579_YJ;
import net.badlion.a.C03259_aL;
import net.badlion.a.C03647_aah;
import net.badlion.a.C03648_aai;
import net.badlion.a.C03651_aal;
import net.badlion.a.C03658_aas;
import net.badlion.a.C04643_atW;
import net.badlion.client.mods.misc.AntiXray;
import net.badlion.client.mods.misc.BlockOverlay;
import net.badlion.client.mods.misc.EnchantGlint;
import net.badlion.client.mods.misc.Perspective;
import net.badlion.client.mods.render.ClearWater;
import net.badlion.client.mods.render.Hitboxes;
import net.badlion.client.mods.render.ItemPhysic;
import net.badlion.client.mods.render.Particles;
import net.badlion.clientcommon.mods.render.C06622_a;
import net.badlion.clientcommon.mods.render.C06675_b;
import net.badlion.clientcommon.mods.render.C06728_c;
import net.badlion.clientcommon.mods.render.C06785_d;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class C03206_aK
implements C02579_YJ {
    @Override
    public C06675_b dh() {
        return new Hitboxes();
    }

    @Override
    public C03651_aal di() {
        return new EnchantGlint();
    }

    @Override
    public C03648_aai dj() {
        return new BlockOverlay();
    }

    @Override
    public C06622_a dk() {
        return new ClearWater();
    }

    @Override
    public C03658_aas dl() {
        return new Perspective();
    }

    @Override
    public C06785_d dm() {
        return new Particles();
    }

    @Override
    public C06728_c dn() {
        return new ItemPhysic();
    }

    @Override
    public C03647_aah do() {
        return new AntiXray();
    }

    @Override
    public Supplier<C04643_atW> dp() {
        return new C03259_aL(this);
    }
}

