/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3i
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.regex.Matcher;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03073_aHZ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04175_akf;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3i;

public class C06444_b
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C06444_b.class);
    private static final C02797_aCO bjx = new C02797_aCO(1.0f, 0.0f, 0.0f, 0.0f);
    private final ArrayList<N07889_a> bjy = new ArrayList();
    @C04045_aiH
    private final C04170_aka.N05315_a bjz = new C04170_aka.N05315_a().aHX().a(C04175_akf.EQUALS, "A Vanquisher is spawning nearby!").a((C04171_akb c04171_akb, Matcher matcher) -> this.b(N07890_b.VANQUISHER));
    @C04045_aiH
    private final C04170_aka.N05315_a bjA = new C04170_aka.N05315_a().aHX().a(C04175_akf.EQUALS, "RARE DROP! Nether Star").a((C04171_akb c04171_akb, Matcher matcher) -> this.d(N07890_b.VANQUISHER));

    @C04045_aiH
    private void a(C05228_fY c05228_fY) {
        float f2 = C05125_db.minecraft.US().akf();
        for (N07889_a n07889_a : this.bjy) {
            n07889_a.cM(f2);
        }
    }

    @C04045_aiH
    private void d(C05223_fT c05223_fT) {
        Iterator<N07889_a> iterator = this.bjy.iterator();
        while (iterator.hasNext()) {
            N07889_a n07889_a = iterator.next();
            if (!n07889_a.aEl() && !this.a(n07889_a.bjD)) continue;
            iterator.remove();
        }
    }

    @C04045_aiH
    private void a(C05244_fo c05244_fo) {
        if (!c05244_fo.kw().lb()) {
            return;
        }
        this.bjy.clear();
    }

    private boolean a(N07890_b n07890_b) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        switch (n07890_b) {
            case SLAYER_BOSS: {
                return !c04083_ait.locationShareShareSlayers.isTrue();
            }
            case VANQUISHER: {
                return !c04083_ait.locationShareShareVanquishers.isTrue();
            }
            case INQUISITOR: {
                return !c04083_ait.locationShareShareInquisitors.isTrue();
            }
        }
        throw new IllegalStateException();
    }

    public void b(N07890_b n07890_b) {
        boolean bl;
        if (this.a(n07890_b)) {
            return;
        }
        if (this.c(n07890_b)) {
            return;
        }
        C02554_Xl c02554_Xl = this.aEi();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        N07889_a n07889_a = new N07889_a(c02374_UQ.getName(), c02554_Xl, n07890_b);
        this.bjy.add(n07889_a);
        C02046_OG c02046_OG = C05125_db.getInstance().fl();
        boolean bl2 = bl = c02046_OG.Rv() != null && c02046_OG.Rw() != null;
        if (bl) {
            N07891_c n07891_c = new N07891_c(true, c02374_UQ.getName(), n07890_b, new Vector3i(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ()));
            c02046_OG.Ry().a(c02046_OG.Rw(), new C03073_aHZ("skyblock-auto-location-share", C05125_db.iR.toJson((Object)n07891_c)));
        }
    }

    private boolean c(N07890_b n07890_b) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        for (N07889_a n07889_a : this.bjy) {
            if (n07889_a.bjD != n07890_b || !n07889_a.user.equals(c02374_UQ.getName())) continue;
            return true;
        }
        return false;
    }

    public void d(N07890_b n07890_b) {
        boolean bl;
        if (this.a(n07890_b)) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        boolean bl2 = false;
        Object object = this.bjy.iterator();
        while (object.hasNext()) {
            N07889_a n07889_a = object.next();
            if (n07889_a.bjD != n07890_b || !n07889_a.user.equals(c02374_UQ.getName())) continue;
            object.remove();
            bl2 = true;
        }
        if (!bl2) {
            return;
        }
        object = C05125_db.getInstance().fl();
        boolean bl3 = bl = ((C02046_OG)object).Rv() != null && ((C02046_OG)object).Rw() != null;
        if (bl) {
            N07891_c n07891_c = new N07891_c(false, c02374_UQ.getName(), n07890_b, null);
            ((C02046_OG)object).Ry().a(((C02046_OG)object).Rw(), new C03073_aHZ("skyblock-auto-location-share", C05125_db.iR.toJson((Object)n07891_c)));
        }
    }

    private C02554_Xl aEi() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        return C05125_db.minecraft.Vs().T((int)Math.floor(c02374_UQ.lO()), (int)Math.floor(c02374_UQ.lP()), (int)Math.floor(c02374_UQ.lQ()));
    }

    public void h(UUID uUID, String string) {
        N07891_c n07891_c;
        boolean bl = uUID.equals(Launch.BADLION_UUID);
        if (bl) {
            return;
        }
        try {
            n07891_c = (N07891_c)C05125_db.iR.fromJson(string, N07891_c.class);
        }
        catch (Exception exception) {
            LOGGER.info("Party member version mismatch!");
            LOGGER.catching((Throwable)exception);
            return;
        }
        C05125_db.jp.b(() -> {
            if (n07891_c.isNewWaypoint) {
                C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(n07891_c.waypointPosition.get(0), n07891_c.waypointPosition.get(1), n07891_c.waypointPosition.get(2));
                this.bjy.add(new N07889_a(n07891_c.ownerName, c02554_Xl, n07891_c.waypointType));
                C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
                if (n07891_c.waypointType == N07890_b.INQUISITOR && c04083_ait.locationShareShareInquisitors.isTrue() && c04083_ait.locationShareAlertOnInquis.isTrue()) {
                    C04083_ait.bhb.a(C06479_u.N07948_a.INQUISITOR_SPAWN, System.currentTimeMillis());
                }
            } else {
                Iterator<N07889_a> iterator = this.bjy.iterator();
                while (iterator.hasNext()) {
                    N07889_a n07889_a = iterator.next();
                    if (n07889_a.bjD != n07891_c.waypointType || !n07889_a.user.equals(n07891_c.ownerName)) continue;
                    iterator.remove();
                }
            }
        }, 0L);
    }

    @C02744_aBO
    private static class N07891_c {
        public final boolean isNewWaypoint;
        public final String ownerName;
        public final N07890_b waypointType;
        public final Vector3i waypointPosition;

        public N07891_c(boolean bl, String string, N07890_b n07890_b, Vector3i vector3i) {
            this.isNewWaypoint = bl;
            this.ownerName = string;
            this.waypointType = n07890_b;
            this.waypointPosition = vector3i;
        }
    }

    public static enum N07890_b {
        SLAYER_BOSS,
        INQUISITOR,
        VANQUISHER;


        public String getRenderString() {
            switch (this) {
                case SLAYER_BOSS: {
                    return "Slayer Boss";
                }
                case VANQUISHER: {
                    return "Vanquisher";
                }
                case INQUISITOR: {
                    return "Inquisitor";
                }
            }
            throw new IllegalStateException();
        }
    }

    public static class N07889_a {
        private final String user;
        private final C02554_Xl bjC;
        private final N07890_b bjD;
        private final long bjE;

        public N07889_a(String string, C02554_Xl c02554_Xl, N07890_b n07890_b) {
            this.user = string;
            this.bjC = c02554_Xl;
            this.bjD = n07890_b;
            this.bjE = System.currentTimeMillis();
        }

        public void cM(float f2) {
            double d2 = this.aEk();
            bjx.dL(C02524_XH.O((int)(d2 - 5.0) * 20, 100, 255));
            C07034_ci.a(this.bjC, bjx, false, true, f2);
            bjx.dL(C02524_XH.O((int)(d2 - 5.0) * 10, 50, 100));
            C07034_ci.a(this.bjC, bjx, true, true, f2);
            bjx.dL(C02524_XH.O((int)(d2 - 5.0) * 10, 0, 100));
            C07034_ci.b(this.bjC, bjx, true, true, f2);
            String string = (Object)((Object)C02489_WZ.GOLD) + this.user + "'s " + (Object)((Object)C02489_WZ.WHITE) + this.bjD.getRenderString();
            C07034_ci.a((double)this.bjC.getX() + 0.5, (double)this.bjC.getY() + 1.5, (double)this.bjC.getZ() + 0.5, string, false, true, false, true, f2);
        }

        private double aEk() {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            return C02524_XH.distance(this.bjC.getX(), this.bjC.getY(), this.bjC.getZ(), c02374_UQ.lO(), c02374_UQ.lP(), c02374_UQ.lQ());
        }

        public boolean aEl() {
            return System.currentTimeMillis() - this.bjE > 180000L;
        }
    }
}

