/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02477_WN;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;

public class C06771_cq
extends C02615_Yt {
    public transient boolean cdM = false;
    private transient boolean aRM;

    public C06771_cq() {
        super(C01883_LC.cW("Shinypots"), C01883_LC.cW("Highlight potions in your inventory"), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(97, 91);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991179-ShinyPots-Mod");
        this.names.addAll(Arrays.asList("Glowing Pots", "Enchanted Potions"));
        this.forceNoLiteIcon = true;
        this.hasModOptions = false;
        this.setSection(C04906_ayU.cou);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.RENDER_GAME_PRE);
        this.registerEvent(C06391_a.RENDER_GAME_POST);
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (event.getEventType() == C06391_a.RENDER_GAME_PRE) {
            this.aRM = true;
        }
        if (event.getEventType() == C06391_a.RENDER_GAME_POST) {
            this.aRM = false;
        }
    }

    public boolean apO() {
        if (!this.isEnabled()) {
            return false;
        }
        if (!this.aRM) {
            return true;
        }
        C05125_db.minecraft.UN().q(C05125_db.jd.dY("blc/textures/enchanted_item_glint.png"));
        int n = C05125_db.getInstance().getActiveModProfile().getEnchantGlint().getGlintColor().brd();
        C05125_db.iW.dM(false);
        C05125_db.iW.adX();
        C05125_db.iW.aea();
        C05125_db.iW.aW(768, 1);
        C06920_aF.matrixMode(5890, false);
        C06920_aF.glPushMatrix(false);
        C06920_aF.glScalef(8.0f, 8.0f, 8.0f, false);
        float f2 = (float)(C05125_db.minecraft.Ve() % 3000L) / 3000.0f / 8.0f;
        C06920_aF.glTranslatef(f2, 0.0f, 0.0f, false);
        C06920_aF.glRotatef(-50.0f, 0.0f, 0.0f, 1.0f, false);
        this.hb(n);
        C06920_aF.glPopMatrix(false);
        C06920_aF.glPushMatrix(false);
        C06920_aF.glScalef(8.0f, 8.0f, 8.0f, false);
        float f3 = (float)(C05125_db.minecraft.Ve() % 4873L) / 4873.0f / 8.0f;
        C06920_aF.glTranslatef(-f3, 0.0f, 0.0f, false);
        C06920_aF.glRotatef(10.0f, 0.0f, 0.0f, 1.0f, false);
        this.hb(n);
        C06920_aF.glPopMatrix(false);
        C06920_aF.matrixMode(5888, false);
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.adW();
        C05125_db.iW.dM(true);
        C05125_db.minecraft.UN().q(C05125_db.jd.dY("textures/atlas/blocks.png"));
        return true;
    }

    public void hb(int n) {
        C02477_WN c02477_WN = C05125_db.minecraft.dG("minecraft:items/potion_overlay");
        C02477_WN c02477_WN2 = C05125_db.minecraft.dG("minecraft:items/potion_bottle_splash");
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        c02496_Wg.A(0.0, 1.0, 1.0).b(c02477_WN2.aiD(), c02477_WN2.aiF()).dj(n).endVertex();
        c02496_Wg.A(0.0, 0.0, 1.0).b(c02477_WN2.aiD(), c02477_WN2.aiG()).dj(n).endVertex();
        c02496_Wg.A(1.0, 0.0, 1.0).b(c02477_WN2.aiE(), c02477_WN2.aiG()).dj(n).endVertex();
        c02496_Wg.A(1.0, 1.0, 1.0).b(c02477_WN2.aiE(), c02477_WN2.aiF()).dj(n).endVertex();
        c02496_Wg.A(0.0, 1.0, 1.0).b(c02477_WN.aiD(), c02477_WN.aiF()).dj(n).endVertex();
        c02496_Wg.A(0.0, 0.0, 1.0).b(c02477_WN.aiD(), c02477_WN.aiG()).dj(n).endVertex();
        c02496_Wg.A(1.0, 0.0, 1.0).b(c02477_WN.aiE(), c02477_WN.aiG()).dj(n).endVertex();
        c02496_Wg.A(1.0, 1.0, 1.0).b(c02477_WN.aiE(), c02477_WN.aiF()).dj(n).endVertex();
        c02496_Wg.RI();
    }
}

