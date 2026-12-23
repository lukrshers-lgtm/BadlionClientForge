/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05246_fq;

public class C06448_f
extends C04054_aiQ {
    private int bjS = 0;
    private int bjT = 100;
    private int bjU = 100;
    private int bjV;
    private int bjW = 100;
    private int bjX = 0;
    private boolean bjY = false;
    private Integer bjZ = null;
    private int bka;
    private long bkb = 0L;
    private int bkc = -1;
    private int bkd = 0;
    @C04045_aiH
    private final C04170_aka.N05315_a bke = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH, "Used ").a(() -> this.bjY).a((C04171_akb c04171_akb, Matcher matcher) -> {
        String string = c04171_akb.qE.ajp();
        if (!string.endsWith("Mana)")) {
            return;
        }
        String[] stringArray = c04171_akb.qE.ajp().split(Pattern.quote("! ("));
        if (stringArray.length < 2) {
            return;
        }
        try {
            this.fg(this.aEv() - Integer.parseInt(stringArray[1].split(Pattern.quote(" Mana)"))[0]));
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    });

    @C02746_aBQ
    public boolean shouldRenderFoodAndArmorBars() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return !c04083_ait.isEnabled() || !C04617_asx.isOnSkyblock() || !c04083_ait.hideFoodAndArmorBars.isTrue();
    }

    @C02746_aBQ
    public boolean shouldRenderHealthBar() {
        C04617_asx c04617_asx;
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.hideVanillaHealthBarInRift.isTrue() && C04617_asx.isInTheRift() && (c04617_asx = C04617_asx.getCurrentLocation()) != C04617_asx.OUBLIETTE && c04617_asx != C04617_asx.STILLGORE_CHATEAU && c04617_asx != C04617_asx.FAIRYLOSPHER_TOWER && C04617_asx.isInTheRift()) {
            return false;
        }
        return !c04083_ait.isEnabled() || !C04617_asx.isOnSkyblock() || !c04083_ait.hideVanillaHealthBar.isTrue();
    }

    @C02746_aBQ
    public boolean shouldRenderExperienceBar() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return !c04083_ait.isEnabled() || !C04617_asx.isInTheRift() || !c04083_ait.hideExperienceBarInRift.isTrue();
    }

    @C04045_aiH
    private void a(C05246_fq c05246_fq) {
        C02374_UQ c02374_UQ;
        long l = System.currentTimeMillis();
        if (this.bjZ != null && l - this.bkb > 3000L) {
            this.bjZ = null;
        }
        if ((c02374_UQ = C05125_db.minecraft.UQ()) != null) {
            this.bjU = Math.round((float)this.bjW * (c02374_UQ.Xw() / c02374_UQ.YF()));
        }
    }

    @C04049_aiL(aDU=20)
    private void aEu() {
        if (this.bjY) {
            this.bjS += this.bjT / 50;
            if (this.bjS > this.bjT) {
                this.bjS = this.bjT;
            }
        }
        if (this.bjU != this.bka) {
            this.bjZ = this.bjU - this.bka;
            this.bkb = System.currentTimeMillis();
            this.bka = this.bjU;
        }
    }

    public int aEv() {
        return this.bjS;
    }

    public void fg(int n) {
        this.bjS = n;
    }

    public int aEw() {
        return this.bjT;
    }

    public void fh(int n) {
        this.bjT = n;
    }

    public int aEx() {
        return this.bjU;
    }

    public int aEy() {
        return this.bjW;
    }

    public void fi(int n) {
        this.bjW = n;
    }

    public void fj(int n) {
        int n2 = n - this.bjU;
        this.bjV = n2 >= 5 ? n2 : 0;
    }

    public int aEz() {
        return this.bjV;
    }

    public int aEA() {
        return this.bjX;
    }

    public void fk(int n) {
        this.bjX = n;
    }

    boolean aEB() {
        return this.bjY;
    }

    public void ff(boolean bl) {
        this.bjY = bl;
    }

    public Integer aEC() {
        return this.bjZ;
    }

    public int aED() {
        return this.bkc;
    }

    public void fl(int n) {
        this.bkc = n;
    }

    public int aEE() {
        return this.bkd;
    }

    public void fm(int n) {
        this.bkd = n;
    }
}

