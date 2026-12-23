/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C02555_Xm;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04085_aiv;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06681_bF;
import org.apache.commons.lang3.mutable.MutableInt;

public abstract class C04084_aiu
extends C06681_bF
implements C04085_aiv {
    public C04084_aiu(String string, String string2, boolean bl, C02618_Yw ... c02618_YwArray) {
        super(string, string2, bl, c02618_YwArray);
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    protected float a(MutableInt mutableInt, float f2, float f3, String string, C02797_aCO c02797_aCO) {
        return super.a(mutableInt, f2, f3, string, C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue(), c02797_aCO);
    }

    @Override
    protected float a(MutableInt mutableInt, float f2, float f3, C02555_Xm c02555_Xm, C02797_aCO c02797_aCO) {
        return this.a(mutableInt, f2, f3, c02555_Xm, C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue(), c02797_aCO);
    }

    @Override
    public boolean Lk() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
    }
}

