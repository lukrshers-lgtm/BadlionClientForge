/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03262_aLC;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class C03261_aLB {
    private static final Logger LOGGER = LogManager.getLogger(C03261_aLB.class);
    private final Map<C02474_WK, C03262_aLC> cNC = new HashMap<C02474_WK, C03262_aLC>();
    private boolean cND = false;

    public int b(C02474_WK c02474_WK, int n) {
        if (this.cNC.isEmpty()) {
            return n;
        }
        C03262_aLC c03262_aLC = this.cNC.get(c02474_WK);
        if (c03262_aLC == null) {
            return n;
        }
        return c03262_aLC.bFF();
    }

    public void bFA() {
        if (this.cND) {
            return;
        }
        for (C03262_aLC c03262_aLC : this.cNC.values()) {
            c03262_aLC.bey();
        }
    }

    public void bFB() {
        Object object;
        this.cND = true;
        for (Map.Entry<C02474_WK, C03262_aLC> object2 : this.cNC.entrySet()) {
            object = object2.getValue();
            GL11.glDeleteTextures((int)((C03262_aLC)object).bFF());
        }
        this.cNC.clear();
        LOGGER.info("Updating custom animations properties");
        if (C03210_aKD.bEz() && C05125_db.getInstance().fK().q("ofAnimatedTextures", true).booleanValue()) {
            List<C03341_aMc.N04384_a> list = C03341_aMc.a("anim", true, null);
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                C02474_WK c02474_WK;
                object = (C03341_aMc.N04384_a)iterator.next();
                C03262_aLC c03262_aLC = C03341_aMc.a((C03341_aMc.N04384_a)object, C03262_aLC.class);
                if (c03262_aLC == null || (c02474_WK = c03262_aLC.bFE().get()) == null || !c03262_aLC.init()) continue;
                this.cNC.put(c02474_WK, c03262_aLC);
            }
        }
        LOGGER.info("Loaded {} custom animations properties", (Object)this.cNC.size());
    }
}

