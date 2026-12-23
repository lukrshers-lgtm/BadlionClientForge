/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01456_D;
import net.badlion.a.C02468_WE;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05292_gj;
import net.badlion.a.C05293_gk;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.KeyBinding;

public class C01509_E
extends C05292_gj {
    @Override
    public String a(int n, C02468_WE c02468_WE) {
        for (KeyBinding keyBinding : Minecraft.getMinecraft().gameSettings.keyBindings) {
            if (c02468_WE != null && I18n.format(keyBinding.getKeyDescription(), new Object[0]).equals(c02468_WE.getDescription()) || keyBinding.getKeyCode() != n) continue;
            return I18n.format(keyBinding.getKeyDescription(), new Object[0]);
        }
        return null;
    }

    @Override
    public C05293_gk a(String string, C02565_Xw.N03455_a n03455_a) {
        return new C01456_D(string, C05125_db.jG.j(n03455_a), C05292_gj.rQ);
    }

    @Override
    public C05293_gk a(String string, C02565_Xw.N03455_a n03455_a, String string2) {
        return new C01456_D(string, C05125_db.jG.j(n03455_a), string2);
    }

    @Override
    public void cK() {
        KeyBinding.unPressAllKeys();
    }
}

