/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.common.collect.Sets;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import net.badlion.a.C02027_No;
import net.badlion.a.C02030_Nr;
import net.badlion.a.C02043_OD;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03256_aKx;
import net.badlion.a.C03845_aeT;
import net.badlion.a.C03846_aeU;
import net.badlion.a.C03847_aeV;
import net.badlion.a.C03848_aeW;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05166_eP;
import net.badlion.a.C05167_eQ;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05213_fJ;
import net.badlion.a.C05215_fL;
import net.badlion.a.C05216_fM;
import net.badlion.a.C05224_fU;
import net.badlion.a.C05237_fh;
import net.badlion.a.C05238_fi;
import net.badlion.a.C05239_fj;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.packet.impl.clientbound.event.ClientboundLocationPacket;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C03255_aKw
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C03255_aKw.class);
    private static final Map<String, C03847_aeV> cKB = new HashMap<String, C03847_aeV>();
    public static final String cKC = "^(?:.*\\.)?hypixel\\.(?:net|io|net\\.cn)\\.?$";
    public static final Pattern cKD = Pattern.compile("Party Finder > ([a-zA-Z_0-9]+) joined the dungeon group! \\([a-zA-Z]+ Level [0-9]+\\)");
    private transient Pattern cKE;
    private volatile transient boolean cKF = false;
    private transient N04287_b cKG = null;
    private volatile transient boolean cKH = false;
    private transient boolean cKI = false;
    private transient boolean cKJ = false;
    private transient boolean cKK = false;
    private transient long cKL = -1L;
    private transient boolean cKM = true;
    private transient N04286_a cKN = null;
    private transient String cKO = null;
    private final transient Set<String> cKP = new HashSet<String>();
    private transient UUID cKQ = null;

    public C03255_aKw() {
        super("", "", true, new C02618_Yw[0]);
        this.cKE = Pattern.compile(cKC);
        HypixelModAPI.getInstance().subscribeToEventPacket(ClientboundLocationPacket.class);
        HypixelModAPI.getInstance().createHandler(ClientboundLocationPacket.class, this::a);
    }

    @Override
    public void init() {
        Pattern pattern;
        if (C05125_db.getInstance().fu().customHypixelIpRegex != null) {
            try {
                pattern = Pattern.compile(C05125_db.getInstance().fu().customHypixelIpRegex);
            }
            catch (PatternSyntaxException patternSyntaxException) {
                patternSyntaxException.printStackTrace();
                System.err.println("Replacing custom Hypixel IP regex with default, since custom regex was invalid.");
                pattern = Pattern.compile(cKC);
            }
        } else {
            pattern = Pattern.compile(cKC);
        }
        this.cKE = pattern;
        this.setShowInModslist(false);
        this.registerEvent(C06391_a.SERVER_JOIN);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.registerEvent(C06391_a.WORLD_SWITCH);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.CHAT_SENT);
        this.registerEvent(C06391_a.TITLE_EVENT);
        this.registerEvent(C06391_a.SINGLEPLAYER_DISCONNECT);
        this.registerEvent(C06391_a.SINGLEPLAYER_JOIN);
        this.registerEvent(C06391_a.CHUNK_LOAD);
        this.registerEvent(C06391_a.HYPIXEL_CHANGE_LOCATION);
        String string = C05125_db.minecraft.Vz();
        if (string != null) {
            this.mM(string);
        }
        C03255_aKw.bEi();
    }

    private void a(ClientboundLocationPacket clientboundLocationPacket) {
        N04287_b n04287_b = N04287_b.b(clientboundLocationPacket);
        C05125_db.jp.m(() -> {
            if (!Objects.equals(n04287_b, this.cKG)) {
                this.cKG = n04287_b;
                C05239_fj c05239_fj = new C05239_fj(this.cKG);
                C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(c05239_fj);
                this.b(c05239_fj);
                C02043_OD c02043_OD = C05125_db.getInstance().fl().Ry();
                if (this.cKF) {
                    c02043_OD.dm(this.a(this.cKG));
                } else {
                    c02043_OD.Rl();
                }
            }
        });
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05213_fJ) {
            this.mM(((C05213_fJ)event).getServerName());
        } else if (event instanceof C05212_fI || event instanceof C05215_fL || event instanceof C05216_fM) {
            this.mM(null);
        } else if (event instanceof C05244_fo) {
            if (((C05244_fo)event).lb()) {
                this.cKQ = null;
                if (this.atB()) {
                    this.cKH = true;
                }
            }
        } else if (event instanceof C05167_eQ) {
            if (this.cKH) {
                this.cKH = false;
                if (this.cKK) {
                    this.cKK = false;
                    this.bEa();
                }
            }
        } else if (event instanceof C05165_eO) {
            C02555_Xm c02555_Xm = ((C05165_eO)event).kE();
            if (c02555_Xm == null) {
                return;
            }
            this.I(c02555_Xm);
        } else if (event instanceof C05166_eP) {
            this.mL(((C05166_eP)event).kH());
        } else if (event instanceof C05224_fU) {
            C02555_Xm c02555_Xm = ((C05224_fU)event).kE();
            if (c02555_Xm == null) {
                return;
            }
            this.I(c02555_Xm);
        } else if (event instanceof C05239_fj) {
            C05239_fj c05239_fj = (C05239_fj)event;
            N04287_b n04287_b = c05239_fj.kQ();
            if (n04287_b == null || n04287_b.gametype == null) {
                return;
            }
            C02030_Nr c02030_Nr = new C02030_Nr(n04287_b.gametype);
            JsonObject jsonObject = C05125_db.iR.toJsonTree((Object)c02030_Nr).getAsJsonObject();
            C05125_db.getInstance().fn().a(C02027_No.HYPIXEL_SESSION, jsonObject);
        }
        super.onEvent(event);
    }

    private void a(C03847_aeV c03847_aeV) {
        if (C05125_db.getInstance().fl().Rv() == null) {
            return;
        }
        C05125_db.jp.b(new C03256_aKx(this, c03847_aeV), 1500L);
    }

    private void I(C02555_Xm c02555_Xm) {
        String string;
        if (c02555_Xm == null || !c02555_Xm.ajy()) {
            return;
        }
        this.J(c02555_Xm);
        this.K(c02555_Xm);
        String string2 = string = this.cKG == null ? null : this.cKG.bEl();
        if (string == null) {
            return;
        }
        if (string.equals("PROTOTYPE") && (string = this.cKG.getMode()) == null) {
            return;
        }
        if ((c02555_Xm.ajp().contains("New combatants") || c02555_Xm.ajp().contains("You have been put back into your old team")) && string.equals("MCGO")) {
            this.cKI = true;
        }
        if (this.cKI) {
            boolean bl;
            String string3 = c02555_Xm.ajr();
            switch (string) {
                case "WOOL_WARS": {
                    bl = string3.contains(C02489_WZ.YELLOW.toString()) && string3.contains(C02489_WZ.BOLD.toString());
                    break;
                }
                case "BEDWARS": {
                    String string4 = C02489_WZ.getTextWithoutFormattingCodes(string3).trim();
                    bl = string4.equals("Bed Wars");
                    break;
                }
                case "MCGO": {
                    bl = c02555_Xm.ajp().contains("You have been put back into your old team") || c02555_Xm.ajp().contains("\u25ac") || c02555_Xm.ajp().contains("New combatants");
                    break;
                }
                default: {
                    bl = string3.contains("\u25ac");
                }
            }
            if (bl) {
                this.cKI = false;
                Object object = new C05237_fh(string);
                C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent((Event)object);
                C03847_aeV c03847_aeV = cKB.get(string);
                if (c03847_aeV != null) {
                    this.a(c03847_aeV);
                    C05125_db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers().awt();
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private void J(C02555_Xm c02555_Xm) {
        boolean bl;
        Object object;
        Object object3;
        if (!this.atB()) {
            return;
        }
        String string = c02555_Xm.ajr().trim();
        String string2 = c02555_Xm.ajq();
        if (string.startsWith("\u00a7cYou are not currently in a party")) {
            this.cKO = null;
            this.cKP.clear();
        } else {
            int n;
            if (string2.startsWith("Party Leader: ")) {
                void bl2;
                object3 = string2.replace("Party Leader: ", "").split(" ");
                Object object2 = null;
                object = object3;
                n = ((String[])object).length;
                for (int i = 0; i < n; ++i) {
                    String string3 = object[i];
                    if (string3.equals("\u25cf") || string3.startsWith("[")) continue;
                    String string4 = string3;
                }
                if (bl2 != null) {
                    this.cKP.add((String)bl2);
                    this.cKO = bl2;
                }
            }
            if (string2.startsWith("Party Leader: ") || string2.startsWith("Party Members: ") || string2.startsWith("Party Moderators: ")) {
                object3 = string2.replace("Party Leader: ", "").replace("Party Members: ", "").replace("Party Moderators: ", "").split(" ");
                String[] stringArray = object3;
                int n2 = stringArray.length;
                for (n = 0; n < n2; ++n) {
                    String string5 = stringArray[n];
                    if (string5.equals("\u25cf") || string5.startsWith("[")) continue;
                    this.cKP.add(string5);
                }
            }
        }
        if (string2.startsWith("The party was transferred to ")) {
            object3 = string2.replace("The party was transferred to ", "").split(" by ");
            String[] stringArray = object3[0].split(" ");
            this.cKO = stringArray[stringArray.length - 1];
        }
        if (string.startsWith("\u00a7eYou have joined") && string.endsWith("'s \u00a7r\u00a7eparty!\u00a7r")) {
            String string6;
            object3 = string.split(" ");
            this.cKO = string6 = C02489_WZ.stripColorCodesIncludingInvalid(object3[((String[])object3).length - 2].replace("'s", ""));
            this.cKP.clear();
            this.cKP.add(C05125_db.minecraft.UQ().getName());
            this.cKP.add(string6);
            return;
        }
        if (string.startsWith("\u00a7eYou'll be partying with:")) {
            object3 = string2.replace("You'll be partying with: ", "").split(",");
            for (String string7 : object3) {
                this.cKP.add(string7.split(" ")[0]);
            }
            return;
        }
        if (string.startsWith("\u00a7eYou left the party.") || string.startsWith("\u00a7You have been kicked from the party") || string.startsWith("\u00a7cThe party was disbanded") || string2.equals("The party was disbanded because all invites expired and the party was empty") || string.endsWith("\u00a7r\u00a7ehas disbanded the party!\u00a7r")) {
            this.cKO = null;
            this.cKP.clear();
            return;
        }
        object3 = null;
        boolean bl3 = false;
        if (string.endsWith(" \u00a7r\u00a7ejoined the party.\u00a7r")) {
            object = string.split(" \u00a7r\u00a7ejoined the party.\u00a7r");
            object3 = C02489_WZ.stripColorCodesIncludingInvalid(object[0]);
            boolean bl4 = true;
        }
        if (string.endsWith(" \u00a7r\u00a7ehas left the party.\u00a7r")) {
            object = string.split(" \u00a7r\u00a7ehas left the party.\u00a7r");
            object3 = C02489_WZ.stripColorCodesIncludingInvalid(object[0]);
            this.cKP.remove(object3);
            boolean bl5 = false;
        }
        if (string.endsWith(" \u00a7r\u00a7ehas been removed from the party.\u00a7r")) {
            object = string.split(" \u00a7r\u00a7ehas been removed from the party.\u00a7r");
            object3 = C02489_WZ.stripColorCodesIncludingInvalid(object[0]);
            this.cKP.remove(object3);
            boolean bl6 = false;
        }
        if (string.endsWith(" \u00a7r\u00a7ewas removed from your party because they disconnected\u00a7r")) {
            object = string.split(" \u00a7r\u00a7ewas removed from your party because they disconnected\u00a7r");
            object3 = C02489_WZ.stripColorCodesIncludingInvalid(object[0]);
            this.cKP.remove(object3);
            boolean bl7 = false;
        }
        if (object3 == null && ((Matcher)(object = cKD.matcher(c02555_Xm.ajp()))).matches()) {
            object3 = ((Matcher)object).group(1);
            bl = true;
            if (((String)object3).equalsIgnoreCase(C05125_db.minecraft.UQ().getName())) {
                this.bEa();
                return;
            }
        }
        if (object3 != null) {
            if (((String)(object3 = ((String)object3).trim())).contains("] ")) {
                object3 = ((String)object3).split(" ")[1];
            }
            if (this.cKO == null) {
                if (bl) {
                    this.cKO = C05125_db.minecraft.UQ().getName();
                    this.cKP.clear();
                    this.cKP.add(C05125_db.minecraft.UQ().getName());
                } else {
                    return;
                }
            }
            if (bl) {
                this.cKP.add((String)object3);
            } else {
                this.cKP.remove(object3);
            }
        }
    }

    private void mL(String string) {
        if (string == null || !this.atB()) {
            return;
        }
        if (!(string = string.toLowerCase(Locale.ROOT)).startsWith("/g") || !string.contains(" ")) {
            return;
        }
        String[] stringArray = string.split(" ");
        String string2 = stringArray[0];
        if (!string2.equals("/g") && !string2.equals("/guild")) {
            return;
        }
        String string3 = stringArray[1];
        HashSet hashSet = Sets.newHashSet((Object[])new String[]{"accept", "disband", "kick", "confirm", "join"});
        HashSet hashSet2 = Sets.newHashSet((Object[])new String[]{"accept", "kick", "join"});
        HashSet hashSet3 = Sets.newHashSet((Object[])new String[]{"disband", "kick", "confirm"});
        if (hashSet.contains(string3)) {
            if (hashSet2.contains(string3) && stringArray.length <= 2) {
                return;
            }
            if (hashSet3.contains(string3) && this.cKN == null) {
                return;
            }
            C05125_db.getInstance().fH().LT().biv();
        }
    }

    private void K(C02555_Xm c02555_Xm) {
        String string = c02555_Xm.ajq();
        if (string.startsWith("SMP ID: ")) {
            String string2 = string.substring("SMP ID: ".length());
            try {
                this.cKQ = UUID.fromString(string2);
            }
            catch (Exception exception) {
                this.cKQ = null;
                LOGGER.throwing((Throwable)exception);
            }
        }
    }

    private void bEa() {
        C05125_db.jp.b(() -> {
            this.cKP.clear();
            this.cKP.add(C05125_db.minecraft.UQ().getName());
            C05125_db.minecraft.UQ().dP("/party list");
        }, 1000L);
    }

    public String a(N04287_b n04287_b) {
        if (n04287_b != null) {
            return "HP|" + this.cKG.server;
        }
        return "HP|UNKNOWN";
    }

    private void b(C05239_fj c05239_fj) {
        String string = c05239_fj.kQ().bEl();
        if (string == null) {
            return;
        }
        if (string.equals("PROTOTYPE")) {
            string = c05239_fj.kQ().getMode();
        }
        if (cKB.containsKey(string)) {
            this.cKI = true;
        }
    }

    public boolean atB() {
        return this.cKF;
    }

    public boolean bEb() {
        return this.cKH;
    }

    public N04287_b bEc() {
        if (!this.atB()) {
            return null;
        }
        return this.cKG;
    }

    private void mM(String string) {
        boolean bl = this.atB();
        if (string == null) {
            this.cKF = false;
            this.cKG = null;
            if (bl) {
                this.bEd();
            }
            return;
        }
        this.cKF = this.cKE.matcher(string.toLowerCase(Locale.ROOT)).matches();
        if (this.atB()) {
            if (this.cKM) {
                this.cKM = false;
                this.cKK = true;
            }
            C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(new C05238_fi());
        } else if (bl) {
            this.bEd();
        }
        if (!bl && this.atB()) {
            C05125_db.getInstance().fH().LT().biv();
            if (this.cKL != -1L) {
                long l = System.currentTimeMillis() - this.cKL;
                if (l > TimeUnit.MINUTES.toMillis(5L)) {
                    this.cKJ = false;
                }
                this.cKL = -1L;
            }
            if (this.cKJ) {
                this.cKJ = false;
                this.cKK = true;
            }
        }
    }

    private void bEd() {
        C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(new C05239_fj(null));
        this.cKL = System.currentTimeMillis();
        this.cKJ = !this.cKP.isEmpty();
        this.cKP.clear();
    }

    public N04286_a bEe() {
        return this.cKN;
    }

    public void a(N04286_a n04286_a) {
        this.cKN = n04286_a;
    }

    public String bEf() {
        return this.cKO;
    }

    public Set<String> bEg() {
        return this.cKP;
    }

    @Nullable
    public UUID bEh() {
        if (this.cKQ == null) {
            return null;
        }
        N04287_b n04287_b = this.bEc();
        if (n04287_b == null || !"SMP".equals(n04287_b.getServer())) {
            return null;
        }
        return this.cKQ;
    }

    public static void bEi() {
        cKB.put("BEDWARS", new C03845_aeT());
        cKB.put("SKYWARS", new C03846_aeU());
        cKB.put("SURVIVAL_GAMES", new C03848_aeW());
        cKB.put("WOOL_WARS", new C03845_aeT());
        cKB.put("MCGO", new C03845_aeT());
        cKB.put("SPEED_UHC", new C03846_aeU());
        cKB.put("DUELS", new C03848_aeW());
    }

    public Pattern bEj() {
        return this.cKE;
    }

    static /* synthetic */ N04287_b a(C03255_aKw c03255_aKw) {
        return c03255_aKw.cKG;
    }

    public static class N04286_a {
        public final List<N04285_a_a> cKT = new ArrayList<N04285_a_a>();
    }

    @C02744_aBO
    public static class N04287_b {
        String server;
        String gametype;
        String lobbyname;
        String mode;
        String map;

        public static N04287_b b(ClientboundLocationPacket clientboundLocationPacket) {
            N04287_b n04287_b = new N04287_b();
            n04287_b.server = clientboundLocationPacket.getServerName();
            clientboundLocationPacket.getServerType().ifPresent(serverType -> {
                n04287_b.gametype = serverType.name();
            });
            n04287_b.lobbyname = clientboundLocationPacket.getLobbyName().orElse(null);
            n04287_b.mode = clientboundLocationPacket.getMode().orElse(null);
            n04287_b.map = clientboundLocationPacket.getMap().orElse(null);
            return n04287_b;
        }

        public String getServer() {
            return this.server;
        }

        public String bEl() {
            return this.gametype;
        }

        public String bEm() {
            return this.lobbyname;
        }

        public String getMode() {
            return this.mode;
        }

        public String beM() {
            return this.map;
        }

        public int hashCode() {
            int n = this.server == null ? 0 : this.server.hashCode();
            int n2 = this.gametype == null ? 0 : this.gametype.hashCode();
            int n3 = this.lobbyname == null ? 0 : this.lobbyname.hashCode();
            int n4 = this.mode == null ? 0 : this.mode.hashCode();
            int n5 = this.map == null ? 0 : this.map.hashCode();
            return n ^ n2 ^ n3 ^ n4 ^ n5;
        }

        public boolean equals(Object object) {
            if (!(object instanceof N04287_b)) {
                return false;
            }
            N04287_b n04287_b = (N04287_b)object;
            return Objects.equals(this.server, n04287_b.server) && Objects.equals(this.gametype, n04287_b.gametype) && Objects.equals(this.lobbyname, n04287_b.lobbyname) && Objects.equals(this.mode, n04287_b.mode) && Objects.equals(this.map, n04287_b.map);
        }

        public String toString() {
            return "LocationData{server=" + this.server + ", gametype=" + this.gametype + ", lobbyname=" + this.lobbyname + ", mode=" + this.mode + ", map=" + this.map + '}';
        }
    }
}

