/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04115_ajY;
import net.badlion.a.C04602_asi;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05521_l;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06493_H
extends C04084_aiu {
    private final transient MutableInt[] bHM = new MutableInt[20];

    public C06493_H() {
        super("Exp Globes", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 78.0f, 78.0f, 1920, 1080));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showExpGlobes.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showExpGlobes.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("EXP Globes", new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            Object object;
            Object object2;
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl = C05125_db.getInstance().fD().isOpen();
            boolean bl2 = c04083_ait.fancyFont.isTrue();
            int n = 12;
            float f2 = 0.6f;
            C04115_ajY c04115_ajY = C04115_ajY.MINING;
            int n2 = 750;
            int n3 = 1000;
            int n4 = 70;
            int n5 = 500;
            if (!bl) {
                if (!C04083_ait.bhg.bau().isPresent()) {
                    return;
                }
                object2 = C04083_ait.bhg.bau().get();
                if (System.currentTimeMillis() - ((C04602_asi.N05845_b)object2).getTimestamp() > 10000L) {
                    return;
                }
                c04115_ajY = ((C04602_asi.N05845_b)object2).bav();
                object = C04083_ait.bhg.g(c04115_ajY);
                n = ((C04602_asi.N05844_a)object).getLevel();
                f2 = (float)(1.0 - (((C04602_asi.N05844_a)object).baA() == 0.0 ? 1.0 : ((C04602_asi.N05844_a)object).baz() / ((C04602_asi.N05844_a)object).baA()));
                n2 = (int)Math.round(((C04602_asi.N05844_a)object).baz());
                n3 = (int)Math.round(((C04602_asi.N05844_a)object).baA());
                n4 = (int)Math.ceil((((C04602_asi.N05844_a)object).baA() - ((C04602_asi.N05844_a)object).baz()) / C04083_ait.bhg.bau().get().baD());
                n5 = (int)(((C04602_asi.N05844_a)object).baB() * 60.0 * 60.0);
            }
            this.aDZ();
            C06920_aF.glScaled(3.25, 3.25, 1.0);
            C05125_db.iW.s(0.0f, 0.0f, 0.0f);
            C05265_gI.b(0.0f, 0.0f, 24.0f, 24.0f, 12.0f, c04083_ait.expGlobeBorderColor);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.a(12, 12, 12, 1.0f - f2, c04083_ait.expGlobeExpColor.Ay());
            C05265_gI.b(1.0f, 1.0f, 22.0f, 22.0f, 11.0f, c04083_ait.expGlobeInnerColor);
            this.f(c04115_ajY);
            C05125_db.iW.r(2.0f, 2.0f, 2.0f);
            if (this.aTO()) {
                int n6;
                object2 = new ArrayList();
                ((ArrayList)object2).add((Object)((Object)C02489_WZ.WHITE) + c04115_ajY.getSkillName() + " " + n);
                object = C01883_LC.b("{0}Exp: {1} / {2}", new Object[]{C02489_WZ.GOLD, n2, n3});
                ((ArrayList)object2).add(object);
                ((ArrayList)object2).add(C01883_LC.b("{0}Exp/hr: {1}", new Object[]{C02489_WZ.GOLD, n5}));
                String string = C01883_LC.b("{0}Actions left: {1}", new Object[]{C02489_WZ.GOLD, n4});
                ((ArrayList)object2).add(string);
                String string2 = bl2 ? "-" : "|";
                StringBuilder stringBuilder = new StringBuilder((Object)((Object)C02489_WZ.GOLD) + "" + (int)((double)(1.0f - f2) * 100.0) + "% [" + (Object)((Object)C02489_WZ.GREEN));
                stringBuilder.append((Object)C02489_WZ.GREEN);
                for (n6 = 0; n6 < (int)((1.0f - f2) * 20.0f); ++n6) {
                    stringBuilder.append(string2);
                }
                stringBuilder.append((Object)C02489_WZ.DARK_GRAY);
                while (n6 < 20) {
                    stringBuilder.append(string2);
                    ++n6;
                }
                stringBuilder.append((Object)C02489_WZ.GOLD).append("]");
                ((ArrayList)object2).add(stringBuilder.toString());
                this.a((ArrayList<String>)object2, Math.max(((String)object).length(), string.length()), bl2);
            }
            this.aEa();
        }
        super.onEvent(event);
    }

    private boolean aTO() {
        if (C05125_db.minecraft.UT() != null || C05125_db.minecraft.UU().afu().afz()) {
            int n = C06227_yQ.aD(C05125_db.minecraft.kY());
            int n2 = C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ());
            int n3 = this.getX();
            int n4 = this.getY();
            int n5 = this.getWidth();
            int n6 = this.getHeight();
            return n >= n3 && n <= n3 + n5 && n2 >= n4 && n2 <= n4 + n6;
        }
        return false;
    }

    private void f(C04115_ajY c04115_ajY) {
        this.a(c04115_ajY.getItem(), 4, 4);
    }

    private void a(ArrayList<String> arrayList, int n, boolean bl) {
        int n2 = n * 3;
        if (n2 < 50) {
            n2 = 50;
        }
        C05125_db.iY.f(11, -1, n2, 21, C06910_W.S(255, 50, 0, 50));
        C05125_db.iY.f(12, 0, n2 - 1, 20, C06910_W.S(255, 0, 0, 0));
        double d2 = bl ? 0.2 : 0.25;
        int n3 = bl ? 30 : 24;
        int n4 = bl ? 10 : 8;
        C06920_aF.glScaled(d2, d2, 0.0);
        for (int i = 0; i < arrayList.size(); ++i) {
            this.a(this.bHM[i], (float)n3, (float)(n4 * i - (bl ? 1 : 0)), arrayList.get(i), bl, false, C02797_aCO.afV);
        }
    }

    private void a(int n, int n2, int n3, float f2, C06908_U c06908_U) {
        C05125_db.iW.dM(false);
        C05125_db.iW.aeo();
        C05125_db.iW.aeb();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_COLOR);
        C05125_db.ja.A(n, n2, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        for (int i = 0; i <= (int)(360.0f * f2); i += 10) {
            float f3 = (float)C02524_XH.sin(Math.toRadians(i));
            float f4 = (float)C02524_XH.cos(Math.toRadians(i));
            C05125_db.ja.A((float)n + f3 * (float)n3, (float)n2 - f4 * (float)n3, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.aea();
        C05125_db.iW.aen();
        C05125_db.iW.dM(true);
    }
}

