/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.time.FastDateFormat
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02538_XV;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06567_o;
import net.badlion.clientcommon.util.C07022_cB;
import org.apache.commons.lang3.time.FastDateFormat;

public class C06566_n
extends C02615_Yt {
    private static final FastDateFormat bRK = FastDateFormat.getInstance((String)"mm:ss", (Locale)Locale.ROOT);
    private final transient List<N08068_b> bRL = new ArrayList<N08068_b>();
    private transient C02599_Yd qA;
    private transient int adj;

    public C06566_n() {
        super("GemStoneMineTracker", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.BLOCK_CHANGE);
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_RENDER);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        return c04083_ait.isEnabled() && c04083_ait.trackGemstoneMine.isTrue() && c04617_asx != null && c04617_asx.isCrystalHollows();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05223_fT) {
            ++this.adj;
            if (this.adj % 20 == 0) {
                this.adj = 0;
                Iterator<N08068_b> iterator = this.bRL.iterator();
                while (iterator.hasNext()) {
                    N08068_b n08068_b = iterator.next();
                    n08068_b.aYh();
                    if (!n08068_b.isExpired()) continue;
                    iterator.remove();
                }
            }
        } else if (event instanceof C05228_fY) {
            this.aYe();
        } else if (event instanceof C05162_eL) {
            C05162_eL c05162_eL = (C05162_eL)event;
            this.a(c05162_eL.kx(), c05162_eL.ky(), c05162_eL.kz());
        }
        super.onEvent(event);
    }

    private void a(C02554_Xl c02554_Xl, C02541_XY c02541_XY, C02541_XY c02541_XY2) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || c02374_UQ.b(c02554_Xl) > 10.0) {
            return;
        }
        if (!c02541_XY2.alX().akL()) {
            return;
        }
        if (!c02541_XY.alX().aba()) {
            return;
        }
        Iterator<N08068_b> iterator = this.bRL.iterator();
        boolean bl = false;
        while (iterator.hasNext()) {
            N08068_b n08068_b = iterator.next();
            boolean bl2 = "NOW".equals(n08068_b.bRO);
            boolean bl3 = n08068_b.E(c02554_Xl);
            if (bl3 && bl2) {
                bl = false;
                iterator.remove();
                continue;
            }
            if (!bl3) continue;
            bl = true;
        }
        if (bl) {
            return;
        }
        this.bRL.add(new N08068_b(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), System.currentTimeMillis(), c02541_XY.aml(), null));
    }

    private void aYe() {
        C04083_ait c04083_ait = this.getActiveModProfile().getSkyblockAddons();
        for (N08068_b n08068_b : this.bRL) {
            List list = n08068_b.getText();
            C07022_cB.a((List<C07022_cB.N08611_a>)list, c04083_ait.fancyFont.booleanValue(), false, n08068_b.x + 0.5, n08068_b.y + 1.0, n08068_b.z + 0.5, true);
        }
    }

    public void aYf() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (this.qA == null) {
            this.qA = c02599_Yd;
        } else if (!this.qA.equals(c02599_Yd)) {
            this.bRL.clear();
            this.qA = c02599_Yd;
        }
    }

    private static class N08068_b {
        private static final long bRN = 300000L;
        private final double x;
        private final double y;
        private final double z;
        private final long time;
        private final C02797_aCO color;
        private String bRO = "05:00";

        private N08068_b(int n, int n2, int n3, long l, C02538_XV c02538_XV) {
            this.x = n;
            this.y = n2;
            this.z = n3;
            this.time = l;
            this.color = c02538_XV.modColor().brl();
            this.color.dL(1.0f);
        }

        private boolean E(C02554_Xl c02554_Xl) {
            double d2;
            double d3;
            double d4 = this.x - (double)c02554_Xl.getX();
            return d4 * d4 + (d3 = this.y - (double)c02554_Xl.getY()) * d3 + (d2 = this.z - (double)c02554_Xl.getZ()) * d2 <= 25.0;
        }

        private void aYh() {
            long l = System.currentTimeMillis() - this.time;
            long l2 = 300000L - l;
            if (l2 < 0L) {
                if (l2 < -300000L) {
                    this.bRO = "REMOVE";
                    return;
                }
                this.bRO = "NOW";
                return;
            }
            this.bRO = bRK.format(l2);
        }

        private boolean isExpired() {
            return "REMOVE".equals(this.bRO);
        }

        private List<C07022_cB.N08611_a> getText() {
            C07022_cB.N08611_a n08611_a = new C07022_cB.N08611_a("Gem Stone " + this.bRO, this.color);
            return Collections.singletonList(n08611_a);
        }

        /* synthetic */ N08068_b(int n, int n2, int n3, long l, C02538_XV c02538_XV, C06567_o c06567_o) {
            this(n, n2, n3, l, c02538_XV);
        }
    }

    private static class N08067_a {
        private final C02554_Xl qx;
        private final C02538_XV bRM;

        private N08067_a(C02554_Xl c02554_Xl, C02538_XV c02538_XV) {
            this.qx = c02554_Xl;
            this.bRM = c02538_XV;
        }
    }
}

