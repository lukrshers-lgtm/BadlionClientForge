/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03769_acx;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04619_asz;
import net.badlion.a.C05125_db;
import net.badlion.a.C05685_oE;
import net.badlion.clientcommon.util.C07036_ck;
import org.jetbrains.annotations.NotNull;

public class C06457_k {
    private static final long bkw = 3000L;
    private String bkx;
    private long bky = System.currentTimeMillis();
    private int bkz = 1;
    private long bkA = System.currentTimeMillis();
    private String bkB;

    public boolean a(C02438_Vb c02438_Vb, @NotNull C02444_Vh c02444_Vh) {
        if (!C04617_asx.isOnSkyblock()) {
            return false;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.aCD() && !C04617_asx.isInDungeon() && C04619_asz.c(c02438_Vb)) {
            return this.F(c02444_Vh);
        }
        return false;
    }

    public boolean F(@NotNull C02444_Vh c02444_Vh) {
        String string;
        if (C04083_ait.bib.aVV() || C05125_db.getInstance().fI().p(C05685_oE.class)) {
            return false;
        }
        String string2 = string = !c02444_Vh.isEmpty() && c02444_Vh.aaH() ? c02444_Vh.getDisplayName() : "";
        if (!c02444_Vh.isEmpty() && this.a(c02444_Vh, false)) {
            if (this.bkx != null && this.bkx.equals(string) && System.currentTimeMillis() - this.bky < 3000L && this.bkz >= 2) {
                this.bky = System.currentTimeMillis();
            } else {
                this.bkz = this.bkx != null && this.bkx.equals(string) ? (System.currentTimeMillis() - this.bky > 3000L ? 1 : ++this.bkz) : 1;
                C03769_acx.a(false, "\u00a7c" + C01883_LC.b("Click/drop this item {0} more times if you really want to do this.", 3 - this.bkz), new Object[0]).send();
                this.bkx = string;
                this.bky = System.currentTimeMillis();
                return true;
            }
        }
        this.bkx = null;
        return false;
    }

    public boolean s(int n, boolean bl) {
        boolean bl2;
        String string;
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        String string2 = string = !c02444_Vh.isEmpty() && c02444_Vh.aaH() ? c02444_Vh.getDisplayName() : "";
        if (!c04083_ait.isEnabled()) {
            return false;
        }
        if (c02444_Vh.isEmpty()) {
            return true;
        }
        boolean bl3 = bl2 = C04617_asx.isInDungeon() && C04083_ait.bhE.isStarted();
        if (c04083_ait.aCE() && C04617_asx.isOnSkyblock() && !bl2 && c04083_ait.aDB().contains(n) && (n >= 9 || bl && n >= 5)) {
            C05125_db.minecraft.a(C07036_ck.BASS, 0.5f);
            C03769_acx.a(false, "\u00a7c" + C01883_LC.b("This slot is locked.", new Object[0]), new Object[0]).send();
            return true;
        }
        if (bl2) {
            return false;
        }
        if (c04083_ait.aCD() && C04617_asx.isOnSkyblock() && this.a(c02444_Vh, true)) {
            C03769_acx.a(false, "\u00a7c" + C01883_LC.b("Dropping was canceled because the item is rare or a tool.", new Object[0]), new Object[0]).send();
            return true;
        }
        if (!c04083_ait.dropConfirmation.isTrue() || C04617_asx.isInDungeon() || !c04083_ait.dropConfirmationInOtherGames.isTrue() && !C04617_asx.isOnSkyblock()) {
            return false;
        }
        long l = System.currentTimeMillis();
        if (this.bkB != null && this.bkB.equals(string) && l - this.bkA < 3000L) {
            this.bkA = 0L;
            this.bkB = null;
            return false;
        }
        this.bkA = l;
        this.bkB = string;
        C03769_acx.a(false, "\u00a7c" + C01883_LC.b("Confirm by dropping again!", new Object[0]), new Object[0]).send();
        return true;
    }

    private boolean a(@NotNull C02444_Vh c02444_Vh, boolean bl) {
        boolean bl2;
        if (C04617_asx.isInDungeon()) {
            return false;
        }
        C04574_asG c04574_asG = C04574_asG.fromItem(c02444_Vh);
        boolean bl3 = bl2 = c04574_asG != null && c04574_asG != C04574_asG.COMMON && c04574_asG != C04574_asG.UNCOMMON;
        if (!bl) {
            bl2 = bl2 && c04574_asG != C04574_asG.RARE;
        }
        return c02444_Vh.kC().aao() || bl2 || c02444_Vh.aaH() && c02444_Vh.getDisplayName().contains("Backpack");
    }

    public boolean a(C02444_Vh c02444_Vh, int n, int n2, float f2, float f3, int n3, int n4) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.aCD() && C04617_asx.isOnSkyblock()) {
            boolean bl = f2 < (float)n || f3 < (float)n2 || f2 >= (float)(n + n3) || f3 >= (float)(n2 + n4);
            return bl && c02444_Vh != null && C04083_ait.bhj.F(c02444_Vh);
        }
        return false;
    }
}

