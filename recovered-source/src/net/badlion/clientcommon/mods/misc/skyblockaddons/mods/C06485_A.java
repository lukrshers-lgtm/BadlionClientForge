/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.awt.Color;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06485_A
extends C04084_aiu {
    private static final C02444_Vh bHy = C05125_db.minecraft.UX().b(C02382_UY.CHEST);
    private final transient MutableInt[] bFZ = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

    public C06485_A() {
        super("DungeonSecrets", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 140.0f, 40.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (!bl && !C04617_asx.isInDungeon()) {
                return;
            }
            this.aDZ();
            int n = C04083_ait.bhE.aIS();
            int n2 = C04083_ait.bhE.aIT();
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            C02797_aCO c02797_aCO = c04083_ait.dungeonSecretsColor;
            String string = "Secrets";
            this.a(string, 18, 0, c02797_aCO, 0);
            if (n == -1 && bl) {
                n = 5;
                n2 = 10;
            }
            if (n == -1) {
                String string2 = C01883_LC.b("None", new Object[0]);
                this.a(string2, 18 + C05125_db.minecraft.UP().cq(string) / 2 - C05125_db.minecraft.UP().cq(string2) / 2, 9, c02797_aCO, 1);
            } else {
                float f2;
                float f3;
                float f4 = (float)n / (float)n2;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                } else if (f4 > 1.0f) {
                    f4 = 1.0f;
                }
                if ((double)f4 <= 0.5) {
                    f3 = 1.0f;
                    f2 = f4 * 2.0f * 0.66f + 0.33f;
                } else {
                    f3 = (1.0f - f4) * 0.66f + 0.33f;
                    f2 = 1.0f;
                }
                C02797_aCO c02797_aCO2 = new C02797_aCO(new Color(Math.min(1.0f, f3), f2, 0.33f).getRGB());
                int n3 = C05125_db.minecraft.UP().cq(String.valueOf(n));
                int n4 = C05125_db.minecraft.UP().cq(" / ");
                int n5 = C05125_db.minecraft.UP().cq(String.valueOf(n2));
                int n6 = n3 + n4 + n5;
                int n7 = C05125_db.minecraft.UP().cq(string);
                this.a(" /", 18 + n7 / 2 - n6 / 2 + n3, 9, c02797_aCO, 1);
                this.a(String.valueOf(n), 18 + n7 / 2 - n6 / 2, 9, c02797_aCO2, 2);
                this.a(String.valueOf(n2), 18 + n7 / 2 - n6 / 2 + n3 + n4, 9, c02797_aCO2, 3);
            }
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            this.e(bHy, 0, -1);
            C06920_aF.glPopMatrix();
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showDungeonSecretDisplay.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showDungeonSecretDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Secret Display", new Object[0]);
    }

    private void a(String string, int n, int n2, C02797_aCO c02797_aCO, int n3) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.a(this.bFZ[n3], (float)n, (float)n2, string, c04083_ait.fancyFont.isTrue(), true, c02797_aCO);
    }
}

