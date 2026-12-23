/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02616_Yu;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02878_aDq;
import net.badlion.a.C04851_axS;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@C02744_aBO
public class C07006_bm {
    private static final Logger LOGGER = LogManager.getLogger(C07006_bm.class);
    private final Set<C02613_Yr> supportedMods = new HashSet<C02613_Yr>();

    public void v(JsonObject jsonObject) {
        if (jsonObject.has("clicksPerSecondLimitRight") || jsonObject.has("clicksPerSecondLimit")) {
            C05125_db.jE.kE(jsonObject.toString());
        }
        if (jsonObject.has("modsDisallowed")) {
            C05125_db.getInstance().getModProfileManager().fd(jsonObject.get("modsDisallowed").getAsJsonObject().toString());
        }
        if (jsonObject.has("type") && jsonObject.has("payload")) {
            JsonObject jsonObject2;
            String string = jsonObject.get("type").getAsString();
            if ("notification".equals(string) && (jsonObject2 = jsonObject.get("payload").getAsJsonObject()).has("type") && "modapi".equals(jsonObject2.get("type").getAsString())) {
                C05125_db.getInstance().fJ().g(jsonObject2);
            }
            if ("cosmetics".equals(string)) {
                jsonObject2 = jsonObject.get("payload").getAsJsonObject();
                C05125_db.getInstance().eY().a((C02878_aDq)C05125_db.iR.fromJson((JsonElement)jsonObject2, C02878_aDq.class));
            }
        } else if (jsonObject.has("mod") && jsonObject.has("payload")) {
            String string = jsonObject.get("mod").getAsString();
            JsonObject jsonObject3 = jsonObject.get("payload").getAsJsonObject();
            if (string == null || jsonObject3 == null) {
                return;
            }
            C02613_Yr c02613_Yr = null;
            for (C02613_Yr c02613_Yr2 : this.supportedMods) {
                String string2 = c02613_Yr2.getName().toLowerCase(Locale.ROOT).replaceAll(" ", "");
                if (!string2.equalsIgnoreCase(string) && !string2.startsWith(string.toLowerCase(Locale.ROOT))) continue;
                c02613_Yr = c02613_Yr2;
                break;
            }
            if (c02613_Yr == null) {
                return;
            }
            ((C02616_Yu)((Object)c02613_Yr)).h(jsonObject3);
        }
    }

    public void anE() {
        for (C02613_Yr c02613_Yr : this.supportedMods) {
            ((C02616_Yu)((Object)c02613_Yr)).anE();
        }
        C05125_db.getInstance().eY().bsM();
    }

    public void t(C02613_Yr c02613_Yr) {
        this.supportedMods.add(c02613_Yr);
    }

    @C02744_aBO
    public static class N08592_b {
        private final UUID uuid;
        private final int color;
        private final double x;
        private final double y;
        private final double z;

        public N08592_b(UUID uUID, int n, double d2, double d3, double d4) {
            this.uuid = uUID;
            this.color = n;
            this.x = d2;
            this.y = d3;
            this.z = d4;
        }

        public UUID getUuid() {
            return this.uuid;
        }

        public int getColor() {
            return this.color;
        }

        public double getX() {
            return this.x;
        }

        public double getY() {
            return this.y;
        }

        public double lg() {
            return this.z;
        }
    }

    @C02744_aBO
    public static class N08593_c {
        private long id;
        private N08591_a location;
        private String name;
        private boolean allowToAdd;
        private boolean sentBefore;
        private transient C04851_axS blcWaypoint;

        public N08593_c(long l, N08591_a n08591_a, String string, boolean bl, boolean bl2) {
            this.id = l;
            this.location = n08591_a;
            this.name = string;
            this.allowToAdd = bl;
            this.sentBefore = bl2;
        }

        public C04851_axS bCf() {
            if (this.blcWaypoint == null) {
                C04851_axS c04851_axS = new C04851_axS();
                c04851_axS.B(this.location.getX());
                c04851_axS.C(this.location.getY());
                c04851_axS.D(this.location.lg());
                c04851_axS.setName(this.name);
                this.blcWaypoint = c04851_axS;
            }
            return this.blcWaypoint;
        }

        public long getId() {
            return this.id;
        }

        public N08591_a bCg() {
            return this.location;
        }

        public String getName() {
            return this.name;
        }

        public boolean bCh() {
            return this.allowToAdd;
        }

        public boolean bCi() {
            return this.sentBefore;
        }
    }

    @C02744_aBO
    public static class N08591_a {
        private String world;
        private double x;
        private double y;
        private double z;

        public N08591_a(String string, double d2, double d3, double d4) {
            this.world = string;
            this.x = d2;
            this.y = d3;
            this.z = d4;
        }

        public String bCe() {
            return this.world;
        }

        public double getX() {
            return this.x;
        }

        public double getY() {
            return this.y;
        }

        public double lg() {
            return this.z;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            N08591_a n08591_a = (N08591_a)object;
            return this.world.equals(n08591_a.bCe()) && this.getX() == n08591_a.getX() && this.getY() == n08591_a.getY() && this.lg() == n08591_a.lg();
        }

        public int hashCode() {
            return Objects.hash(this.world, this.x, this.y, this.z);
        }
    }
}

