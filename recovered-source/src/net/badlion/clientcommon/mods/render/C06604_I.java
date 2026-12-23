/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Sets
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import com.google.common.collect.Sets;
import java.awt.image.BufferedImage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01524_EO;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02487_WX;
import net.badlion.a.C02488_WY;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02563_Xu;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02644_ZV;
import net.badlion.a.C02645_ZW;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02658_Zj;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03079_aHf;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05166_eP;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05230_fa;
import net.badlion.a.C05232_fc;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06605_J;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06944_ad;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07036_ck;
import net.badlion.clientcommon.util.C07038_cm;
import net.badlion.clientcommon.util.C07064_p;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;

public class C06604_I
extends C02615_Yt {
    private static final long cal = 1000L;
    private static final Pattern cam = Pattern.compile("^(.)\\1\\1\\1\\1\\1+");
    public static boolean can = false;
    @C02746_aBQ
    private final C02797_aCO chatBackgroundColor = new C02797_aCO(0x7F000000);
    @C02746_aBQ
    @Deprecated
    private final C06966_az textBackgroundShadow = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az timeStamp24h = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az timeStampBold = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az antiSpam = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    private final MutableDouble maxMessagesForSorSpam = new MutableDouble(4.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    private final C06966_az ignoreClickableMessagesForSpawn = new C06966_az(true);
    @C02746_aBQ
    @Deprecated
    private final N08123_e timeStampColor = N08123_e.WHITE;
    @C02746_aBQ
    private final C06966_az infiniteHistory = new C06966_az(false);
    @C02746_aBQ
    private final MutableDouble historyLength = new MutableDouble(100.0);
    @C02746_aBQ
    private final C06966_az emphasizeUsername = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az boldEffect = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az underlineEffect = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az italicsEffect = new C06966_az(false);
    @C02746_aBQ
    @Deprecated
    private final N08123_e usernameColor = N08123_e.WHITE;
    @C02746_aBQ
    private final C06966_az soundEffect = new C06966_az(false);
    @C02746_aBQ
    private final C02565_Xw.N03455_a toggleChatKey = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private final C02565_Xw.N03455_a copyCoordsKey = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private final C05295_gm toggleChatKeybind = new C05295_gm();
    @C02746_aBQ
    private final C05295_gm copyCoordsKeybind = new C05295_gm();
    @C02746_aBQ
    @C02754_aBY(bpX="3.11")
    private final C05295_gm copyMessageKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_MOUSE_MIDDLE, false, false, true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    private final MutableBoolean moveChatRightAboveHearts = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    private final C06966_az smoothChat = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    private final MutableDouble smoothChatSpeed = new MutableDouble(0.25);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6")
    private final C06966_az noCloseMyChat = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.12")
    private final C06966_az vanillaFont = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    private final C06966_az hypixelTabComplete = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    private final List<N08122_d> commandAliases = new ArrayList<N08122_d>();
    @C02746_aBQ
    private N08124_f timeStampType = N08124_f.NONE;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    @C02644_ZV(apc=8, apd=C02645_ZW.MCCOLOR_TO_ENUMCHAT, ape={"usernameColor"})
    private C02489_WZ usernameColorMC = C02489_WZ.WHITE;
    @C02746_aBQ
    @C02644_ZV(apc=8, apd=C02645_ZW.MCCOLOR_TO_ENUMCHAT, ape={"timeStampColor"})
    private C02489_WZ timeStampColorMC = C02489_WZ.WHITE;
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    private final MutableBoolean imagePreview = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    private final MutableBoolean imagePreviewFullscreenAnimation = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    private final MutableBoolean hypixelLongerChatLength = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    private final MutableBoolean singleplayerLongerChatLength = new MutableBoolean(true);
    private transient String username;
    private transient SimpleDateFormat timestampFormat;
    private transient boolean cao;
    private transient String cap;
    private transient long caq;
    private transient String car;
    private final transient String[] cas = new String[]{"https://i.imgur.com/", "https://i.badlion.net/", "https://cdn.discordapp.com/"};
    private final transient HashMap<String, N08119_a> cat = new HashMap();
    private transient int adj = 0;

    public C06604_I() {
        super(C01883_LC.cW("Chat"), C01883_LC.cW("Customize your vanilla chat interface"), true, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(92, 82);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931560-Chat-Mod");
        this.forceAddMod = true;
    }

    /*
     * WARNING - void declaration
     */
    public boolean b(List<String> list, int n, int n2) {
        void var6_9;
        if (!this.isEnabled() || this.imagePreview.isFalse()) {
            return false;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String object2 : list) {
            stringBuilder.append(C02489_WZ.getTextWithoutFormattingCodes(object2).trim());
        }
        Object object3 = stringBuilder.toString();
        if (!((String)object3).startsWith("https://")) {
            return false;
        }
        if (((String)object3).startsWith("https://imgur.com/")) {
            object3 = ((String)object3).replace("https://imgur.com/", "https://i.imgur.com/") + ".png";
        }
        if (!(((String)object3).endsWith(".png") || ((String)object3).endsWith(".jpeg") || ((String)object3).endsWith(".jpg"))) {
            return false;
        }
        if (!this.ku((String)object3)) {
            return false;
        }
        if (this.cat.containsKey(object3)) {
            N08119_a n08119_a = this.cat.get(object3);
        } else {
            N08119_a n08119_a = new N08119_a((String)object3);
            n08119_a.load();
            this.cat.put((String)object3, n08119_a);
        }
        var6_9.bB(n, n2);
        return true;
    }

    private boolean ku(String string) {
        for (String string2 : this.cas) {
            if (!string.startsWith(string2)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.CHAT_SENT);
        this.registerEvent(C06391_a.GUI_CLICK_MOUSE);
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.GUI_KEY_PRESS);
        if (this.timeStampType != N08124_f.NONE) {
            this.pN();
        }
        this.copyMessageKeybind.a(C02565_Xw.N03455_a.KEY_MOUSE_MIDDLE, false, false, true);
        this.username = C05125_db.minecraft.lT().getUsername();
        this.chatBackgroundColor.init();
        super.init();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        c02587_YR.a(new C02657_Zi(C01883_LC.b("24 Hour", new Object[0]), this.timeStamp24h), new C02657_Zi(C01883_LC.b("Bold", new Object[0]), this.timeStampBold), new C02657_Zi(C01883_LC.b("Anti-Spam", new Object[0]), C01883_LC.b("Hide duplicate messages, and add an indicator next to them showing how many times they appeared.", new Object[0]), this.antiSpam, this.refreshSettingsPageCallback()));
        if (this.antiSpam.isTrue()) {
            c02587_YR.a(new C02661_Zm(C01883_LC.b("Anti-Spam - Max Messages Between", new Object[0]), C01883_LC.b("Only hide duplicate messages if they have been sent again within an x amount of other messages.", new Object[0]), this.maxMessagesForSorSpam, 0.0f, 10.0f, 1.0f), new C02657_Zi(C01883_LC.b("Anti-Spam - Ignore Clickable Messages", new Object[0]), C01883_LC.b("Only hide duplicate messages if they do not contain clickable functions.", new Object[0]), this.ignoreClickableMessagesForSpawn));
        }
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Infinite History", new Object[0]), this.infiniteHistory), new C02654_Zf<N08124_f>(C01883_LC.b("Time Format", new Object[0]), this.timeStampType, N08124_f.values(), n08124_f -> {
            this.timeStampType = n08124_f;
            this.pN();
        }, n08124_f -> {
            if (n08124_f != N08124_f.NONE) {
                return n08124_f.getPreview(this.timeStamp24h.booleanValue());
            }
            return C01883_LC.b("None", new Object[0]);
        }), new C02661_Zm(C01883_LC.b("History Length", new Object[0]), this.historyLength, 10.0f, 500.0f, 5.0f));
        c02585_YP.a(C02580_YK.COLOR).a(new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.chatBackgroundColor).aoL(), new C02658_Zj(C01883_LC.b("Time", new Object[0]), this.timeStampColorMC, c02489_WZ -> {
            this.timeStampColorMC = c02489_WZ;
        }));
        c02585_YP.fg(C01883_LC.b("Highlight", new Object[0])).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Highlight Username In Chat", new Object[0]), this.emphasizeUsername, mutableBoolean -> this.refreshSettingsPage())});
        if (this.emphasizeUsername.booleanValue()) {
            c02585_YP.fg(C01883_LC.b("Highlight", new Object[0])).a(new C02657_Zi(C01883_LC.b("Username Bold Effect", new Object[0]), this.boldEffect), new C02657_Zi(C01883_LC.b("Username Underline Effect", new Object[0]), this.underlineEffect), new C02657_Zi(C01883_LC.b("Username Italic Effect", new Object[0]), this.italicsEffect), new C02657_Zi(C01883_LC.b("Username Notification Sound", new Object[0]), this.soundEffect), new C02658_Zj(C01883_LC.b("Username Color", new Object[0]), this.usernameColorMC, c02489_WZ -> {
                this.usernameColorMC = c02489_WZ;
            }));
        }
        C02587_YR c02587_YR2 = c02585_YP.fg(C01883_LC.b("Image Preview", new Object[0]));
        c02587_YR2.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Preview Hovered Images", new Object[0]), this.imagePreview, mutableBoolean -> this.refreshSettingsPage()));
        if (this.imagePreview.isTrue()) {
            c02587_YR2.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Animate Fullscreen (shift)", new Object[0]), this.imagePreviewFullscreenAnimation));
        }
        c02585_YP.a(C02580_YK.ADVANCED).a(new C02657_Zi(C01883_LC.b("Tab Complete Party & Guild Members", new Object[0]), C01883_LC.b("Allows you to tab complete players in your Hypixel party and guild", new Object[0]), this.hypixelTabComplete), new C02657_Zi(C01883_LC.b("Force Vanilla Font", new Object[0]), this.vanillaFont), C05125_db.getInstance().fr().is1_8() ? new C02657_Zi(C01883_LC.b("Move Chat Above Hearts", new Object[0]), this.moveChatRightAboveHearts) : null, new C02657_Zi(C01883_LC.b("No Close My Chat", new Object[0]), this.noCloseMyChat), new C02657_Zi(C01883_LC.b("Smooth Chat", new Object[0]), this.smoothChat), new C02661_Zm(C01883_LC.b("Smooth Chat Speed", new Object[0]), this.smoothChatSpeed, 0.05f, 1.0f, 0.05f), new C02665_Zq(C01883_LC.b("Toggle Chat", new Object[0]), this.toggleChatKeybind), new C02665_Zq(C01883_LC.b("Copy Coordinates", new Object[0]), this.copyCoordsKeybind), new C02665_Zq(C01883_LC.b("Copy Hovered Chat Message", new Object[0]), this.copyMessageKeybind), new C02657_Zi(C01883_LC.b("1.11 Chat length on 1.8.9 (Hypixel only)", new Object[0]), this.hypixelLongerChatLength), new C02657_Zi(C01883_LC.b("Super long chat length (SinglePlayer only)", new Object[0]), this.singleplayerLongerChatLength));
        c02585_YP.fg(C01883_LC.b("Command Aliases", new Object[0])).a(C01883_LC.b("New Alias", new Object[0]), C01883_LC.b("Allows you to remap commands, for example alias /h -> command /hub,{0}when you type /h in chat, the actual command that gets sent to the server is /hub.", "\n"), () -> {
            N08122_d n08122_d = new N08122_d(null);
            n08122_d.setEnabled(true);
            this.commandAliases.add(n08122_d);
            this.refreshSettingsPage();
        }, true).K(new C01565_FC(this, f3, this.commandAliases, c03080_aHg -> {
            if (c03080_aHg instanceof N08122_d) {
                this.commandAliases.remove(c03080_aHg);
            }
        }, (c03080_aHg, f2) -> {
            ArrayList arrayList = new ArrayList();
            if (!(c03080_aHg instanceof N08122_d)) {
                return arrayList;
            }
            N08122_d n08122_d = (N08122_d)c03080_aHg;
            arrayList.add(((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Alias", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).c(C01524_EO.aff)).z(string -> {
                if ((string = string.trim()).replaceAll("/+", "").trim().isEmpty()) {
                    return;
                }
                n08122_d.alias = string;
            })).A(string -> this.refreshSettingsPage())).ck(n08122_d.getAlias())}));
            arrayList.add(((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Command", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).c(C01524_EO.aff)).z(string -> {
                if ((string = string.trim()).replaceAll("/+", "").trim().isEmpty()) {
                    return;
                }
                n08122_d.command = string;
            })).A(string -> this.refreshSettingsPage())).ck(n08122_d.getCommand())}));
            arrayList.add(((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Case Sensitive", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01341_Ar((Function<Boolean, Boolean>)((Function)bl -> {
                n08122_d.caseSensitive = bl;
                this.refreshSettingsPage();
                return bl;
            }), n08122_d.caseSensitive).bT("mod-list-options-option-sub-checkbox")}));
            return arrayList;
        }));
        return c02585_YP.r(this);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.toggleChatKeybind.b(this.toggleChatKey);
            this.copyCoordsKeybind.b(this.copyCoordsKey);
            this.migratedKeys = true;
        }
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Chat", new Object[0]), C01883_LC.b("Copy Coordinates", new Object[0]), this.copyCoordsKeybind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && C05125_db.minecraft.UT() == null) {
                this.bdC();
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("Chat", new Object[0]), C01883_LC.b("Copy Hovered Chat Message", new Object[0]), this.copyMessageKeybind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue()) {
                this.bdD();
                return true;
            }
            return false;
        }), true, true), new C05296_gn(C01883_LC.b("Chat", new Object[0]), C01883_LC.b("Toggle Chat", new Object[0]), this.toggleChatKeybind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && C05125_db.minecraft.UT() == null) {
                this.bdB();
                return true;
            }
            return false;
        })));
    }

    @Override
    public void onEvent(Event event) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        Object object;
        int n;
        if (!C05125_db.minecraft.UU().afu().afz()) {
            this.car = null;
        }
        if (this.isChanged()) {
            this.pN();
            C05125_db.minecraft.UU().afu().afy();
            this.setChanged(false);
        }
        if (event instanceof C05230_fa && !C05125_db.getInstance().fr().is1_14AndUp() && this.copyMessageKeybind.a(n = ((C05230_fa)(object = (C05230_fa)event)).kM() - 100, bl3 = C06930_aP.bBF(), bl2 = C06930_aP.bBI(), bl = C06930_aP.bBG())) {
            this.bdD();
        }
        if (event instanceof C05232_fc) {
            boolean bl4 = C06930_aP.bBF();
            n = C06930_aP.bBI();
            bl3 = C06930_aP.bBG();
            if (this.copyMessageKeybind.a(((C05232_fc)event).kO(), bl4, n != 0, bl3)) {
                this.bdD();
            }
        }
        if (event instanceof C05165_eO && this.antiSpam.isTrue()) {
            this.h((C05165_eO)event);
        }
        if (event instanceof C05166_eP) {
            object = (C05166_eP)event;
            this.b((C05166_eP)object);
            if (this.emphasizeUsername.isTrue()) {
                this.cap = ((C05166_eP)object).kH();
                this.caq = System.currentTimeMillis();
            }
        }
        if (event instanceof C05223_fT) {
            ++this.adj;
            if (this.adj > 100) {
                this.adj = 0;
                object = this.cat.keySet();
                ArrayList<String> arrayList = new ArrayList<String>();
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    String string = (String)iterator.next();
                    if (!this.cat.get(string).aEl()) continue;
                    arrayList.add(string);
                }
                for (String string : arrayList) {
                    this.cat.remove(string);
                }
            }
        }
        if (event instanceof C05206_fC && C05125_db.minecraft.UU().afu().afz()) {
            int n2 = C05125_db.minecraft.kY();
            int n3 = C05125_db.minecraft.kZ();
            C02564_Xv c02564_Xv = C05125_db.minecraft.UU().afu().ba(n2, n3);
            if (c02564_Xv == null || c02564_Xv.ajM() != null && c02564_Xv.ajM().ZN()) {
                return;
            }
            if (c02564_Xv.ajN() != null && c02564_Xv.ajN().ZG()) {
                this.b(Collections.singletonList(c02564_Xv.ajN().getValue()), n2 / C07027_cb.bCU(), C05125_db.minecraft.UL() - n3 / C07027_cb.bCU());
            }
        }
        super.onEvent(event);
    }

    @Override
    public void reset() {
        this.chatBackgroundColor.setEnabled(true);
        this.chatBackgroundColor.setColor(0x7F000000);
        this.timeStamp24h.setValue(true);
        this.timeStampBold.setValue(false);
        this.antiSpam.setValue(false);
        this.maxMessagesForSorSpam.setValue(4.0);
        this.ignoreClickableMessagesForSpawn.setValue(true);
        this.timeStampType = N08124_f.NONE;
        this.infiniteHistory.setValue(false);
        this.historyLength.setValue(100.0);
        this.emphasizeUsername.setValue(false);
        this.boldEffect.setValue(false);
        this.underlineEffect.setValue(false);
        this.italicsEffect.setValue(false);
        this.soundEffect.setValue(false);
        this.toggleChatKeybind.reset();
        this.copyCoordsKeybind.reset();
        this.copyMessageKeybind.reset();
        this.moveChatRightAboveHearts.setValue(false);
        this.usernameColorMC = C02489_WZ.WHITE;
        this.timeStampColorMC = C02489_WZ.WHITE;
        this.smoothChat.setValue(false);
        this.smoothChatSpeed.setValue(0.25);
        this.vanillaFont.setValue(false);
        this.noCloseMyChat.setValue(false);
        this.hypixelTabComplete.setValue(false);
        this.hypixelLongerChatLength.setValue(true);
        this.singleplayerLongerChatLength.setValue(true);
        this.imagePreview.setValue(true);
        this.imagePreviewFullscreenAnimation.setValue(false);
        super.reset();
    }

    public int bdu() {
        return 0;
    }

    public int bdv() {
        return C05125_db.getInstance().fr().is1_8() && this.moveChatRightAboveHearts.booleanValue() && this.isEnabled() ? -25 : 0;
    }

    public C06966_az bdw() {
        return this.infiniteHistory;
    }

    public MutableDouble bdx() {
        return this.historyLength;
    }

    public C02797_aCO bdy() {
        return this.chatBackgroundColor;
    }

    public String a(Date date) {
        if (this.isEnabled() && this.timeStampType != N08124_f.NONE) {
            if (C05125_db.getInstance().fr().is1_16AndUp()) {
                return this.timestampFormat.format(date);
            }
            return this.timeStampColorMC.toString() + (this.timeStampBold.isTrue() ? C02489_WZ.BOLD : "") + this.timestampFormat.format(date) + (Object)((Object)C02489_WZ.RESET);
        }
        return null;
    }

    private void pN() {
        this.timestampFormat = new SimpleDateFormat(this.timeStamp24h.isTrue() ? this.timeStampType.format24 : this.timeStampType.format12);
    }

    public C02489_WZ bdz() {
        return this.timeStampColorMC;
    }

    public C06966_az bdA() {
        return this.timeStampBold;
    }

    private void h(C05165_eO c05165_eO) {
        C02555_Xm c02555_Xm = c05165_eO.kE();
        if (c02555_Xm == null || c05165_eO.kG().isEmpty()) {
            return;
        }
        if (c02555_Xm.ajx().ajN() != null && this.ignoreClickableMessagesForSpawn.isTrue()) {
            return;
        }
        if (c02555_Xm.ajq().startsWith(C01883_LC.b("BLC Screenshot:", new Object[0]))) {
            return;
        }
        int n = 0;
        for (int i = 0; i < c05165_eO.kF().size(); ++i) {
            String string = C02489_WZ.getTextWithoutFormattingCodes(this.kv(c05165_eO.kF().get(i).ajp()));
            if (string.trim().isEmpty()) continue;
            if (C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB() && c02555_Xm.ajx().ajR() && cam.matcher(string).matches()) {
                return;
            }
            C02563_Xu c02563_Xu = c05165_eO.kG();
            int n2 = 1;
            int n3 = 0;
            while (c02563_Xu.hasNext()) {
                C02555_Xm c02555_Xm2;
                try {
                    c02555_Xm2 = c02563_Xu.ajJ();
                    if (c02555_Xm2 == null) {
                    }
                }
                catch (Exception exception) {}
                continue;
                String string2 = c02555_Xm2.ajp();
                if (string2 == null) continue;
                String string3 = string2 = C02489_WZ.getTextWithoutFormattingCodes(this.kv(string2));
                int n4 = string2.lastIndexOf(" [x");
                if (n4 != -1 && string2.charAt(string2.length() - 1) == ']') {
                    string3 = string3.substring(0, n4);
                }
                if (!string3.equals(string)) {
                    ++n3;
                    continue;
                }
                if ((double)n3 > this.maxMessagesForSorSpam.getValue()) break;
                if (string2.length() == string.length()) {
                    ++n2;
                } else {
                    n4 = string2.lastIndexOf(" [x");
                    if (n4 == -1 || string2.charAt(string2.length() - 1) != ']') continue;
                    String string4 = string2.substring(n4 + 3, string2.length() - 1);
                    if (!C06944_ad.ms(string4)) {
                        ++n3;
                        continue;
                    }
                    n2 += Integer.parseInt(string4);
                }
                c02563_Xu.remove();
            }
            c02563_Xu.ajK();
            if (n2 <= true) continue;
            n = n2;
        }
        if (n > 1) {
            C02555_Xm c02555_Xm3 = C06942_ab.a(" [x" + n + "]", C02489_WZ.WHITE);
            c02555_Xm.s(c02555_Xm3);
        }
    }

    private String kv(String string) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB()) {
            return string;
        }
        String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
        if (string2.startsWith("Party > ") || string2.startsWith("Guild > ")) {
            string = string.substring(string.indexOf("> ") + 1);
        }
        return string;
    }

    public void bdB() {
        this.cao = !this.cao;
    }

    public void bdC() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        String string = String.format(Locale.ROOT, "X: %.2f Y: %.2f Z: %.2f", c02374_UQ.lO(), c02374_UQ.lP(), c02374_UQ.lQ());
        C05125_db.jG.eH(string);
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Coordinates", new Object[0])).lN(C01883_LC.b("Coordinates copied to clipboard", new Object[0])).a(C03056_aHI.N04018_a.INFO).aC(2500L).byT());
    }

    public void bdD() {
        if (this.car != null) {
            C05125_db.jG.eH(this.car);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Chat", new Object[0])).lN(C01883_LC.b("Hovered chat message copied to clipboard", new Object[0])).a(C03056_aHI.N04018_a.INFO).aC(2500L).byT());
        }
    }

    public boolean bdE() {
        return this.cao;
    }

    public C02555_Xm B(C02555_Xm c02555_Xm) {
        boolean bl;
        if (!this.isEnabled()) {
            return c02555_Xm;
        }
        if (this.emphasizeUsername.isFalse()) {
            return c02555_Xm;
        }
        String string = c02555_Xm.ajp();
        boolean bl2 = bl = System.currentTimeMillis() - this.caq <= 1000L && StringUtils.containsAny((CharSequence)string, (CharSequence)this.cap);
        if (bl) {
            this.caq = 0L;
            return c02555_Xm;
        }
        C02488_WY c02488_WY = new C02488_WY();
        c02555_Xm.b(new N08121_c(c02488_WY));
        return c02488_WY.kE();
    }

    private C02555_Xm e(String string, C02555_Xm c02555_Xm) {
        if (!string.contains(this.username)) {
            return c02555_Xm;
        }
        if (this.soundEffect.isTrue() && !can) {
            C05125_db.minecraft.a(C07036_ck.XP_ORB, 1.0f);
        }
        String string2 = this.bdF() + this.username;
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
        for (C02555_Xm c02555_Xm2 : c02555_Xm.ajC()) {
            String string3 = c02555_Xm2.ajp();
            if (string3.contains(this.username)) {
                if (arrayList.isEmpty()) {
                    arrayList.add(C06942_ab.mp(""));
                }
                int n = string3.indexOf(this.username);
                C02555_Xm c02555_Xm3 = c02555_Xm2.ajv();
                C02555_Xm c02555_Xm4 = c02555_Xm3.bd(0, n);
                String string4 = "";
                if (c02555_Xm4 != null) {
                    string4 = (Object)((Object)C02489_WZ.RESET) + C02489_WZ.getLastColors(c02555_Xm4.ajr().replaceAll(C02489_WZ.RESET.toString(), ""));
                    arrayList.add(c02555_Xm4);
                }
                arrayList.add(C06942_ab.mr(string2 + string4));
                C02555_Xm c02555_Xm5 = c02555_Xm3.bd(n + this.username.length(), string3.length());
                if (c02555_Xm5 == null) continue;
                String string5 = string4;
                arrayList.add(c02555_Xm5.b((C02555_Xm.N03441_a n03441_a) -> {
                    n03441_a.text = string5 + n03441_a.text;
                    return Collections.singletonList(n03441_a);
                }));
                continue;
            }
            arrayList.add(c02555_Xm2);
        }
        C02555_Xm c02555_Xm6 = (C02555_Xm)arrayList.get(0);
        if (c02555_Xm6 == null) {
            return c02555_Xm;
        }
        for (int i = 1; i < arrayList.size(); ++i) {
            c02555_Xm6.s((C02555_Xm)arrayList.get(i));
        }
        return c02555_Xm6;
    }

    private String bdF() {
        String string = this.usernameColorMC.toString();
        if (this.boldEffect.isTrue()) {
            string = string + (Object)((Object)C02489_WZ.BOLD);
        }
        if (this.italicsEffect.isTrue()) {
            string = string + (Object)((Object)C02489_WZ.ITALIC);
        }
        if (this.underlineEffect.isTrue()) {
            string = string + (Object)((Object)C02489_WZ.UNDERLINE);
        }
        return string;
    }

    public C06966_az bdG() {
        return this.smoothChat;
    }

    public MutableDouble bdH() {
        return this.smoothChatSpeed;
    }

    public boolean arL() {
        return this.isEnabled() && this.vanillaFont.isTrue();
    }

    public void kw(String string) {
        String string2;
        if (string != null && (string2 = string.replace(" ", "")).isEmpty()) {
            string = null;
        }
        if (this.car != null && !this.car.equals(string)) {
            C05125_db.jK.bz(0);
        }
        this.car = string;
    }

    public boolean bdI() {
        return this.noCloseMyChat.getValue();
    }

    public static void b(Collection<String> collection, String string) {
        Object object;
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym == null) {
            return;
        }
        C06604_I c06604_I = c02608_Ym.getChat();
        if (!(c06604_I.isEnabled() && c06604_I.hypixelTabComplete.isTrue() && C05125_db.iS.atB())) {
            return;
        }
        HashSet<String> hashSet = new HashSet<String>();
        C03255_aKw.N04286_a n04286_a = C05125_db.iS.bEe();
        if (n04286_a != null) {
            object = n04286_a.cKT.iterator();
            while (object.hasNext()) {
                C03255_aKw.N04285_a_a n04285_a_a = (C03255_aKw.N04285_a_a)object.next();
                String string2 = n04285_a_a.getUsername();
                if (string2 == null) continue;
                hashSet.add(string2);
            }
        }
        if ((object = C05125_db.iS.bEg()) != null) {
            hashSet.addAll((Collection<String>)object);
        }
        if (hashSet.isEmpty()) {
            return;
        }
        if (string == null) {
            collection.addAll(hashSet);
            return;
        }
        for (String string2 : hashSet) {
            if (!string2.toLowerCase(Locale.ROOT).startsWith(string)) continue;
            collection.add(string2);
        }
    }

    public static String[] a(String[] stringArray, String string) {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym == null) {
            return stringArray;
        }
        String[] stringArray2 = string.split(" ");
        String string2 = stringArray2.length == 0 ? "" : stringArray2[stringArray2.length - 1].toLowerCase(Locale.ROOT);
        HashSet hashSet = Sets.newHashSet((Object[])stringArray);
        C06604_I.b(hashSet, string2);
        if (hashSet.isEmpty() && !string2.isEmpty() && !string2.startsWith("/")) {
            for (C02419_VI c02419_VI : C05125_db.minecraft.UZ().acU()) {
                String string3;
                if (c02419_VI.getId().version() == 2 || !(string3 = c02419_VI.getName()).toLowerCase(Locale.ROOT).startsWith(string2.toLowerCase(Locale.ROOT))) continue;
                hashSet.add(string3);
            }
        }
        return hashSet.toArray(new String[0]);
    }

    private void b(C05166_eP c05166_eP) {
        if (!c05166_eP.kH().startsWith("/")) {
            return;
        }
        for (N08122_d n08122_d : this.commandAliases) {
            String[] stringArray;
            if (!n08122_d.isEnabled()) continue;
            String string = n08122_d.getAlias();
            String string2 = n08122_d.getCommand();
            if (string.isEmpty() || string2.isEmpty()) continue;
            String string3 = c05166_eP.kH();
            if (!n08122_d.caseSensitive) {
                string = string.toLowerCase(Locale.ROOT);
                string2 = string2.toLowerCase(Locale.ROOT);
                string3 = string3.toLowerCase(Locale.ROOT);
            }
            if (!(stringArray = string3.split("\\s+"))[0].equals(string)) continue;
            c05166_eP.am(string2 + c05166_eP.kH().substring(string.length()));
            return;
        }
    }

    public int bdJ() {
        if (this.singleplayerLongerChatLength.isTrue() && C05125_db.minecraft.Vu()) {
            return 10000;
        }
        if (this.hypixelLongerChatLength.isTrue() && C05125_db.iS.atB()) {
            return 256;
        }
        return 100;
    }

    static enum N08120_b {
        UNLOADED,
        LOADING,
        ERROR,
        LOADED;

    }

    class N08119_a {
        private final String url;
        private final String title;
        private final C07064_p cav = new C07064_p(0.0, C07064_p.N08660_a.SIN_IN_OUT);
        private final String caw;
        private volatile N08120_b cax = N08120_b.UNLOADED;
        private int width = 100;
        private int height = 100;
        private C02474_WK cay = null;
        private BufferedImage bufferedImage = null;
        private long caz;

        N08119_a(String string) {
            this.title = (Object)((Object)C02489_WZ.AQUA) + string;
            this.caz = System.currentTimeMillis();
            this.url = string;
            this.caw = "img-" + Base64.encodeBase64String((byte[])this.url.getBytes()).replace("=", "").toLowerCase(Locale.ROOT);
        }

        public void load() {
            if (this.cax == N08120_b.ERROR) {
                return;
            }
            if (this.cax != N08120_b.UNLOADED) {
                throw new IllegalStateException("Called ChatImage.load twice!");
            }
            this.cax = N08120_b.LOADING;
            this.caz = System.currentTimeMillis();
            C05125_db.jp.l(() -> {
                BufferedImage bufferedImage;
                HttpGet httpGet = new HttpGet(this.url);
                httpGet.setHeader("User-Agent", "BadlionClient " + C05125_db.getInstance().getWrapper().getBlcVersion());
                try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)httpGet);){
                    bufferedImage = ImageIO.read(closeableHttpResponse.getEntity().getContent());
                }
                catch (Exception exception) {
                    this.cax = N08120_b.ERROR;
                    return;
                }
                this.width = bufferedImage.getWidth();
                this.height = bufferedImage.getHeight();
                this.bufferedImage = bufferedImage;
                this.cax = N08120_b.LOADED;
            });
        }

        public void bB(int n, int n2) {
            n += 5 * C07027_cb.bCU();
            n2 -= 10 * C07027_cb.bCU();
            int n3 = C05125_db.minecraft.UP().cq(this.title);
            switch (this.cax) {
                case UNLOADED: 
                case LOADING: {
                    int n4 = Math.max(n3, C05125_db.minecraft.UP().cq("Loading..."));
                    this.u(n, n2, n4, 20);
                    C05125_db.minecraft.UP().c(this.title, n, n2, -1, false);
                    C05125_db.minecraft.UP().c("Loading...", n, n2 + 10, -1, false);
                    break;
                }
                case ERROR: {
                    int n5 = Math.max(n3, C05125_db.minecraft.UP().cq("Error loading image."));
                    this.u(n, n2, n5, 20);
                    C05125_db.minecraft.UP().c(this.title, n, n2, -1, false);
                    C05125_db.minecraft.UP().c("Error loading image.", n, n2 + 10, -1, false);
                    break;
                }
                case LOADED: {
                    if (this.cay == null) {
                        this.cay = C05125_db.minecraft.UN().c(this.caw, this.bufferedImage);
                    }
                    this.cav.hk(C06604_I.this.imagePreviewFullscreenAnimation.getValue());
                    if (C05125_db.minecraft.isKeyDown(42)) {
                        this.cav.d(1.0, 250L);
                    } else {
                        this.cav.d(0.0, 250L);
                    }
                    float f2 = (float)this.cav.getValue();
                    int n6 = C05125_db.minecraft.UL();
                    int n7 = C05125_db.minecraft.UK();
                    float f3 = this.W((float)n7 / (2.0f * (1.0f - f2) + 1.0f), (float)n6 / (2.0f * (1.0f - f2) + 1.0f));
                    int n8 = (int)Math.max((float)n3, (float)this.width * f3);
                    int n9 = (int)((float)this.height * f3 + 10.0f);
                    if (n2 + n9 + 3 > n6) {
                        n2 = n6 - n9 - 3;
                    }
                    if (n + n8 + 3 > n7) {
                        n = n7 - n8 - 3;
                    }
                    float f4 = 1.0f - f2 * f2;
                    n = (int)((float)n * f4);
                    n2 = (int)((float)n2 * f4);
                    n2 = (int)((float)n2 - f2 * 10.0f);
                    this.u(n, n2, n8, n9);
                    C05125_db.minecraft.UP().c(this.title, n, n2, -1, false);
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.minecraft.UN().q(this.cay);
                    C05125_db.iY.a((double)n, (double)(n2 + 10), 0.0f, 0.0f, (float)this.width * f3, (float)this.height * f3, (float)this.width * f3, (float)this.height * f3);
                }
            }
        }

        private void u(int n, int n2, int n3, int n4) {
            int n5 = -267386864;
            C05125_db.iY.h(n - 3, n2 - 4, n + n3 + 3, n2 - 3, n5, n5);
            C05125_db.iY.h(n - 3, n2 + n4 + 3, n + n3 + 3, n2 + n4 + 4, n5, n5);
            C05125_db.iY.h(n - 3, n2 - 3, n + n3 + 3, n2 + n4 + 3, n5, n5);
            C05125_db.iY.h(n - 4, n2 - 3, n - 3, n2 + n4 + 3, n5, n5);
            C05125_db.iY.h(n + n3 + 3, n2 - 3, n + n3 + 4, n2 + n4 + 3, n5, n5);
            int n6 = 0x505000FF;
            int n7 = (n6 & 0xFEFEFE) >> 1 | n6 & 0xFF000000;
            C05125_db.iY.h(n - 3, n2 - 3 + 1, n - 3 + 1, n2 + n4 + 3 - 1, n6, n7);
            C05125_db.iY.h(n + n3 + 2, n2 - 3 + 1, n + n3 + 3, n2 + n4 + 3 - 1, n6, n7);
            C05125_db.iY.h(n - 3, n2 - 3, n + n3 + 3, n2 - 3 + 1, n6, n6);
            C05125_db.iY.h(n - 3, n2 + n4 + 2, n + n3 + 3, n2 + n4 + 3, n7, n7);
        }

        private float W(float f2, float f3) {
            return Math.min(f2 / (float)this.width, f3 / (float)this.height);
        }

        private void cleanup() {
            if (this.cay == null) {
                return;
            }
            C05125_db.minecraft.UN().r(this.cay);
            this.cay = null;
        }

        public boolean aEl() {
            if (System.currentTimeMillis() - 300000L > this.caz) {
                this.cleanup();
                return true;
            }
            return false;
        }
    }

    private final class N08121_c
    extends C02487_WX {
        private boolean caB;

        N08121_c(C02487_WX c02487_WX) {
            super(c02487_WX);
        }

        @Override
        public void eD(String string) {
            this.caB = true;
            super.eD(string);
        }

        @Override
        public void g(String string, Object ... objectArray) {
            int n = objectArray.length;
            for (int i = 0; i < n; ++i) {
                Object object = objectArray[i];
                if (!(object instanceof C02555_Xm)) {
                    object = C06942_ab.mp(object.toString());
                }
                C02488_WY c02488_WY = new C02488_WY();
                N08121_c n08121_c = new N08121_c(c02488_WY);
                ((C02555_Xm)object).b(n08121_c);
                objectArray[i] = c02488_WY.kE();
            }
            super.g(string, objectArray);
        }

        @Override
        public void b(C02564_Xv c02564_Xv) {
            super.b(c02564_Xv);
            if (this.caB) {
                this.caB = false;
                C02555_Xm c02555_Xm = this.kE();
                c02555_Xm = C06604_I.this.e(c02555_Xm.ajp(), c02555_Xm);
                super.r(c02555_Xm);
            }
        }

        @Override
        public C02487_WX ajc() {
            return new N08121_c(super.ajc());
        }
    }

    static enum N08124_f {
        NONE("", ""),
        YEAR_MONTH_DAY_HOUR_MINUTE_SECOND("[MMM d yyyy h:mm:ss a] ", "[MMM d yyyy HH:mm:ss] "),
        YEAR_MONTH_DAY_HOUR_MINUTE("[MMM d yyyy h:mm a] ", "[MMM d yyyy HH:mm] "),
        MONTH_DAY_HOUR_MINUTE_SECOND("[MMM d h:mm:ss a] ", "[MMM d HH:mm:ss] "),
        MONTH_DAY_HOUR_MINUTE("[MMM d h:mm a] ", "[MMM d HH:mm] "),
        DAY_HOUR_MINUTE_SECOND("[E h:mm:ss a] ", "[E HH:mm:ss] "),
        DAY_HOUR_MINUTE("[E h:mm a] ", "[E HH:mm] "),
        HOUR_MINUTE_SECOND("[h:mm:ss a] ", "[HH:mm:ss] "),
        HOUR_MINUTE("[h:mm a] ", "[HH:mm] ");

        private final String format12;
        private final String format24;

        private N08124_f(String string2, String string3) {
            this.format12 = string2;
            this.format24 = string3;
        }

        public String getPreview(boolean bl) {
            Date date = new Date();
            return new SimpleDateFormat(bl ? this.format24 : this.format12).format(date);
        }
    }

    public static enum N08123_e {
        BLACK('0'),
        DARK_BLUE('1'),
        DARK_GREEN('2'),
        DARK_AQUA('3'),
        DARK_RED('4'),
        DARK_PURPLE('5'),
        GOLD('6'),
        GRAY('7'),
        DARK_GRAY('8'),
        BLUE('9'),
        GREEN('a'),
        AQUA('b'),
        RED('c'),
        LIGHT_PURPLE('d'),
        YELLOW('e'),
        WHITE('f');

        private final char colorCode;

        private N08123_e(char c2) {
            this.colorCode = c2;
        }

        public String getColor() {
            return "\u00a7" + this.colorCode;
        }

        public String getDisplayName() {
            return C07038_cm.toTitleCase(this.name().replaceAll("_", " "));
        }
    }

    private static class N08122_d
    extends C03079_aHf {
        @C02746_aBQ
        private String alias;
        @C02746_aBQ
        private String command;
        @C02746_aBQ
        private boolean caseSensitive;

        private N08122_d() {
        }

        @Override
        public String apw() {
            String string = this.getAlias();
            String string2 = this.getCommand();
            if (string2.isEmpty() && string.isEmpty()) {
                return C01883_LC.b("Empty", new Object[0]);
            }
            String string3 = this.caseSensitive ? " (" + C01883_LC.b("Case Sensitive", new Object[0]) + ")" : "";
            return string + " -> " + string2 + string3;
        }

        public String getAlias() {
            String string = this.alias;
            if (string == null) {
                string = "";
            }
            if (!string.isEmpty() && string.charAt(0) != '/') {
                string = "/" + string;
            }
            return string;
        }

        public String getCommand() {
            String string = this.command;
            if (string == null) {
                string = "";
            }
            if (!string.isEmpty() && string.charAt(0) != '/') {
                string = "/" + string;
            }
            return string;
        }

        /* synthetic */ N08122_d(C06605_J c06605_J) {
            this();
        }
    }
}

