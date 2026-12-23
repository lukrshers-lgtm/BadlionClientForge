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

public class C04404_aow
extends C04406_aoy {
    private transient C04405_aox bEe = null;
    private transient C04405_aox bEf = null;
    private transient C04405_aox bEg = null;

    public C04404_aow() {
        this.color = new C02797_aCO(-11861886);
        this.bEo = true;
        this.bEp.add("You have already found that Enigma Soul!");
        this.bEp.add("SOUL! You unlocked an Enigma Soul!");
    }

    @Override
    public void aRt() {
        this.bEg = new C04405_aox("rift_enigma_flower_pot_1", "Enigma: Woods Flower Pot", -6, 60, 226, "Follow flower pot", -57, 68, 160);
        this.a(C04617_asx.N05869_a.WYLD_WOODS, new C04405_aox("rift_enigma_original", "Enigma: Next to Enigma", -27, 71, 90), new C04405_aox("rift_enigma_bark", "Enigma: Tough Bark", -15, 91, 94, "Hit with 20 muted barks", -15, 92, 94), this.bEg, new C04405_aox("rift_enigma_wither_cage", "Enigma: Wither Cage", -142, 68, 174, "Click the wither skull", -145, 68, 173), new C04405_aox("rift_enigma_pressure_water", "Enigma: Pressurized", -137, 51, 120, "Jump from a high place", -122, 68, 134), new C04405_aox("rift_enigma_two_plates", "Enigma: Two Plates", -129, 72, 77, "2 Players on pressure plates", -129, 73, 77), new C04405_aox("rift_enigma_phantom", "Enigma: Fleespook", -27, 89, 136, "Follow the Fleespook", -72, 77, 96), new C04405_aox("rift_enigma_jump_pad_1", "Enigma: Up in the Sky", -137, 133, 156, "Jump on the slime", -137, 69, 156), new C04405_aox("rift_enigma_silk_1", "Enigma: Between Branches", -108, 117, 123, "Ride on silk", -108, 118, 123));
        this.bEf = new C04405_aox("rift_tel_kar", "Enigma: Tel Kar", -115, 69, 61, "Talk to Tel Kar", -115, 70, 61);
        this.a(C04617_asx.N05869_a.BLACK_LAGOON, this.bEf, new C04405_aox("rift_lagoon_parkour", "Enigma: Lagoon Cave", 43, 91, 56, "Finish parkour", -66, 80, 40), new C04405_aox("rift_long_shrooms", "Mushroom Guy", -168, 81, 12, "Parkour using the mushrooms", -175, 76, 11), new C04405_aox("rift_lagoon_shop", "Enigma: Roy", -205, 75, 49, "Purchase from Roy", -205, 77, 49), new C04405_aox("rift_rocks_enigma", "Enigma: Spinning Runes", -93, 73, 36, "Face the runes towards the tree", -109, 71, 36));
        this.a(C04617_asx.N05869_a.WEST_VILLAGE, new C04405_aox("rift_hot_dog", "Enigma: Hot Dog Contest", -102, 72, -103, "Complete the hot dog challenge", -102, 73, -103), new C04405_aox("rift_kat_soul", "Enigma: Fake Neuroscience", -34, 71, -88, "Purchase key from Kat", -34, 72, -88), new C04405_aox("rift_two_player_soul", "Enigma: 2 Players Soul", -106, 78, -101, "Complete 2 player minigame", -106, 79, -101), new C04405_aox("rift_cake_house_1", "Enigma: Cake House #1", -94, 70, -84), new C04405_aox("rift_cake_house_2", "Enigma: Cake House #2", -95, 76, -82), new C04405_aox("rift_dolphin_soul", "Enigma: Dolphin Parkour", -38, 44, 130, "Dolphin parkour", -68, 68, -96), new C04405_aox("rift_silk_2", "Enigma: Between Roofs", -88, 79, -102, "Ride on silk", -88, 80, -102));
        this.bEe = new C04405_aox("rift_buttons_soul", "Enigma: Buttons", -74, 65, -119, "Click the wooden buttons on houses", -74, 66, -119);
        this.a(C04617_asx.N05869_a.DREADFARM, new C04405_aox("rift_dreadfarm_flowerpot", "Enigma: Farm Flower Pot", -76, 90, -149, "Follow flower pot", -57, 71, -126), new C04405_aox("rift_beanstalk", "Enigma: Beanstalk", -106, 249, -149, "Grow the beanstalk", -96, 73, -149), this.bEe, new C04405_aox("rift_dreadfarm_balloons", "Enigma: Farm Balloons", -77, 72, -176, "Pop balloons with a blowgun", -77, 73, -176));
        this.a(C04617_asx.N05869_a.VILLAGE_PLAZA, new C04405_aox("rift_rabbit_under_hat", "Enigma: Rabbit in the Hat!", -21, 72, -18, "Bring a rabbit", -21, 73, -21), new C04405_aox("rift_back2basics", "Enigma: Back to Basics", -88, 20, 0, "Go to your island", -3, 71, -63), new C04405_aox("rift_scammer", "Enigma: Buy BZT Today", 27, 71, -78, "Buy a BZT", 27, 72, -78), new C04405_aox("rift_village_phantom", "Enigma: Plaza Fleespook", 42, 88, -91, "Follow the Fleespook", -11, 72, -67), new C04405_aox("rift_plaza_balloons", "Enigma: Plaza Balloons", 47, 68, -59, "Pop balloons with a blowgun", 47, 69, -59), new C04405_aox("rift_lonely_dave", "Enigma: Lonely \u00c4vae\u00eckx", -34, 66, -25, "Sit near \u00c4vae\u00eckx for 3 minuites", -34, 67, -25), new C04405_aox("rift_village_glass", "Enigma: Between Cooler Roofs", -23, 84, -92, "Ride on silk", -23, 84, -92), new C04405_aox("rift_carrots", "Enigma: Horsing Around", 40, 70, 27));
        this.a(C04617_asx.N05869_a.LIVING_CAVE, new C04405_aox("rift_cave_wall", "Enigma: Behind a Living Wall", 38, 63, -198, "Use horsezooka", 42, 63, -198), new C04405_aox("rift_cave_flowers", "Enigma: Flowery Message", 3, 68, -204, "Follow flowers and say \"Hi\"", 3, 69, -204));
        this.a(C04617_asx.N05869_a.COLOSSEUM, new C04405_aox("rift_mole", "Enigma: Full Circle", -161, 98, -72, "Talk to the mole and do parkour", -161, 99, -72));
        this.a(C04617_asx.N05869_a.STILLGORE_CHATEAU, new C04405_aox("rift_castle_standing", "Enigma: Standing there", 255, 74, 160), new C04405_aox("rift_silk_castle", "Enigma: Between Towers", 262, 118, 94, "Ride on silk", 262, 119, 94), new C04405_aox("rift_castle_phantom", "Enigma: Castle Fleespook", 182, 92, 124, "Follow the Fleespook", 216, 93, 111), new C04405_aox("rift_castle_flowerpot", "Enigma: Castle Flower Pot", 266, 60, 145, "Follow flowerpots", 230, 90, 63), new C04405_aox("rift_castle_balloons", "Enigma: Castle Balloons", 232, 94, 168, "Pop balloons with a blowgun", 232, 95, 168), new C04405_aox("rift_fairylosopher_soul", "Enigma: Fairylosopher", 256, 130, 75, "Purchase from Fairylosopher", 256, 131, 75));
        this.a(C04617_asx.N05869_a.MOUNTAINTOP, new C04405_aox("mountain_balloons", "Enigma: Mountain Balloons", 7, 113, 73, "Pop balloons with a blowgun", 7, 114, 73), new C04405_aox("mountain_flowers", "Enigma: Rose's End Flower Pot", 35, 97, 166, "Follow flowerpots", 46, 170, 44), new C04405_aox("mountain_ikrus", "Enigma: Ikrus", 8, 157, 59, "Help Ikrus squat", 8, 157, 59), new C04405_aox("leap_of_faith", "Enigma: Leap of Faith", 26, 166, 7, "Theres barriers here", 26, 167, 20), new C04405_aox("mountain_phantom", "Enigma: Fleespook", 22, 208, -5, "Follow the Fleespook", -7, 146, 7), new C04405_aox("mountain_sungecko_perks", "Enigma: Sun Gecko", 38, 89, 16, "Purchase in shop", 38, 90, 16), new C04405_aox("mountain_ublik_averages", "Enigma: Ublik's Averages", 39, 133, 17, "Win the averages game", 39, 134, 17), new C04405_aox("mountain_ublik_boxes", "Enigma: Ublik's Boxes", 21, 108, 55, "Always switch cus it increases the odds", 21, 108, 55), new C04405_aox("mountain_ublik_tats", "Enigma: Ublik's Tit for Tats", -21, 135, 38, "Do the opposite for the last game (start with split)", -21, 136, 38), new C04405_aox("walk_of_fame_wall", "Enigma: Walk of Fame", -203, 24, -57));
    }

    @Override
    public void cZ(float f2) {
        if (!C04617_asx.isInTheRift() || !this.shouldRender()) {
            return;
        }
        C04617_asx.N05869_a n05869_a = C04617_asx.getCurrentRiftArea();
        if (n05869_a == C04617_asx.N05869_a.WEST_VILLAGE && this.bEe != null) {
            this.bEe.a(f2, this.color);
        }
        if (n05869_a == C04617_asx.N05869_a.WYLD_WOODS && this.bEf != null) {
            this.bEf.a(f2, this.color);
        }
        if (C04617_asx.getCurrentLocation() == C04617_asx.OTHERSIDE && this.bEg != null) {
            this.bEg.a(f2, this.color);
        }
        super.cZ(f2);
    }

    @Override
    public boolean shouldRender() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.riftEnigmaSoulWaypoints.isTrue();
    }
}

