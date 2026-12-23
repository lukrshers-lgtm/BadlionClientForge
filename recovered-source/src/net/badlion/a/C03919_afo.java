/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.a;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02667_Zs;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03920_afp;
import net.badlion.a.C03923_afs;
import net.badlion.a.C03925_afu;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05223_fT;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;

public class C03919_afo
extends C02615_Yt {
    private static final Pattern bbg = Pattern.compile("Sending to server (?<lobbyName>([a-zA-Z0-9])+)(...|!)");
    private static final Pattern bbh = Pattern.compile("Request join for Hub (\\#[0-9]+ \\()?(mini|mega)[0-9]+[A-Z]\\)?(...|!)");
    private static final Pattern bbi = Pattern.compile("Sending you to (mini|mega)[0-9]+[A-Z](...|!)");
    private static final Pattern bbj = Pattern.compile(".*\u27a4 .*'(?<detectedName>[a-zA-Z0-9_]+)'.*");
    private static final Pattern bbk = Pattern.compile(".*:\\n.*\u00a7l(?<detectedName>[a-zA-Z0-9_]+)\u00a7r\\n.*");
    @C02746_aBQ
    public static final C03925_afu wordManager = new C03925_afu();
    @C02746_aBQ
    public static final C03923_afs skinManager = new C03923_afs();
    @C02746_aBQ
    public static final C03920_afp nickManager = new C03920_afp();
    @C02746_aBQ
    public MutableBoolean hideNames = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean hideOtherNames = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean hideOwnName = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean hideSkins = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean hideOtherSkins = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.12")
    public MutableBoolean hideNpcSkins = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean usePlayerSkinForAll = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean useRealSkinForSelf = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean hideLobbyID = new MutableBoolean(true);
    @C02746_aBQ
    public String prefix = "Player-";
    @C02746_aBQ
    public String suffix = "";
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    public String selfName = "";
    private transient C02667_Zs bbl;
    private transient String bbm = "";

    public C03919_afo() {
        super(C01883_LC.cW("Nick Hider"), C01883_LC.cW("Hide your nick and skins on Hypixel"), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(80, 80);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991239-NickHider-Mod");
        this.names.add("Hypixel");
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Created by Sk1er")).a(C02617_Yv.N03516_a.TWITTER, "https://twitter.com/Sk1er_").a(C02617_Yv.N03516_a.YOUTUBE, "https://www.youtube.com/channel/UCupmKYprhkHcb5DJyRgA3zw"));
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
        wordManager.init();
        nickManager.reset();
        this.fO(this.selfName);
    }

    @Override
    public void reset() {
        this.hideNames.setValue(true);
        this.hideSkins.setValue(false);
        this.hideOtherNames.setValue(true);
        this.hideOwnName.setValue(true);
        this.hideOtherSkins.setValue(true);
        this.hideNpcSkins.setValue(true);
        this.usePlayerSkinForAll.setValue(false);
        this.useRealSkinForSelf.setValue(true);
        this.hideLobbyID.setValue(true);
        this.prefix = "Player-";
        this.suffix = "";
        this.selfName = "";
        nickManager.reset();
        super.reset();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        nickManager.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02584_YO[] c02584_YOArray = new C02584_YO[3];
        C02584_YO[] c02584_YOArray2 = new C02584_YO[1];
        C02584_YO[] c02584_YOArray3 = new C02584_YO[3];
        c02584_YOArray3[0] = new C02657_Zi(C01883_LC.b("Hide Other Names", new Object[0]), this.hideOtherNames, mutableBoolean -> nickManager.reset());
        C02584_YO[] c02584_YOArray4 = new C02584_YO[1];
        this.bbl = new C02667_Zs(C01883_LC.b("Custom Name", new Object[0]), C01883_LC.b("Set a custom name for yourself. Will be ignored if empty.", new Object[0]), this.selfName, null).P(this::fO);
        c02584_YOArray4[0] = this.bbl;
        c02584_YOArray3[1] = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Hide Your Name", new Object[0]), C01883_LC.b("Hides your real name.", new Object[0]), this.hideOwnName, mutableBoolean -> {
            nickManager.reset();
            this.refreshSettingsPage();
        }), "nick_hider_names_hidenames_hideown", this::refreshSettingsPage).b(this.hideOwnName.isTrue(), c02584_YOArray4);
        c02584_YOArray3[2] = new C04238_alp(C01883_LC.b("Prefix And Suffix", new Object[0]), "nick_hider_names_presuffix", this::refreshSettingsPage).b(new C02667_Zs(C01883_LC.b("Prefix", new Object[0]), this.prefix, null).P(string -> this.k((String)string, false)), new C02667_Zs(C01883_LC.b("Suffix", new Object[0]), this.suffix, null).P(string -> this.k((String)string, true)));
        c02584_YOArray2[0] = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Hide Names", new Object[0]), this.hideNames, this.refreshSettingsPageCallback()), "nick_hider_names_hidenames", this::refreshSettingsPage).b(this.hideNames.isTrue(), c02584_YOArray3);
        c02584_YOArray[0] = new C04238_alp(C01883_LC.b("Name Hiding", new Object[0]), "nick_hider_names", this::refreshSettingsPage).b(c02584_YOArray2);
        c02584_YOArray[1] = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Hide Skins", new Object[0]), this.hideSkins, this.refreshSettingsPageCallback()), "nick_hider_hideskins", this::refreshSettingsPage).b(this.hideSkins.isTrue(), new C02657_Zi(C01883_LC.b("Hide NPC Skins", new Object[0]), this.hideNpcSkins), new C02657_Zi(C01883_LC.b("Use Own Skin For All", new Object[0]), this.usePlayerSkinForAll), new C02657_Zi(C01883_LC.b("Use Real Skin For Self", new Object[0]), C01883_LC.b("Only reveals your own skin.", new Object[0]), this.useRealSkinForSelf));
        c02584_YOArray[2] = new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Hide Hypixel Lobby ID", new Object[0]), this.hideLobbyID)});
        c02587_YR.a(c02584_YOArray);
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT) {
            nickManager.a(this);
        }
        if (event instanceof C05165_eO) {
            String string = ((C05165_eO)event).kE().ajp();
            if (this.hideLobbyID.booleanValue() && (bbg.matcher(string).matches() || bbi.matcher(string).matches() || bbh.matcher(string).matches())) {
                event.setCancelled(true);
            }
            if (string.startsWith("You are now nicked as ")) {
                event.setCancelled(true);
            }
        }
        super.onEvent(event);
    }

    public Pair<String, C02555_Xm> x(C02555_Xm c02555_Xm) {
        Pair<String, Object> pair = null;
        String string = c02555_Xm.ajp();
        String string2 = "";
        C02555_Xm c02555_Xm2 = null;
        Matcher matcher = bbj.matcher(string);
        if (!matcher.find() && !(matcher = bbk.matcher(string)).find()) {
            if (!this.bbm.isEmpty()) {
                string2 = this.bbm;
                this.bbm = "";
            } else {
                return pair;
            }
        }
        if (string2.isEmpty() && !(string2 = matcher.group("detectedName")).isEmpty()) {
            this.bbm = string2;
        }
        if (!string2.isEmpty()) {
            for (C02555_Xm c02555_Xm3 : c02555_Xm.ajs()) {
                if (!c02555_Xm3.ajp().contains(string2)) continue;
                c02555_Xm2 = c02555_Xm3;
                break;
            }
            pair = new Pair<String, Object>(string2, c02555_Xm2);
        }
        return pair;
    }

    private void k(String string, boolean bl) {
        if (string.equalsIgnoreCase(C05125_db.minecraft.UQ().getName())) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Nick Hider", new Object[0])).lN(C01883_LC.b("You cannot set your actual username as a suffix or prefix", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
            return;
        }
        if (string.length() > 8) {
            string = string.substring(0, 8);
        }
        if (bl) {
            this.suffix = string;
        } else {
            this.prefix = string;
        }
        nickManager.reset();
    }

    private void fO(String string) {
        if (string == null || string.trim().isEmpty()) {
            this.selfName = "";
            nickManager.reset();
            return;
        }
        if (string.length() > 16) {
            string = string.substring(0, 16);
        }
        String string2 = string;
        C05125_db.jp.l(() -> {
            Object object;
            HttpGet httpGet = new HttpGet("https://api.mojang.com/users/profiles/minecraft/" + string2);
            String string2 = null;
            try {
                object = C07072_x.bAt().execute((HttpUriRequest)httpGet);
                Throwable throwable = null;
                try {
                    C02374_UQ c02374_UQ;
                    if (object.getStatusLine().getStatusCode() == 200 && (c02374_UQ = C05125_db.minecraft.UQ()) != null && !c02374_UQ.getName().equals(string2)) {
                        string2 = C01883_LC.b("Cannot use existing username", new Object[0]);
                    }
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (object != null) {
                        if (throwable != null) {
                            try {
                                object.close();
                            }
                            catch (Throwable throwable3) {
                                throwable.addSuppressed(throwable3);
                            }
                        } else {
                            object.close();
                        }
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
                string2 = exception.getMessage();
            }
            object = string2;
            C05125_db.minecraft.q(() -> this.y((String)object, string2));
        });
    }

    public boolean y(C02555_Xm c02555_Xm) {
        return this.isEnabled() && this.hideLobbyID.isTrue() && c02555_Xm.ajp().contains("Server: ");
    }

    private /* synthetic */ void y(String string, String string2) {
        C01512_EC c01512_EC;
        if (string != null) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Nick Hider", new Object[0])).lN(C01883_LC.b("Failed to set custom name: {0}", string)).a(C03056_aHI.N04018_a.ERROR).byT());
            this.selfName = "";
        } else {
            this.selfName = string2;
        }
        if (this.bbl != null && (c01512_EC = this.bbl.aoX().get()) != null) {
            c01512_EC.cf(this.selfName);
        }
        nickManager.reset();
    }
}

