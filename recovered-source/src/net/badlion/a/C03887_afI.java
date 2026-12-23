/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.http.Header
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03888_afJ;
import net.badlion.a.C03889_afK;
import net.badlion.a.C03890_afL;
import net.badlion.a.C03891_afM;
import net.badlion.a.C03892_afN;
import net.badlion.a.C03894_afP;
import net.badlion.a.C03895_afQ;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05684_oD;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06911_X;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03887_afI
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C03887_afI.class);
    private static final String bbU = "blc/quickplay/quickplay.json";
    private static final Comparator<C03890_afL> bbV = new C03888_afJ();
    private transient boolean bbW;
    private transient String bbX = "";
    private transient C03255_aKw.N04287_b bbY;
    @C02746_aBQ
    private C02565_Xw.N03455_a openMenuKeybind = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private C05295_gm openMenuKeybinding = new C05295_gm();
    @C02746_aBQ
    private ArrayList<C03890_afL> quickPlayGames = new ArrayList();
    @C02746_aBQ
    private final MutableBoolean lobbyCommands = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble partyModSpinnerTime = new MutableDouble(5.0);
    @C02746_aBQ
    private final C03892_afN quickPlayLobbyHud = new C03892_afN();
    @C02746_aBQ
    private final MutableBoolean lobbyInstanceHud = new MutableBoolean(false);
    @C02746_aBQ
    private final C02797_aCO lobbyInstanceHudTextColor = new C02797_aCO(-1);
    private transient boolean bbZ;

    public C03887_afI() {
        super(C01883_LC.cW("Quickplay"), C01883_LC.cW("Join Hypixel Minigames Quickly"), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(886, 886);
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Created by bugfroggy")).a(C02617_Yv.N03516_a.TWITTER, "https://twitter.com/bugfroggy"));
        this.names.addAll(Arrays.asList("Minigames", "Hypixel"));
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.openMenuKeybinding.b(this.openMenuKeybind);
            this.migratedKeys = true;
        }
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Quickplay", new Object[0]), C01883_LC.b("Open Menu", new Object[0]), this.openMenuKeybinding, new C03889_afK(this)));
        if (this.quickPlayGames.isEmpty()) {
            this.bbZ = true;
        }
        c02614_Ys.anB();
        C05125_db.jp.l(() -> {
            this.axQ();
            try {
                this.a(c02614_Ys);
            }
            finally {
                c02614_Ys.anC();
            }
        });
    }

    public void a(C02614_Ys c02614_Ys) {
        if (this.bbZ) {
            Collections.sort(this.quickPlayGames, bbV);
        }
        for (C03890_afL c03890_afL : this.quickPlayGames) {
            for (C03891_afM c03891_afM : c03890_afL.axZ().values()) {
                c02614_Ys.a(new C05296_gn(C01883_LC.b("Quickplay", new Object[0]), c03891_afM.aye() + " - " + c03891_afM.getName(), c03891_afM.ayf(), (Function<Boolean, Boolean>)((Function)bl -> {
                    if (bl.booleanValue() && this.isEnabled() && C05125_db.minecraft.UQ() != null && C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB()) {
                        String string = c03891_afM.ayd();
                        if (string == null) {
                            return false;
                        }
                        for (C06911_X.N08475_a n08475_a : C05125_db.getInstance().fs().getAll()) {
                            if (n08475_a == null || n08475_a.getCommand() == null || !n08475_a.getCommand().equals(string) && (!string.contains("quickplaylobby") || !n08475_a.getCommand().contains("swaplobby"))) continue;
                            return true;
                        }
                        this.bbW = true;
                        C05125_db.getInstance().fs().push(string);
                        return true;
                    }
                    return false;
                }), false));
            }
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.COLOR);
        c02587_YR.a(new C02665_Zq(C01883_LC.b("Open Menu", new Object[0]), this.openMenuKeybinding), new C02657_Zi(C01883_LC.b("Lobby Name HUD", new Object[0]), this.lobbyCommands), new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.quickPlayLobbyHud.getGraphicModeSettings().jm()), new C02657_Zi(C01883_LC.b("Improved Lobby Commands", new Object[0]), this.lobbyCommands), new C02661_Zm(C01883_LC.b("Party Mode Spinner Duration", new Object[0]), this.partyModSpinnerTime, 0.0f, 10.0f, 0.1f));
        c02587_YR2.a(new C02659_Zk(C01883_LC.b("Lobby HUD Text", new Object[0]), this.lobbyInstanceHudTextColor), new C02659_Zk(C01883_LC.b("Lobby HUD Background", new Object[0]), this.quickPlayLobbyHud.getGraphicModeSettings().jg()), new C02668_Zt(C01883_LC.b("Lobby HUD Border", new Object[0]), this.quickPlayLobbyHud.getGraphicModeSettings().jh()));
        return c02585_YP.r(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.axT();
    }

    @Override
    public void reset() {
        this.openMenuKeybinding.reset();
        this.partyModSpinnerTime.setValue(5.0);
        this.lobbyCommands.setValue(false);
        this.lobbyInstanceHud.setValue(false);
        this.lobbyInstanceHudTextColor.setColor(-1);
        this.quickPlayLobbyHud.reset();
        for (C03890_afL c03890_afL : this.quickPlayGames) {
            for (C03891_afM c03891_afM : c03890_afL.axZ().values()) {
                c03891_afM.ayf().reset();
            }
        }
        Collections.sort(this.quickPlayGames, bbV);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        if (this.isEnabled() && event instanceof C05206_fC && c03255_aKw.atB()) {
            C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
            if (!Objects.equals(this.bbY, n04287_b)) {
                this.bbY = n04287_b;
                if (!this.bbX.isEmpty()) {
                    C05125_db.getInstance().fs().push(this.bbX);
                    this.bbX = "";
                }
            }
            this.lobbyInstanceHudTextColor.awr();
        }
        if (event instanceof C05212_fI) {
            C05125_db.getInstance().fs().clear();
        }
    }

    public List<C03890_afL> axN() {
        return this.quickPlayGames;
    }

    public void a(ArrayList<C03890_afL> arrayList) {
        this.quickPlayGames = arrayList;
    }

    public boolean axO() {
        return this.bbW;
    }

    public void eQ(boolean bl) {
        this.bbW = bl;
    }

    public void fW(String string) {
        this.bbX = string;
    }

    public void axP() {
        ArrayList<C03891_afM> arrayList = new ArrayList<C03891_afM>();
        for (C03890_afL c03890_afL : C05125_db.getInstance().getWrapper().getActiveModProfile().getQuickPlay().axN()) {
            if (c03890_afL.getName().equalsIgnoreCase("Main Lobby") || c03890_afL.getName().equalsIgnoreCase("Housing") || c03890_afL.getName().equalsIgnoreCase("Skyblock")) continue;
            for (C03891_afM c03891_afM : c03890_afL.axZ().values()) {
                if (c03891_afM.getName().toLowerCase(Locale.ROOT).contains("go to lobby") || c03891_afM.ayc().isFalse()) continue;
                arrayList.add(c03891_afM);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C05125_db.getInstance().fI().zW();
        C05125_db.getInstance().fI().f(new C05684_oD(arrayList));
    }

    private void axQ() {
        Throwable throwable;
        InputStream inputStream;
        JsonObject jsonObject = this.axU();
        if (jsonObject == null) {
            inputStream = C07072_x.getResourceAsStream(bbU);
            if (inputStream != null) {
                try {
                    throwable = null;
                    try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                        jsonObject = (JsonObject)C05125_db.iR.fromJson((Reader)bufferedReader, JsonObject.class);
                    }
                    catch (Throwable throwable2) {
                        throwable = throwable2;
                        throw throwable2;
                    }
                }
                catch (Exception exception) {
                    LOGGER.error("An error occured while trying to load the Quickplay games! " + exception.getMessage());
                    LOGGER.catching((Throwable)exception);
                }
            } else {
                LOGGER.error("Unable to load load the Quickplay games file!");
            }
        }
        this.axR();
        if (jsonObject == null) {
            return;
        }
        inputStream = jsonObject.get("games").getAsJsonArray();
        for (int i = 0; i < inputStream.size(); ++i) {
            throwable = inputStream.get(i).getAsJsonObject();
            String string = throwable.get("id").getAsString();
            String string2 = throwable.has("image") ? throwable.get("image").getAsString() : null;
            String string3 = throwable.get("name").getAsString();
            if (string3.toLowerCase(Locale.ROOT).contains("party mode")) continue;
            C03890_afL c03890_afL = this.fX(string3);
            LinkedHashMap<String, C03891_afM> linkedHashMap = new LinkedHashMap<String, C03891_afM>();
            JsonArray jsonArray = throwable.get("modes").getAsJsonArray();
            for (int j = 0; j < jsonArray.size(); ++j) {
                JsonObject jsonObject2 = jsonArray.get(j).getAsJsonObject();
                String string4 = jsonObject2.get("name").getAsString();
                String string5 = jsonObject2.get("command").getAsString();
                if (c03890_afL != null) {
                    if (c03890_afL.axZ().containsKey(string4)) continue;
                    c03890_afL.axZ().put(string4, new C03891_afM(string3, string4, string5));
                    continue;
                }
                linkedHashMap.put(string4, new C03891_afM(string3, string4, string5));
            }
            if (c03890_afL == null) {
                this.quickPlayGames.add(new C03890_afL(string3, linkedHashMap, string, string2));
                continue;
            }
            if (string2 == null || string2.equals(c03890_afL.yQ())) continue;
            c03890_afL.fY(string2);
        }
        this.axS();
    }

    private void axR() {
        Iterator<C03890_afL> iterator = this.axN().iterator();
        while (iterator.hasNext()) {
            C03890_afL c03890_afL = iterator.next();
            if (c03890_afL == null) {
                iterator.remove();
                continue;
            }
            for (C03891_afM c03891_afM : c03890_afL.axZ().values()) {
                if (c03891_afM.ayc() != null || c03891_afM.aye() != null || c03891_afM.ayd() != null) continue;
                this.quickPlayGames.clear();
                return;
            }
        }
    }

    private void axS() {
        for (C03890_afL c03890_afL : this.quickPlayGames) {
            Iterator<Map.Entry<String, C03891_afM>> iterator = c03890_afL.axZ().entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<String, C03891_afM> entry = iterator.next();
                String string = entry.getKey();
                if (!string.contains("\u00a7")) continue;
                iterator.remove();
                LOGGER.info("Removed invalid Quickplay gamemode with name " + string + "!");
            }
        }
    }

    private C03890_afL fX(String string) {
        for (C03890_afL c03890_afL : this.quickPlayGames) {
            if (!c03890_afL.getName().equalsIgnoreCase(string)) continue;
            return c03890_afL;
        }
        return null;
    }

    private void axT() {
        C05125_db.minecraft.Vm().a(new C03895_afQ("l"));
        C05125_db.minecraft.Vm().a(new C03895_afQ("lobby"));
        C05125_db.minecraft.Vm().a(new C03895_afQ("spawn"));
        C05125_db.minecraft.Vm().a(new C03895_afQ("main"));
        C05125_db.minecraft.Vm().a(new C03895_afQ("quickplaylobby", "leave"));
        C05125_db.minecraft.Vm().a(new C03894_afP());
    }

    /*
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    private JsonObject axU() {
        block30: {
            HttpGet httpGet = new HttpGet("https://assets.badlion.net/mods/quickplay.json");
            try {
                Throwable throwable = null;
                try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)httpGet);){
                    HttpEntity httpEntity = closeableHttpResponse.getEntity();
                    Header header = httpEntity.getContentType();
                    if (header != null) {
                        try (BufferedReader bufferedReader = C07072_x.j(httpEntity.getContent());){
                            JsonObject jsonObject = (JsonObject)C05125_db.iR.fromJson((Reader)bufferedReader, JsonObject.class);
                            return jsonObject;
                        }
                    }
                    break block30;
                    {
                        catch (Throwable throwable2) {
                            throwable = throwable2;
                            throw throwable2;
                        }
                        catch (Throwable throwable3) {
                            throw throwable3;
                        }
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return null;
    }

    public void M(List<C02613_Yr> list) {
        list.add(this.quickPlayLobbyHud);
    }

    public MutableBoolean axV() {
        return this.lobbyCommands;
    }

    public MutableDouble axW() {
        return this.partyModSpinnerTime;
    }

    public MutableBoolean axX() {
        return this.lobbyInstanceHud;
    }

    public C02797_aCO axY() {
        return this.lobbyInstanceHudTextColor;
    }
}

