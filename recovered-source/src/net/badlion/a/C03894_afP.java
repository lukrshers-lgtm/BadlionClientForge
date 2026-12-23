/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03887_afI;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;

public class C03894_afP
implements C02454_Vr.N03326_a {
    @Override
    public String getCommandName() {
        return "quickplay";
    }

    @Override
    public int abL() {
        return 0;
    }

    @Override
    public String abM() {
        return "/" + this.getCommandName();
    }

    @Override
    public List<String> abN() {
        return new ArrayList<String>();
    }

    @Override
    public void i(String[] stringArray) {
        C03887_afI c03887_afI = C05125_db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        String string = null;
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        if (n04287_b != null) {
            String string2 = string = n04287_b.bEm() != null ? n04287_b.bEm() : n04287_b.getServer();
        }
        if (stringArray.length > 0) {
            String string3;
            if (string == null) {
                string = "null";
            }
            switch (string3 = stringArray[0]) {
                case "limbo": {
                    if (string.contains("mini") || string.contains("mega") && !string.contains("walls")) {
                        c02374_UQ.dP("/achat \u00a7");
                        c03887_afI.fW("/achat \u00a7");
                    }
                    if (string.equals("limbo")) break;
                    c02374_UQ.dP("/achat \u00a7");
                    break;
                }
                case "delivery": {
                    if ((string.contains("mini") || string.contains("mega") || string.contains("limbo")) && !string.contains("walls")) {
                        if (string.contains("limbo")) {
                            c02374_UQ.dP("/lobby");
                        } else {
                            c02374_UQ.dP("/achat \u00a7");
                        }
                        c03887_afI.fW("/delivery");
                    }
                    c02374_UQ.dP("/delivery");
                }
            }
        }
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return new ArrayList<String>();
    }

    @Override
    public boolean isEnabled() {
        C03887_afI c03887_afI = C05125_db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
        return c03887_afI.isEnabled() && C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB();
    }
}

