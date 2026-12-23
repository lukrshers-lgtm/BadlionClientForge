/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  io.netty.buffer.Unpooled
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.netty.buffer.Unpooled;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03609_aW;
import net.badlion.a.C04641_atU;
import net.badlion.a.C04643_atW;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.minecraft.client.Minecraft;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.server.S3FPacketCustomPayload;

public class C03608_aV
extends C04641_atU {
    @Override
    public void c(String string, boolean bl) {
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "UPDATE_MAP_BANNED");
            jsonObject.addProperty("map", string);
            jsonObject.addProperty("ban", Boolean.valueOf(!bl));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeUTF(jsonObject.toString());
            PacketBuffer packetBuffer = new PacketBuffer(Unpooled.copiedBuffer((byte[])byteArrayOutputStream.toByteArray()));
            C17PacketCustomPayload c17PacketCustomPayload = new C17PacketCustomPayload("GoMod", packetBuffer);
            if (C05125_db.minecraft.UQ() != null) {
                Minecraft.getMinecraft().thePlayer.sendQueue.addToSendQueue(c17PacketCustomPayload);
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    @Override
    public void b(String string, Object object) {
        block71: {
            if (!string.equals("GoMod")) {
                return;
            }
            S3FPacketCustomPayload s3FPacketCustomPayload = (S3FPacketCustomPayload)object;
            String string2 = s3FPacketCustomPayload.getBufferData().readStringFromBuffer(Short.MAX_VALUE);
            JsonObject jsonObject = new JsonParser().parse(string2).getAsJsonObject();
            String string3 = jsonObject.get("mode").getAsString();
            String string4 = jsonObject.get("action").getAsString();
            JsonObject jsonObject2 = jsonObject.has("data") ? jsonObject.get("data").getAsJsonObject() : null;
            block5 : switch (string3) {
                case "CWBW": {
                    switch (string4) {
                        case "STATE_UPDATE": {
                            String string5 = jsonObject2.get("state").getAsString();
                            if (string5.equals("INGAME")) {
                                Wrapper.getInstance().getActiveModProfile().getShowUsersRight().bhF().clear();
                                Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().bhF().clear();
                                Wrapper.getInstance().getActiveModProfile().getShowTimeIcon().setEnabled(true);
                                Wrapper.getInstance().getActiveModProfile().getShowUsersRight().setEnabled(true);
                                Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().setEnabled(true);
                                Wrapper.getInstance().getActiveModProfile().getChooseMap().setEnabled(false);
                                if (Wrapper.getInstance().getActiveModProfile().getCWModToggle().isEnabled()) {
                                    Wrapper.getInstance().getActiveModProfile().getScoreboard().setForceDisabled(true);
                                }
                            } else if (string5.equals("RESTARTING")) {
                                Wrapper.getInstance().getActiveModProfile().getChooseMap().disable();
                            }
                            if (string5.equals("PREGAME")) break block71;
                            this.state = string5;
                            if (!string5.equals("LOBBY")) break block71;
                            this.cfO = System.currentTimeMillis();
                            Wrapper.getInstance().getActiveModProfile().getShowUsersRight().setEnabled(true);
                            Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().setEnabled(true);
                            Wrapper.getInstance().getActiveModProfile().getChooseMap().bhx();
                            Wrapper.getInstance().getActiveModProfile().getChooseMap().a(this.cfK);
                            Wrapper.getInstance().getActiveModProfile().getChooseMap().setEnabled(true);
                            if (Wrapper.getInstance().getActiveModProfile().getCWModToggle().isEnabled()) {
                                Wrapper.getInstance().getActiveModProfile().getScoreboard().setForceDisabled(true);
                                break;
                            }
                            break block71;
                        }
                        case "DESTROY_BED": {
                            String string6;
                            String string7 = jsonObject2.get("team").getAsString();
                            C04641_atU.N05900_b n05900_b = this.kG(string7);
                            if (n05900_b == null) {
                                System.out.println("Invalid teamname: " + string7);
                                break;
                            }
                            if (string7.equalsIgnoreCase("RED")) {
                                Wrapper.getInstance().getActiveModProfile().getShowTimeIcon().gz(false);
                            } else {
                                Wrapper.getInstance().getActiveModProfile().getShowTimeIcon().gy(false);
                            }
                            n05900_b.gx(false);
                            UUID uUID = null;
                            if (jsonObject2.has("destroyer") && !(string6 = jsonObject2.get("destroyer").getAsString()).equals("null")) {
                                uUID = UUID.fromString(string6);
                            }
                            string6 = uUID == null ? null : this.D(uUID);
                            C04641_atU.N05903_e.a(new C04641_atU.N05903_e(C04641_atU.N05902_d.BED_DESTROYED, (C04641_atU.N05899_a)((Object)string6), n05900_b, null));
                            break;
                        }
                        case "PLAYER_KILLED": {
                            UUID uUID = UUID.fromString(jsonObject2.get("player").getAsString());
                            boolean bl = jsonObject2.get("respawn").getAsBoolean();
                            C04641_atU.N05899_a n05899_a = this.D(uUID);
                            if (n05899_a != null) {
                                String string8;
                                if (!bl) {
                                    n05899_a.gw(false);
                                }
                                UUID uUID2 = null;
                                if (jsonObject2.has("killer") && !(string8 = jsonObject2.get("killer").getAsString()).equals("null")) {
                                    uUID2 = UUID.fromString(string8);
                                }
                                string8 = null;
                                C04641_atU.N05899_a n05899_a2 = this.D(uUID2);
                                if (n05899_a2 != null) {
                                    string8 = n05899_a2.bhk().bht().name();
                                }
                                C04641_atU.N05903_e.a(new C04641_atU.N05903_e(C04641_atU.N05902_d.PLAYER_KILLED, n05899_a, n05899_a2, string8));
                                break;
                            }
                            System.out.println("CWPlayer not found: " + uUID.toString());
                            break;
                        }
                        case "REJOIN": {
                            UUID uUID = UUID.fromString(jsonObject2.get("player").getAsString());
                            C04641_atU.N05899_a n05899_a = this.D(uUID);
                            if (n05899_a != null) {
                                n05899_a.gw(true);
                                break;
                            }
                            System.out.println("CWPlayer not found: " + uUID.toString());
                            break;
                        }
                        case "SYNC_TIMER": {
                            int n = jsonObject2.get("time").getAsInt();
                            this.hc(n);
                            break;
                        }
                        case "INFO": {
                            boolean bl = jsonObject2.get("fun").getAsBoolean();
                            String string9 = jsonObject2.get("map").getAsString();
                            boolean bl2 = jsonObject2.get("queued").getAsBoolean();
                            this.state = bl ? "FUNCLANWAR" : "CLANWAR";
                            this.cfL = bl2;
                            this.cfK = Wrapper.getInstance().getActiveModProfile().getChooseMap().kL(string9);
                            if (this.cfK == null) {
                                this.cfK = new C04643_atW.N05908_b(string9, "Unknown");
                                break;
                            }
                            break block71;
                        }
                        case "FILL_TEAM": {
                            Object object2;
                            Object object3;
                            String string10 = jsonObject2.get("team").getAsString();
                            C04641_atU.N05900_b n05900_b = this.kG(string10);
                            if (n05900_b == null) {
                                System.out.println("Invalid team name: " + string10);
                                return;
                            }
                            boolean bl = jsonObject2.get("bed_alive").getAsBoolean();
                            n05900_b.gx(bl);
                            if (jsonObject2.has("clan-name") && jsonObject2.has("clan-tag")) {
                                object3 = jsonObject2.get("clan-name").getAsString();
                                object2 = jsonObject2.get("clan-tag").getAsString();
                                if (string10.equalsIgnoreCase("RED")) {
                                    Wrapper.getInstance().getActiveModProfile().getShowUsersRight().kO((String)object3);
                                    Wrapper.getInstance().getActiveModProfile().getShowUsersRight().kJ((String)object2);
                                } else {
                                    Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().kO((String)object3);
                                    Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().kJ((String)object2);
                                }
                                n05900_b.Y((String)object3, (String)object2);
                            }
                            object3 = new ArrayList();
                            object2 = jsonObject2.get("members").getAsJsonArray();
                            for (Object object4 : object2) {
                                JsonObject jsonObject3 = object4.getAsJsonObject();
                                boolean bl3 = jsonObject3.get("unknown").getAsBoolean();
                                if (bl3) {
                                    C04641_atU.N05899_a n05899_a = new C04641_atU.N05899_a(n05900_b, "Unknown", null);
                                    object3.add(n05899_a);
                                    continue;
                                }
                                if (!jsonObject3.has("name") || !jsonObject3.has("uuid")) continue;
                                String string5 = jsonObject3.get("name").getAsString();
                                UUID uUID = UUID.fromString(jsonObject3.get("uuid").getAsString());
                                boolean bl2 = jsonObject3.get("alive").getAsBoolean();
                                C04641_atU.N05899_a n05899_a = new C04641_atU.N05899_a(n05900_b, string5, uUID);
                                n05899_a.gw(bl2);
                                if (jsonObject3.has("clan-name") && jsonObject3.has("clan-tag")) {
                                    String string6 = jsonObject3.get("clan-name").getAsString();
                                    String string7 = jsonObject3.get("clan-tag").getAsString();
                                    n05899_a.Y(string6, string7);
                                }
                                object3.add(n05899_a);
                            }
                            n05900_b.aC((List<C04641_atU.N05899_a>)object3);
                            Iterator iterator = object3.iterator();
                            while (iterator.hasNext()) {
                                boolean bl5;
                                Object object4;
                                object4 = (C04641_atU.N05899_a)iterator.next();
                                if (string10.equalsIgnoreCase("RED")) {
                                    bl5 = false;
                                    for (C04641_atU.N05899_a n05899_a : Wrapper.getInstance().getActiveModProfile().getShowUsersRight().bhF()) {
                                        if (n05899_a == null || object4 == null || n05899_a.aLy() == null || ((C04641_atU.N05899_a)object4).aLy() == null || !n05899_a.aLy().equals(((C04641_atU.N05899_a)object4).aLy())) continue;
                                        bl5 = true;
                                        break;
                                    }
                                    if (bl5) continue;
                                    Wrapper.getInstance().getActiveModProfile().getShowUsersRight().bhF().add((C04641_atU.N05899_a)object4);
                                    continue;
                                }
                                bl5 = false;
                                for (C04641_atU.N05899_a n05899_a : Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().bhF()) {
                                    if (n05899_a == null || object4 == null || n05899_a.aLy() == null || ((C04641_atU.N05899_a)object4).aLy() == null || !n05899_a.aLy().equals(((C04641_atU.N05899_a)object4).aLy())) continue;
                                    bl5 = true;
                                    break;
                                }
                                if (bl5) continue;
                                Wrapper.getInstance().getActiveModProfile().getShowUsersLeft().bhF().add((C04641_atU.N05899_a)object4);
                            }
                            break block5;
                        }
                    }
                    break;
                }
                case "CWLOBBY": {
                    switch (string4) {
                        case "OPEN_MAP_SELECTION": {
                            String string13 = jsonObject2.get("mode").getAsString();
                            String string14 = jsonObject2.get("window_title").getAsString();
                            if (string13.equalsIgnoreCase("bedwars")) {
                                JsonArray jsonArray = jsonObject2.get("maps").getAsJsonArray();
                                Wrapper.getInstance().getActiveModProfile().getChooseMap().bhx();
                                Wrapper.getInstance().getActiveModProfile().getChooseMap().setEnabled(true);
                                for (JsonElement jsonElement : jsonArray) {
                                    JsonObject jsonObject4 = jsonElement.getAsJsonObject();
                                    String string15 = jsonObject4.get("name").getAsString();
                                    String string16 = jsonObject4.get("size").getAsString();
                                    Wrapper.getInstance().getActiveModProfile().getChooseMap().a(new C04643_atW.N05908_b(string15, string16));
                                }
                            }
                            this.bhb();
                            this.kH(string14);
                            Minecraft.getMinecraft().addScheduledTask(new C03609_aW(this));
                            break;
                        }
                        case "CLOSE_MAP_SELECTION": {
                            Wrapper.getInstance().getActiveModProfile().getChooseMap().setEnabled(false);
                            C05125_db.minecraft.k((C02508_Ws)null);
                        }
                    }
                    break;
                }
                case "GENERAL": {
                    switch (string4) {
                        case "JOIN_SERVER": {
                            this.state = "NONE";
                        }
                    }
                }
            }
        }
    }
}

