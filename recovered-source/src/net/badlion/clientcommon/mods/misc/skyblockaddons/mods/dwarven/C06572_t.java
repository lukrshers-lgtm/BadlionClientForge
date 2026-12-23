/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import com.google.common.collect.ImmutableList;
import java.util.Optional;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class C06572_t
extends C04084_aiu {
    private static final C02444_Vh bSa = C05125_db.minecraft.UX().b(C02449_Vm.DIAMOND_PICKAXE);
    private final transient MutableInt bIX = new MutableInt(-1);
    private transient C04083_ait bGg;
    private transient int adj = 0;
    private transient int durability = -1;

    public C06572_t() {
        super("PickonimbusDurabilityDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.375f, 150.0f, 30.0f, 1920, 1080));
        bSa.k("protection", 1);
    }

    @Override
    public boolean isEnabled() {
        if (this.bGg == null) {
            this.bGg = this.getActiveModProfile().getSkyblockAddons();
        }
        return this.bGg.isEnabled() && C04617_asx.isOnSkyblock() && this.bGg.showPickonimbusDurability.isTrue() && this.bGg.showPickonimbusDurabilityDisplay.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showPickonimbusDurabilityDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Pickonimbus Durability - Show Display", new Object[0]);
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05223_fT && this.bGg.showPickonimbusDurabilityDisplay.isTrue()) {
            if (this.adj == 0) {
                this.durability = this.aYn();
            }
            this.adj = (this.adj + 1) % 10;
        } else if (event instanceof C05206_fC) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (this.bGg.showPickonimbusDurabilityDisplay.isTrue()) {
                int n;
                Object object;
                if (this.bGg.showPickonimbusDurabilityDisplayWhenHeld.isTrue()) {
                    C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                    if (c02374_UQ == null) {
                        return;
                    }
                    object = c02374_UQ.YN().abn();
                    if (this.Z((C02444_Vh)object) == -1) {
                        return;
                    }
                }
                int n2 = n = bl ? this.aYo() : this.durability;
                if (!bl && n == -1) {
                    return;
                }
                this.aDZ();
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C06920_aF.glPushMatrix();
                C06920_aF.glScaled(2.0, 2.0, 1.0);
                this.a(bSa, 0, -1);
                C06920_aF.glPopMatrix();
                object = n + "/" + this.aYo();
                this.b(20, 0, this.bGg.fancyFont.booleanValue(), new C07042_cq(this.bIX, (String)object, this.eU(n)));
                this.aEa();
            }
        }
    }

    private C02797_aCO eU(int n) {
        if (n < 50) {
            return C02489_WZ.DARK_RED.getModColor();
        }
        if (n < 100) {
            return C02489_WZ.RED.getModColor();
        }
        if (n < 500) {
            return C02489_WZ.YELLOW.getModColor();
        }
        if (n < 1000) {
            return C02489_WZ.GREEN.getModColor();
        }
        return C02489_WZ.DARK_GREEN.getModColor();
    }

    private int aYn() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return -1;
        }
        ImmutableList immutableList = c02374_UQ.YN() == null ? ImmutableList.of() : c02374_UQ.YN().getContents();
        for (C02444_Vh c02444_Vh : immutableList) {
            int n = this.Z(c02444_Vh);
            if (n == -1) continue;
            return n;
        }
        return -1;
    }

    public int Z(@NotNull C02444_Vh c02444_Vh) {
        if (c02444_Vh.isEmpty()) {
            return -1;
        }
        if (!c02444_Vh.kC().aai()) {
            return -1;
        }
        String string = C04610_asq.ad(c02444_Vh);
        if (string == null) {
            return -1;
        }
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        if ("PICKONIMBUS".equalsIgnoreCase(string)) {
            if (!optional.isPresent()) {
                return -1;
            }
            C02425_VO c02425_VO = optional.get();
            if (c02425_VO.ej("pickonimbus_durability")) {
                return c02425_VO.ek("pickonimbus_durability");
            }
            return this.aYo();
        }
        return -1;
    }

    public boolean aa(@NotNull C02444_Vh c02444_Vh) {
        if (c02444_Vh.isEmpty()) {
            return false;
        }
        if (this.bGg == null) {
            this.bGg = this.getActiveModProfile().getSkyblockAddons();
        }
        if (this.bGg != null && this.bGg.isEnabled() && C04617_asx.isOnSkyblock() && this.bGg.showPickonimbusDurability.isTrue() && this.bGg.showPickonimbusDurabilityBar.isTrue()) {
            String string = C04610_asq.ad(c02444_Vh);
            if (string == null) {
                return false;
            }
            return string.equals("PICKONIMBUS") && this.Z(c02444_Vh) < this.aYo() && this.bGg.showPickonimbusDurabilityBar.isTrue();
        }
        return false;
    }

    public int aYo() {
        return 2000;
    }
}

