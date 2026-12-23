/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.util;

import com.google.gson.JsonObject;
import net.badlion.a.C01538_Ec;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05321_hL;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.C07028_cc;

public class C06999_bf {
    public static final boolean hP = Launch.BADLION_UUID != null && Launch.BADLION_UUID.getLeastSignificantBits() % 2L != 0L;
    private final C02474_WK cGE;
    private int x;
    private int y;
    private int width;
    private int height;
    private final String cGF = C01883_LC.b("Start typing to search...", new Object[0]);
    private final String cGG = C01883_LC.b("Search...", new Object[0]);
    private String text = "";
    private boolean focused = false;

    public C06999_bf(int n, int n2, int n3, int n4) {
        this.cGE = C05125_db.jd.dY("textures/gui/container/creative_inventory/tab_item_search.png");
        this.x = n;
        this.y = n2;
        this.width = n3;
        this.height = n4;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void render(int n, int n2) {
        C05125_db.iY.f(this.x - 1, this.y - 1, this.x + this.width + 1, this.y + this.height + 1, -16777216);
        C02496_Wg c02496_Wg = C05125_db.ja;
        boolean bl = this.cb(n, n2);
        if (bl) {
            C05125_db.getInstance().fE().b(C05263_gG.N06624_a.EDIT_TEXT);
        }
        float f2 = bl ? 1.0f : 0.65f;
        C05125_db.iW.color(f2, f2, f2, 1.0f);
        C05125_db.minecraft.UN().q(this.cGE);
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX);
        c02496_Wg.A(this.x + 1, this.y, 0.0).b(0.31640625, 0.015625).endVertex();
        c02496_Wg.A(this.x - 1 + this.width, this.y, 0.0).b(0.66015625, 0.015625).endVertex();
        c02496_Wg.A(this.x - 1 + this.width, this.y + this.height, 0.0).b(0.66015625, 0.0625).endVertex();
        c02496_Wg.A(this.x + 1, this.y + this.height, 0.0).b(0.31640625, 0.0625).endVertex();
        c02496_Wg.A(this.x, this.y, 0.0).b(0.3125, 0.015625).endVertex();
        c02496_Wg.A(this.x + 1, this.y, 0.0).b(0.3125, 0.015625).endVertex();
        c02496_Wg.A(this.x + 1, this.y + this.height, 0.0).b(0.3125, 0.0625).endVertex();
        c02496_Wg.A(this.x, this.y + this.height, 0.0).b(0.3125, 0.0625).endVertex();
        c02496_Wg.A(this.x + this.width - 1, this.y, 0.0).b(0.66015625, 0.015625).endVertex();
        c02496_Wg.A(this.x + this.width, this.y, 0.0).b(0.6640625, 0.015625).endVertex();
        c02496_Wg.A(this.x + this.width, this.y + this.height, 0.0).b(0.6640625, 0.0625).endVertex();
        c02496_Wg.A(this.x + this.width - 1, this.y + this.height, 0.0).b(0.66015625, 0.0625).endVertex();
        c02496_Wg.RI();
        try {
            float f3 = (float)C05125_db.minecraft.UI() / (float)C05125_db.minecraft.UK();
            float f4 = (float)C05125_db.minecraft.UJ() / (float)C05125_db.minecraft.UL();
            C07028_cc.V((int)((float)this.x * f3), (int)((float)this.y * f4), (int)((float)(this.width - 2) * f3), (int)((float)this.height * f4));
            if (this.text.isEmpty()) {
                C05125_db.minecraft.UP().c(this.focused ? this.cGF : this.cGG, this.x + 3, this.y + 6, bl ? -120 : -2236963, false);
            } else {
                C05125_db.minecraft.UP().c(this.text, this.x + 3, this.y + 6, -1, true);
            }
            if (this.focused) {
                boolean bl2;
                boolean bl3 = bl2 = System.currentTimeMillis() % 400L < 200L;
                if (bl2) {
                    boolean bl4 = this.text.isEmpty();
                    int n3 = bl4 ? -1 : C05125_db.minecraft.UP().cq(this.text);
                    C05125_db.minecraft.UP().c("_", this.x + n3 + 4, (float)(this.y + 6) + (bl4 ? 0.6f : 0.0f), -1, !bl4);
                }
            }
        }
        finally {
            C07028_cc.bCZ();
        }
    }

    public void f(char c2, int n) {
        if (n == 14) {
            if (!this.text.isEmpty()) {
                this.text = C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LCONTROL) ? "" : this.text.substring(0, this.text.length() - 1);
                this.qH();
            }
            return;
        }
        if (n == 45) {
            this.text = "";
            this.qH();
            return;
        }
        if (this.i(c2)) {
            String string = this.text + c2;
            float f2 = C05125_db.minecraft.UP().cq(string);
            if (f2 < (float)(this.width - 10)) {
                this.text = string;
                this.qH();
            }
        }
    }

    public boolean ar(int n, int n2, int n3) {
        if (n3 == 0) {
            boolean bl = this.cb(n, n2);
            C01538_Ec<?> c01538_Ec = this.pa();
            if (c01538_Ec == null) {
                return false;
            }
            if (!this.focused && bl) {
                int n4 = this.width;
                float f2 = (float)C05125_db.minecraft.UI() / (float)C05125_db.minecraft.UK();
                this.width = (int)(c01538_Ec.width / f2);
                this.x -= this.width - n4;
                this.focused = true;
                if (c01538_Ec.isHidden()) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("type", "escape_menu");
                    C05125_db.getInstance().fn().a(C02027_No.CLIENT_GLOBAL_SEARCH_OPENED, jsonObject);
                }
                c01538_Ec.bj(false);
                c01538_Ec.AY();
            }
            return bl;
        }
        return false;
    }

    private boolean cb(int n, int n2) {
        return n >= this.x && n <= this.x + this.width && n2 >= this.y && n2 <= this.y + this.height;
    }

    private boolean i(char c2) {
        return c2 != '\u00a7' && c2 >= ' ' && c2 != '\u007f';
    }

    public boolean isFocused() {
        return this.focused;
    }

    private void qH() {
        C01538_Ec<?> c01538_Ec = this.pa();
        if (c01538_Ec != null) {
            c01538_Ec.aK(this.text);
        }
    }

    public C01538_Ec<?> pa() {
        C05321_hL c05321_hL = C05125_db.getInstance().fI().r(C05321_hL.class);
        if (c05321_hL != null) {
            return c05321_hL.pa();
        }
        return null;
    }
}

