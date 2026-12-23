/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;

public enum C04580_asM {
    UI("ui", "UI"),
    GUI("gui", "UI"),
    MOB("mob", "entity"),
    ENDER_DRAGON("enderdragon", "ender dragon"),
    IRON_GOLEM("irongolem", "iron golem"),
    MAGMA_CUBE("magmacube", "magma cube"),
    ZOMBIE_PIG("zombiepig", "zombie pig"),
    WOODBREAK("woodbreak", "wood break"),
    ZPIGHURT("hurt", "zombie pig hurt", "zombie_pig"),
    ZPIGANGRY("angry", "zombie pig angry", "zombie_pig"),
    ZPIG("zpig", "ambient", "zombie_pig"),
    ZPIGDEATH("death", "zombie pig death", "zombie_pig"),
    FIRE_CHARGE("firecharge", "fire charge"),
    FLINTANDSTEEL("flintandsteel", "flint and steel"),
    TNT("tnt", "TNT"),
    CHEST_CLOSED("chestclosed", "chest closed"),
    CHEST_OPEN("chestopen", "chest opened"),
    LEVELUP("levelup", "level up"),
    BOWHIT("bowhit", "bow hit"),
    LAVAPOP("lavapop", "lava pop"),
    LARGEBLAST_FAR("largeblast_far", "large blast far"),
    LARGEBLAST("largeblast", "large blast"),
    BASSATTACK("bassattack", "bass attack");

    public static final Map<String, C04580_asM> OLD_NAME_TO_NEW_NAME;
    protected final String oldName;
    protected final String newName;
    protected final String parentCategory;

    private C04580_asM(String string2, String string3) {
        this.oldName = string2;
        this.newName = string3;
        this.parentCategory = "";
    }

    private C04580_asM(String string2, String string3, String string4) {
        this.oldName = string2;
        this.newName = string3;
        this.parentCategory = string4;
    }

    static {
        OLD_NAME_TO_NEW_NAME = new HashMap<String, C04580_asM>();
        for (C04580_asM c04580_asM : C04580_asM.values()) {
            OLD_NAME_TO_NEW_NAME.put(c04580_asM.oldName, c04580_asM);
        }
    }
}

