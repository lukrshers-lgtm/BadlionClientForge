/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04614_asu;

public enum C04146_akC {
    FLOOR_0(C01883_LC.cW("Entrance"), "", "", new C04614_asu[0]),
    FLOOR_I(C01883_LC.cW("Floor I"), "[BOSS] Bonzo: Gratz for making it this far, but I", "[BOSS] Bonzo: Alright, maybe I'm just weak after all..", C04614_asu.FUMING_POTATO_BOOK, C04614_asu.RECOMBOBULATOR, C04614_asu.BONZOS_STAFF, C04614_asu.BONZOS_MASK),
    FLOOR_II(C01883_LC.cW("Floor II"), "[BOSS] Scarf: This is where the journey ends for you, Adventurers.", "[BOSS] Scarf: You'll never beat my teacher..", C04614_asu.FUMING_POTATO_BOOK, C04614_asu.RECOMBOBULATOR, C04614_asu.SCARFS_STUDIES, C04614_asu.ADAPTIVE_BLADE),
    FLOOR_III(C01883_LC.cW("Floor III"), "[BOSS] The Professor: I was burdened with terrible news recently...", "[BOSS] The Professor: How could you... I needed more power...", C04614_asu.FUMING_POTATO_BOOK, C04614_asu.RECOMBOBULATOR, C04614_asu.ADAPTIVE_HELMET, C04614_asu.ADAPTIVE_CHESTPLATE, C04614_asu.ADAPTIVE_LEGGINGS, C04614_asu.ADAPTIVE_BOOTS),
    FLOOR_IV(C01883_LC.cW("Floor IV"), "[BOSS] Thorn: Welcome Adventurers! I am Thorn, the Spirit! And host of the Vegan Trials!", Arrays.asList("OOF", "I'm reporting them right now!", "Not coool... Not cool.", "Another 2021 catastrophe.", "I hope you get terrible loot! Boooo!!!", "I shouldn't have put so many coins on this match...", "Those people are so rude, I feel sorry for Thorn.", "There is no justice in this world...", "I need a refund!!!", "Killing a spirit... what kind of a man does that? No man at all.", "Lame!!!! Boooo!!!!", "There was a bug...rematch!!!", "This game is UNBALANCED!!!", "Nerf ", "My disappointment is immeasurable and my day is ruined.", "Whatttt? How did they win??", "Where is the arbiter? What wasn't right...", "Why do the good guys always win!!", "Pack it up boys...nothing to see here", "Thorn was lagging! Not fair!", "You won't beat the next floor anyways!!", "Make it a best of 3, best of 3!!!!", "Where is watchdog when we need it??"), C04614_asu.FUMING_POTATO_BOOK, C04614_asu.RECOMBOBULATOR, C04614_asu.SPIRIT_WING, C04614_asu.SPIRIT_BONE, C04614_asu.SPIRIT_BOOTS, C04614_asu.SPIRIT_BOW, C04614_asu.EPIC_SPIRIT_PET, C04614_asu.LEGENDARY_SPIRIT_PET),
    FLOOR_V(C01883_LC.cW("Floor V"), "[BOSS] Livid: Welcome, you've arrived right on time. I am Livid, the Master of Shadows.", "Impossible! How did you figure out which one I was?!", C04614_asu.FUMING_POTATO_BOOK, C04614_asu.RECOMBOBULATOR, C04614_asu.WARPED_STONE, C04614_asu.DARK_ORB, C04614_asu.SHADOW_ASSASSIN_HELMET, C04614_asu.SHADOW_ASSASSIN_CHESTPLATE, C04614_asu.SHADOW_ASSASSIN_LEGGINGS, C04614_asu.SHADOW_ASSASSIN_BOOTS, C04614_asu.LAST_BREATH, C04614_asu.LIVID_DAGGER, C04614_asu.SHADOW_FURY),
    FLOOR_VI(C01883_LC.cW("Floor VI"), "[BOSS] Sadan: So you made it all the way here... Now you wish to defy me? Sadan?!", "[BOSS] Sadan: NOOOOOO!!! THIS IS IMPOSSIBLE!!! FATHER, FORGIVE ME!!!", C04614_asu.FUMING_POTATO_BOOK, C04614_asu.RECOMBOBULATOR, C04614_asu.ANCIENT_ROSE, C04614_asu.PRECURSOR_EYE, C04614_asu.GIANTS_SWORD, C04614_asu.NECROMANCER_LORD_HELMET, C04614_asu.NECROMANCER_LORD_CHESTPLATE, C04614_asu.NECROMANCER_LORD_LEGGINGS, C04614_asu.NECROMANCER_LORD_BOOTS, C04614_asu.NECROMANCER_SWORD),
    FLOOR_VII(C01883_LC.cW("Floor VII"), "[BOSS] Necron: Finally, I heard so much about you. The Eye likes you very much.", "[BOSS] Necron: I understand your words now, my master.", "Incredible. You did what I couldn't do myself.", C04614_asu.FUMING_POTATO_BOOK, C04614_asu.RECOMBOBULATOR, C04614_asu.PRECURSOR_GEAR, C04614_asu.WITHER_BLOOD, C04614_asu.WITHER_CLOAK_SWORD, C04614_asu.IMPLOSIONS, C04614_asu.WITHER_SHIELD, C04614_asu.SHADOW_WARPS, C04614_asu.NECRONS_HANDLE, C04614_asu.WITHER_HELMET, C04614_asu.WITHER_CHESTPLATE, C04614_asu.WITHER_LEGGINGS, C04614_asu.WITHER_BOOTS);

