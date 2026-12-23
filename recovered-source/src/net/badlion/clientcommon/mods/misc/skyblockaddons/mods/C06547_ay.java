/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.HashSet;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02378_UU;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05249_ft;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07002_bi;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C06547_ay
extends C04084_aiu {
    private static final C02442_Vf bGZ = C05125_db.minecraft.UX().b(C02382_UY.CHEST).kC();
    private transient HashSet<N08042_a> bLx = new HashSet();
    private transient N08042_a bLy;

    public C06547_ay() {
        super("Treasure Chest Helper", "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showTreasureChestHelper.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showTreasureChestHelper.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Treasure Chest Helper", new Object[0]);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.PARTICLE_EVENT);
        this.registerEvent(C06391_a.SOUND_EVENT);
        this.registerEvent(C06391_a.BLOCK_CHANGE);
        this.registerEvent(C06391_a.WORLD_RENDER);
    }

    @Override
    public void onEvent(Event event) {
        C05249_ft c05249_ft;
        Object object;
        Object object2;
        if (C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isCrystalHollows()) {
            return;
        }
        if (event instanceof C05228_fY) {
            float f2 = C05125_db.minecraft.US().akf();
            object2 = this.bLx.iterator();
            while (object2.hasNext()) {
                object = (N08042_a)object2.next();
                if (!((N08042_a)object).a(((N08042_a)object).equals(this.bLy), this, f2)) continue;
                this.bLy = object;
            }
        }
        if (event instanceof C05162_eL) {
            C05162_eL c05162_eL = (C05162_eL)event;
            object2 = c05162_eL.kx();
            object = C05125_db.minecraft.kA().k((C02554_Xl)object2);
            N08042_a n08042_a = new N08042_a((C02554_Xl)object2);
            if (object.alX().akE().a(bGZ)) {
                if (C05125_db.minecraft.UQ().b((C02554_Xl)object2) <= 150.0 && !this.bLx.contains(n08042_a)) {
                    this.bLx.add(n08042_a);
                }
            } else if (this.bLx.contains(n08042_a)) {
                this.bLx.remove(n08042_a);
                if (n08042_a.equals(this.bLy)) {
                    this.bLy = null;
                }
            }
        }
        if (event instanceof C05221_fR) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (this.bLy != null && c02374_UQ != null && (object = new Vector3d(((C05221_fR)(object2 = (C05221_fR)event)).lO(), ((C05221_fR)object2).lP(), ((C05221_fR)object2).lQ())).distance(c02374_UQ.lO(), c02374_UQ.lP(), c02374_UQ.lQ()) <= 100.0) {
                if (((C05221_fR)object2).lM().equals("random.orb") && ((C05221_fR)object2).lS() == 1.0f && ((C05221_fR)object2).lR() == 1.0f) {
                    ++this.bLy.bLz;
                } else if (((C05221_fR)object2).lM().equals("mob.villager.no")) {
                    this.bLy.bLz = 0;
                }
            }
        }
        if (event instanceof C05249_ft && (c05249_ft = (C05249_ft)event).lq().XY()) {
            c05249_ft.lq().p(1.0f, 0.0f, 0.0f);
            object2 = null;
            if (C02524_XH.F(c05249_ft.lk() % 1.0, 0.1, 0.001)) {
                object2 = C05125_db.minecraft.Vs().T((int)c05249_ft.lk() - 1, (int)c05249_ft.ll(), (int)c05249_ft.lm());
            }
            if (C02524_XH.F(c05249_ft.lk() % 1.0, 0.9, 0.001)) {
                object2 = C05125_db.minecraft.Vs().T((int)c05249_ft.lk() + 1, (int)c05249_ft.ll(), (int)c05249_ft.lm());
            }
            if (C02524_XH.F(c05249_ft.lm() % 1.0, 0.1, 0.001)) {
                object2 = C05125_db.minecraft.Vs().T((int)c05249_ft.lk(), (int)c05249_ft.ll(), (int)c05249_ft.lm() - 1);
            }
            if (C02524_XH.F(c05249_ft.lm() % 1.0, 0.9, 0.001)) {
                object2 = C05125_db.minecraft.Vs().T((int)c05249_ft.lk(), (int)c05249_ft.ll(), (int)c05249_ft.lm() + 1);
            }
            if (object2 != null) {
                object = new N08042_a((C02554_Xl)object2);
                boolean bl = false;
                for (N08042_a n08042_a : this.bLx) {
                    if (!n08042_a.equals(object)) continue;
                    n08042_a.bLA = c05249_ft;
                    bl = true;
                }
                if (!bl) {
                    this.bLx.add((N08042_a)object);
                    ((N08042_a)object).bLA = c05249_ft;
                }
            }
        }
        super.onEvent(event);
    }

    private static class N08042_a {
        public int bLz = 0;
        public C02554_Xl blockPos;
        public C05249_ft bLA;
        private static final double bzg = 0.005;

        public N08042_a(C02554_Xl c02554_Xl) {
            this.blockPos = c02554_Xl;
        }

        public int hashCode() {
            return this.blockPos.hashCode();
        }

        public boolean equals(Object object) {
            if (object == null) {
                return false;
            }
            return this.blockPos.equals(((N08042_a)object).blockPos);
        }

        public boolean a(boolean bl, C06547_ay c06547_ay, float f2) {
            C02541_XY c02541_XY = C05125_db.minecraft.kA().k(this.blockPos);
            if (!c02541_XY.alX().afO()) {
                return false;
            }
            C02378_UU c02378_UU = C05125_db.minecraft.kA().l(this.blockPos);
            if (c02378_UU.ZD()) {
                return false;
            }
            boolean bl2 = this.aUY();
            if (this.bLA != null) {
                C02797_aCO c02797_aCO;
                if (bl2) {
                    this.bLA.lq().p(0.0f, 1.0f, 0.0f);
                    c02797_aCO = new C02797_aCO(-16711936);
                } else {
                    this.bLA.lq().p(1.0f, 0.0f, 0.0f);
                    c02797_aCO = new C02797_aCO(-65536);
                }
                C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                if (c04083_ait.treasureChestReplaceParticles.isTrue()) {
                    C07034_ci.a(this.bLA.lk() - 0.1, this.bLA.ll() - 0.1, this.bLA.lm() - 0.1, 0.2, 0.2, 0.2, c02797_aCO, true, true, f2);
                }
            }
            if (bl || bl2) {
                C07034_ci.a((double)this.blockPos.getX() + 0.5, (double)this.blockPos.getY() + 1.2, (double)this.blockPos.getZ() + 0.5, "Progress: " + this.bLz, c06547_ay.textModeSettings.iG().isTrue(), false, false, false, f2);
            }
            return bl2;
        }

        private boolean aUY() {
            if (this.bLA == null) {
                return false;
            }
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            Vector3d vector3d = c02374_UQ.WN().normalize(C07002_bi.bBT()).mul(0.005);
            Vector3dc vector3dc = C04569_asB.bbf();
            for (double d2 = 0.0; d2 < 5.0; d2 += 0.005) {
                vector3dc = vector3dc.add((Vector3dc)vector3d, C07002_bi.bBT());
                double d3 = vector3dc.x();
                double d4 = vector3dc.y();
                double d5 = vector3dc.z();
                if (!C02524_XH.F(d3, this.bLA.lk(), 0.1) || !C02524_XH.F(d4, this.bLA.ll(), 0.1) || !C02524_XH.F(d5, this.bLA.lm(), 0.1)) continue;
                return true;
            }
            return false;
        }
    }
}

