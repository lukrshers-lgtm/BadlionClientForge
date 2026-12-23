/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04405_aox;
import net.badlion.a.C04406_aoy;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public class C04403_aov
extends C04406_aoy {
    public C04403_aov() {
        this.color = new C02797_aCO(-16711936);
        this.bEp.add("You have already found this Montezuma soul piece!");
        this.bEp.add("You found Montezuma, or whatever is left of it...");
    }

    @Override
    public void aRt() {
        this.a(C04617_asx.N05869_a.WYLD_WOODS, new C04405_aox("rift_dead_cat_1", "Montezuma's First", -94, 69, 112), new C04405_aox("rift_dead_cat_2", "Montezuma's Second", 0, 56, 63, "Press button", 4, 57, 62));
        this.a(C04617_asx.N05869_a.BLACK_LAGOON, new C04405_aox("rift_dead_cat_3", "Montezuma's Third", -140, 45, 15));
        this.a(C04617_asx.N05869_a.WEST_VILLAGE, new C04405_aox("rift_dead_cat_4", "Montezuma's Fourth", -63, 88, -82));
        this.a(C04617_asx.N05869_a.DREADFARM, new C04405_aox("rift_dead_cat_5", "Montezuma's Fifth", -25, 72, -199, "Use horsezooka", -28, 74, -199));
        this.a(C04617_asx.N05869_a.VILLAGE_PLAZA, new C04405_aox("rift_dead_cat_6", "Montezuma's Sixth", 2, 63, -17, "Click this bookshelf", 8, 72, -15), new C04405_aox("rift_dead_cat_7", "Montezuma's Seventh", 38, 65, -118));
        this.a(C04617_asx.N05869_a.LIVING_CAVE, new C04405_aox("rift_dead_cat_8", "Montezuma's Eighth", 22, 43, -220, "Break the snow", 22, 44, -220));
        this.a(C04617_asx.N05869_a.STILLGORE_CHATEAU, new C04405_aox("rift_dead_cat_9", "Montezuma's Ninth", 152, 80, -14));
    }

    @Override
    public boolean shouldRender() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.riftDeadCatWaypoints.isTrue();
    }
}