    private final String name;
    private final String bossRoomEnterMessage;
    private final List<String> bossCompletedMessage;
    private final List<String> masterBossCompletedMessage;
    private final List<C04614_asu> drops;

    private C04146_akC(String string2, String string3, String string4, C04614_asu ... c04614_asuArray) {
        this.name = string2;
        this.bossRoomEnterMessage = string3;
        this.bossCompletedMessage = Collections.singletonList(string4);
        this.masterBossCompletedMessage = null;
        this.drops = Arrays.asList(c04614_asuArray);
    }

    private C04146_akC(String string2, String string3, String string4, String string5, C04614_asu ... c04614_asuArray) {
        this.name = string2;
        this.bossRoomEnterMessage = string3;
        this.bossCompletedMessage = Collections.singletonList(string4);
        this.masterBossCompletedMessage = Collections.singletonList(string5);
        this.drops = Arrays.asList(c04614_asuArray);
    }

    private C04146_akC(String string2, String string3, List<String> list, C04614_asu ... c04614_asuArray) {
        this.name = string2;
        this.bossRoomEnterMessage = string3;
        this.bossCompletedMessage = list;
        this.masterBossCompletedMessage = null;
        this.drops = Arrays.asList(c04614_asuArray);
    }

    private C04146_akC(String string2, String string3, List<String> list, List<String> list2, C04614_asu ... c04614_asuArray) {
        this.name = string2;
        this.bossRoomEnterMessage = string3;
        this.bossCompletedMessage = list;
        this.masterBossCompletedMessage = list2;
        this.drops = Arrays.asList(c04614_asuArray);
    }

    public String getName() {
        return this.name;
    }

    public String getNameTranslated() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public String getBossRoomEnterMessage() {
        return this.bossRoomEnterMessage;
    }

    public List<String> getBossCompletedMessage() {
        return this.bossCompletedMessage;
    }

    public List<String> getMasterBossCompletedMessage() {
        return this.masterBossCompletedMessage;
    }

    public List<C04614_asu> getDrops() {
        return this.drops;
    }

    public static C04146_akC valueOf(int n) {
        return n == 0 ? FLOOR_0 : (n == 1 ? FLOOR_I : (n == 2 ? FLOOR_II : (n == 3 ? FLOOR_III : (n == 4 ? FLOOR_IV : (n == 5 ? FLOOR_V : (n == 6 ? FLOOR_VI : (n == 7 ? FLOOR_VII : null)))))));
    }
}

