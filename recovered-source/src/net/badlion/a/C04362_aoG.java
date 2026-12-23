/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.List;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C04362_aoG {
    private String itemid;
    private String displayname;
    private String nbttag;
    private int damage;
    private List<String> lore;
    private JsonObject recipe;
    private String slayer_req;
    private String internalname;
    private String clickcommand;
    private String modver;
    private String infoType;
    private String crafttext;
    private List<String> info;

    public JsonObject aRV() {
        return this.recipe;
    }

    public String aRW() {
        return this.itemid;
    }

    public int aRX() {
        return this.damage;
    }

    public String aRY() {
        return this.internalname;
    }

    public String aRZ() {
        return this.nbttag;
    }

    public String aSa() {
        return this.infoType;
    }

    public List<String> aSb() {
        return this.info;
    }

    public List<String> aKm() {
        return this.lore;
    }

    public String aSc() {
        return this.displayname;
    }

    public void iu(String string) {
        this.displayname = string;
    }

    public String aSd() {
        return this.crafttext;
    }
}

