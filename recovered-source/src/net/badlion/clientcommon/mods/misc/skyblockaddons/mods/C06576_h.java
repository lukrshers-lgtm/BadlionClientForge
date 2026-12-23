/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03919_afo;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05166_eP;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07022_cB;
import net.badlion.clientcommon.util.C07034_ci;

public class C06576_h
extends C02615_Yt {
    private transient C04083_ait bGg;
    private final transient List<N08081_a> bGh = new ArrayList<N08081_a>();
    private transient boolean bGi = false;
    private transient boolean bGj = false;

    public C06576_h() {
        super("Chat Location Mod", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public boolean isEnabled() {
        return this.bGg.isEnabled() && this.bGg.enableSendChatLocation.isTrue();
    }

    @Override
    public void init() {
        this.bGg = this.getActiveModProfile().getSkyblockAddons();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.CHAT_SENT);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        String string;
        if (event instanceof C05165_eO && this.bGj && (string = ((C05165_eO)event).kE().ajp()).equals("Unknown command. Type \"/help\" for help.")) {
            event.setCancelled(true);
            this.bGj = false;
        }
        if (event instanceof C05166_eP && (string = ((C05166_eP)event).kH()).replace("/", "").toLowerCase(Locale.ROOT).equals(this.bGg.sendChatLocationCommand.toLowerCase(Locale.ROOT))) {
            this.aTe();
            this.bGj = true;
        }
        if (event instanceof C05228_fY && !this.bGh.isEmpty() && (this.bGi || this.bGg.enableChatLocationWaypoints.isTrue())) {
            float f2 = C05125_db.minecraft.US().akf();
            C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
            Iterator<N08081_a> iterator = this.bGh.iterator();
            while (iterator.hasNext()) {
                N08081_a n08081_a = iterator.next();
                long l = System.currentTimeMillis();
                if ((double)n08081_a.bGk + this.bGg.waypointLength.doubleValue() * 60000.0 < (double)l) {
                    iterator.remove();
                    continue;
                }
                C07034_ci.a((double)n08081_a.x, (double)n08081_a.y, (double)n08081_a.z, 1.0, 1.0, 1.0, this.bGg.dwarvenMinesWaypointBackground, true, false, f2);
                C07034_ci.a((double)n08081_a.x, (double)n08081_a.y, (double)n08081_a.z, this.bGg.dwarvenMinesWaypointBackground, true, f2);
                this.a(c02460_Vx, n08081_a);
            }
        }
    }

    private void a(C02460_Vx c02460_Vx, N08081_a n08081_a) {
        double d2 = (double)n08081_a.x - c02460_Vx.act();
        double d3 = (double)n08081_a.y - c02460_Vx.acu();
        double d4 = (double)n08081_a.z - c02460_Vx.acv();
        double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
        String string = "[" + (int)d5 + "m\u00a7r";
        double d6 = C05125_db.minecraft.getGameSettings().agr() * 12;
        if (d5 > d6) {
            d2 = d2 / d5 * d6;
            d3 = d3 / d5 * d6;
            d4 = d4 / d5 * d6;
            d5 = d6;
        }
        float f2 = ((float)d5 * 0.1f + 1.0f) * 0.0266f;
        C02797_aCO c02797_aCO = this.bGg.dwarvenMinesWaypointText;
        C02797_aCO c02797_aCO2 = this.bGg.dwarvenMinesWaypointBackground;
        ArrayList<C07022_cB.N08611_a> arrayList = new ArrayList<C07022_cB.N08611_a>();
        String string2 = n08081_a.name;
        arrayList.add(new C07022_cB.N08611_a(string2, c02797_aCO));
        string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
        arrayList.add(new C07022_cB.N08611_a(string2, this.bGg.dwarvenMinesWaypointsDistanceColor));
        string2 = "]";
        arrayList.add(new C07022_cB.N08611_a(string2, c02797_aCO));
        C07022_cB.a(arrayList, this.bGg.dwarvenMinesWaypointsBadlionFont.booleanValue(), this.bGg.dwarvenMinesWaypointsTextShadow.booleanValue(), d2 + 0.5, d3 + 2.5, d4 + 0.5, (double)f2 / 1.5, c02797_aCO2);
        if (n08081_a.location != null) {
            ArrayList<C07022_cB.N08611_a> arrayList2 = new ArrayList<C07022_cB.N08611_a>();
            arrayList2.add(new C07022_cB.N08611_a(n08081_a.location, c02797_aCO));
            C07022_cB.a(arrayList2, this.bGg.dwarvenMinesWaypointsBadlionFont.booleanValue(), this.bGg.dwarvenMinesWaypointsTextShadow.booleanValue(), d2 + 0.5, d3 + (double)1.8f, d4 + 0.5, f2 / 2.0f, c02797_aCO2);
        }
    }

    public void aTe() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null) {
            c02374_UQ.dP("x: " + (int)c02374_UQ.lO() + ", y: " + (int)c02374_UQ.lP() + ", z: " + (int)c02374_UQ.lQ());
        }
    }

    public void a(String string, float f2, float f3, float f4, String string2) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && this.bGg.enableAddOwnChatLocation.isFalse() && string.equals(c02374_UQ.getName())) {
            return;
        }
        string = C03919_afo.nickManager.apply(string);
        this.bGh.add(new N08081_a(string, (int)f2, (int)f3, (int)f4, string2));
        c02374_UQ.f(C06942_ab.mp((Object)((Object)C02489_WZ.GRAY) + "Loaded waypoint from " + (Object)((Object)C02489_WZ.GOLD) + string));
    }

    public void fN(boolean bl) {
        this.bGi = bl;
    }

    public boolean aTf() {
        return this.bGi;
    }

    public class N08081_a {
        public String name;
        public String location;
        public int x;
        public int y;
        public int z;
        public long bGk;

        public N08081_a(String string, int n, int n2, int n3, String string2) {
            this.name = string;
            this.x = n;
            this.y = n2;
            this.z = n3;
            this.bGk = System.currentTimeMillis();
            this.location = string2;
        }
    }
}

