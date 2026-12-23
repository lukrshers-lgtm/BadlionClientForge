/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.File;
import java.io.Reader;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import net.badlion.a.C01855_Kb;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02753_aBX;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05105_dH;
import net.badlion.a.C05116_dS;
import net.badlion.a.C05125_db;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06250_yn;
import net.badlion.clientcommon.type.cosmetics.response.C06870_b;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@C02744_aBO
public class C05102_dE {
    private static final Logger LOGGER = LogManager.getLogger(C05102_dE.class);
    private String latestPatchNotesRead;
    private String lastBlcVersionPopupShown = "";
    private int[] shownStoreItems;
    private boolean convertedToSingleModProfilesFolder;
    private boolean clickedSocialLinks;
    private int timesLaunched;
    private int timesLaunchedLite;
    private final HashSet<String> favoriteSinglePlayerWorlds = new HashSet();
    private final HashSet<String> favoriteMultiPlayerWorlds = new HashSet();
    private final HashSet<String> favoritePockethostServers = new HashSet();
    private final HashSet<String> favoriteBacServers = new HashSet();
    private final HashSet<String> favoriteResourcePacks = new HashSet();
    private final HashSet<String> favoriteCosmetics = new HashSet();
    private final HashSet<String> favoriteCosmeticsIds = new HashSet();
    private final Map<String, List<String>> savedResourcePackProfiles = new HashMap<String, List<String>>();
    private String activeResourcePackProfile = "Default Profile";
    private String activeMenuStyle;
    private boolean resetMenuStyleNewUi = false;
    private C05657_nd modMenuType = C05657_nd.CENTER;
    private C06250_yn titleMenuType = C06250_yn.MINIMAL;
    private boolean onboarded = true;
    private boolean pickedMenu = false;
    private boolean skippedTutorial = false;
    private boolean hadModWarning = true;
    private boolean had117Warning = false;
    public boolean showedExperimentalFPSBoostPopup = false;
    private String defaultModBackgroundColor = "old-blue";
    private Set<String> viewedPanels = new HashSet<String>();
    private final C05295_gm globalSearchKey = new C05295_gm(C02565_Xw.N03455_a.KEY_K, true, false, false);
    private final C05295_gm reloadStylesKey = new C05295_gm(C02565_Xw.N03455_a.KEY_R, false, true, false);
    private final C05295_gm debugUIKey = new C05295_gm(C02565_Xw.N03455_a.KEY_D, false, true, false);
    private C02753_aBX serverListView = C02753_aBX.ALL;
    public String customHypixelIpRegex = null;
    private C06018_uT.N07406_a resourcePackSortType = C06018_uT.N07406_a.NAME_ASC;
    private boolean transparentResourcePacksMenuBackground = false;
    private final MutableBoolean doMemoryDebug = new MutableBoolean(true);
    private C01855_Kb uiScaleFactor = C01855_Kb.NORMAL;
    private final MutableBoolean showSkyblockInfoBar = new MutableBoolean(true);
    private final MutableBoolean showSkyblockModMenu = new MutableBoolean(true);
    private final Map<String, Integer> viewedInfoPopups = new HashMap<String, Integer>();
    private final Map<String, Set<String>> viewedModOptions = new HashMap<String, Set<String>>();
    private final Map<String, Integer> launchTimes = new HashMap<String, Integer>();
    private boolean showBLCShadersPopup = true;
    private C05116_dS notificationPosition = C05116_dS.BOTTOM_RIGHT;
    private final MutableBoolean roundedNotifications = new MutableBoolean(true);
    private final MutableBoolean outlineNotifications = new MutableBoolean(true);
    private final MutableDouble notificationSlideSpeed = new MutableDouble(500.0);
    private final MutableBoolean allowNotificationsFromServers = new MutableBoolean(true);
    private final MutableBoolean menuAnimations = new MutableBoolean(true);
    private final MutableDouble menuAnimationSpeed = new MutableDouble(1.0);
    private final MutableBoolean pmAlerts = new MutableBoolean(true);
    private final MutableBoolean publicChatAlerts = new MutableBoolean(false);
    private final C05295_gm openBlcChat = new C05295_gm(C02565_Xw.N03455_a.KEY_L, true, false, false);
    private final MutableBoolean alertOfflineFriendRequest = new MutableBoolean(true);
    private final Set<UUID> pendingFriendRequests = new HashSet<UUID>();
    private final C05105_dH dataPackEditorSettings = new C05105_dH();
    private final MutableBoolean blcLite = new MutableBoolean(false);
    private final MutableBoolean launchedLite = new MutableBoolean(false);
    private final MutableBoolean interactedLiteTime = new MutableBoolean(false);
    private final MutableBoolean displayLiteProfileIntro = new MutableBoolean(false);
    private final MutableBoolean interactedModFromMenu = new MutableBoolean(false);
    private Long launchedLiteTime = null;
    private final MutableBoolean displayedRawInputPopup = new MutableBoolean(false);
    private final MutableBoolean displayedLitePromoPopup = new MutableBoolean(false);
    private Long checkedAdventTime = null;
    private String activeProfile = "";
    private final MutableBoolean insiderAFKAnimation = new MutableBoolean(true);
    private final MutableDouble insiderTimeToAFKMinutes = new MutableDouble(10.0);
    private final MutableBoolean seenStorePremiumSurvey = new MutableBoolean(false);
    private Long lastViewedEmoteMenu = null;
    private Long lastViewedCloakMenu = null;
    private Long lastViewedUpSellCloak = null;
    private final Set<String> stoppedGlowingButtons = new HashSet<String>();
    private boolean showNvidiaDriverPopup = true;
    private final MutableInt userDefinedMipMapLevels = new MutableInt(-1);
    private final Set<String> surveysViewed = new HashSet<String>();
    private final Set<String> pollsViewed = new HashSet<String>();
    private final MutableBoolean seenBlc4LauncherPopup = new MutableBoolean(false);
    private final MutableBoolean migrateBlc4Settings = new MutableBoolean(true);
    private Map<C03374_aNI, Set<Integer>> latestCosmeticStoreIds = new HashMap<C03374_aNI, Set<Integer>>();
    private MutableBoolean autoUpdatePlayerPetSkin = new MutableBoolean(false);
    private MutableBoolean newlySub = null;
    private boolean checkedPerms = false;
    private final C05295_gm openDataPackEditor = new C05295_gm();

    public void init() {
        this.globalSearchKey.a(C02565_Xw.N03455_a.KEY_K, true, false, false);
        this.reloadStylesKey.a(C02565_Xw.N03455_a.KEY_R, false, true, false);
        this.debugUIKey.a(C02565_Xw.N03455_a.KEY_D, false, true, false);
        this.openBlcChat.a(C02565_Xw.N03455_a.KEY_L, true, false, false);
        if (!this.resetMenuStyleNewUi) {
            this.activeMenuStyle = "Default";
            this.resetMenuStyleNewUi = true;
            C05125_db.getInstance().fB();
        }
        this.ik();
    }

    public void postInit() {
        List<String> list = C05125_db.getInstance().getWrapper().getPermissions();
        if (!this.checkedPerms) {
            if (list.contains("insider") || list.contains("premiumplus")) {
                this.newlySub = new MutableBoolean(false);
            }
            this.checkedPerms = true;
        } else if (this.newlySub == null && (list.contains("insider") || list.contains("premiumplus"))) {
            this.newlySub = new MutableBoolean(true);
        }
    }

    public void gO() {
        C02807_aCY c02807_aCY;
        C06870_b c06870_b;
        if (this.favoriteCosmeticsIds.size() == 0 && this.favoriteCosmetics.size() != 0 && (c06870_b = (c02807_aCY = C05125_db.getInstance().eY()).bsj()) != null) {
            for (C02804_aCV c02804_aCV : c06870_b.buL()) {
                if (!this.favoriteCosmetics.contains(c02804_aCV.getName())) continue;
                this.favoriteCosmeticsIds.add(c02804_aCV.brK());
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(File file) {
        if (!file.isFile()) {
            return;
        }
        try (BufferedReader bufferedReader = C07072_x.w(file);){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                try {
                    String[] stringArray = string.split(":");
                    if (!stringArray[0].equals("latestPatchNotesRead")) continue;
                    this.latestPatchNotesRead = stringArray[1];
                }
                catch (Exception exception) {
                    LOGGER.warn("Skipping bad option: " + string);
                }
            }
            bufferedReader.close();
            return;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load options", (Throwable)exception);
        }
    }

    public MutableInt gP() {
        return this.userDefinedMipMapLevels;
    }

    public boolean a(C02613_Yr c02613_Yr) {
        if (c02613_Yr == null || c02613_Yr.getName() == null) {
            return true;
        }
        boolean bl = this.launchTimes.get("4.4.4") >= 5;
        return (bl || this.gQ().contains(C05102_dE.c(c02613_Yr, null))) && this.c(c02613_Yr);
    }

    public void b(C02613_Yr c02613_Yr) {
        if (c02613_Yr == null || c02613_Yr.getName() == null) {
            return;
        }
        Set<String> set = this.gQ();
        set.add(C05102_dE.c(c02613_Yr, null));
    }

    public boolean c(C02613_Yr c02613_Yr) {
        Map<String, String> map = C05125_db.getInstance().getModProfileManager().aon().get(c02613_Yr.getClass());
        if (map == null) {
            return true;
        }
        boolean bl = this.launchTimes.get("4.4.4") >= 5;
        for (String string : map.values()) {
            boolean bl2 = this.a(c02613_Yr, string);
            if (bl2) continue;
            if (bl) {
                this.b(c02613_Yr, string);
                continue;
            }
            return false;
        }
        return true;
    }

    public boolean a(C02613_Yr c02613_Yr, String string) {
        Set<String> set = this.gQ();
        boolean bl = set.contains(C05102_dE.c(c02613_Yr, string));
        if (!bl && this.launchTimes.get("4.4.4") >= 5) {
            this.b(c02613_Yr, string);
            return true;
        }
        return bl;
    }

    public void b(C02613_Yr c02613_Yr, String string) {
        Set<String> set = this.gQ();
        set.add(C05102_dE.c(c02613_Yr, string));
    }

    private Set<String> gQ() {
        Set<String> set;
        String string = "4.4";
        if (StringUtils.countMatches((CharSequence)string, (CharSequence)".") > 1) {
            string = string.substring(0, string.lastIndexOf(46));
        }
        if ((set = this.viewedModOptions.get(string)) == null) {
            set = new HashSet<String>();
            this.viewedModOptions.put(string, set);
        }
        return set;
    }

    public static String c(C02613_Yr c02613_Yr, String string) {
        String string2 = "4.4";
        if (StringUtils.countMatches((CharSequence)string2, (CharSequence)".") > 1) {
            string2 = string2.substring(0, string2.lastIndexOf(46));
        }
        String string3 = c02613_Yr.getName().toLowerCase(Locale.ROOT).replace(" ", "-");
        if (string == null) {
            return string2 + "-" + string3;
        }
        return string2 + "-" + string3 + "-" + string;
    }

    public String gR() {
        return this.latestPatchNotesRead;
    }

    public void D(String string) {
        this.latestPatchNotesRead = string;
    }

    public String gS() {
        return this.lastBlcVersionPopupShown;
    }

    public void E(String string) {
        this.lastBlcVersionPopupShown = string;
    }

    public int[] gT() {
        return this.shownStoreItems;
    }

    public void b(int[] nArray) {
        this.shownStoreItems = nArray;
    }

    public boolean gU() {
        return this.convertedToSingleModProfilesFolder;
    }

    public void s(boolean bl) {
        this.convertedToSingleModProfilesFolder = bl;
    }

    public void t(boolean bl) {
        this.clickedSocialLinks = bl;
    }

    public boolean gV() {
        return this.clickedSocialLinks;
    }

    public void u(boolean bl) {
        this.hadModWarning = bl;
    }

    public boolean gW() {
        return this.hadModWarning;
    }

    public void v(boolean bl) {
        this.had117Warning = bl;
    }

    public boolean gX() {
        return this.had117Warning;
    }

    public void gY() {
        Integer n;
        ++this.timesLaunched;
        if (this.timesLaunched == 1) {
            this.displayLiteProfileIntro.setValue(true);
        }
        if (C05125_db.eX()) {
            ++this.timesLaunchedLite;
        }
        if ((n = this.launchTimes.get("4.4.4")) == null) {
            this.launchTimes.put("4.4.4", 1);
            return;
        }
        this.launchTimes.put("4.4.4", n + 1);
    }

    public int gZ() {
        return this.timesLaunched;
    }

    public int ha() {
        return this.timesLaunchedLite;
    }

    public HashSet<String> hb() {
        return this.favoriteSinglePlayerWorlds;
    }

    public boolean F(String string) {
        return this.favoriteSinglePlayerWorlds.contains(string);
    }

    public HashSet<String> hc() {
        return this.favoriteMultiPlayerWorlds;
    }

    public boolean G(String string) {
        return this.favoriteMultiPlayerWorlds.contains(string);
    }

    public void H(String string) {
        if (!this.favoriteMultiPlayerWorlds.remove(string)) {
            this.favoriteMultiPlayerWorlds.add(string);
        }
    }

    public HashSet<String> hd() {
        return this.favoritePockethostServers;
    }

    public boolean I(String string) {
        return this.favoritePockethostServers.contains(string);
    }

    public void J(String string) {
        if (!this.favoritePockethostServers.remove(string)) {
            this.favoritePockethostServers.add(string);
        }
    }

    public HashSet<String> he() {
        return this.favoriteBacServers;
    }

    public boolean K(String string) {
        return this.favoriteBacServers.contains(string);
    }

    public void L(String string) {
        if (!this.favoriteBacServers.remove(string)) {
            this.favoriteBacServers.add(string);
        }
    }

    public HashSet<String> hf() {
        return this.favoriteResourcePacks;
    }

    public boolean M(String string) {
        return this.favoriteResourcePacks.contains(string);
    }

    public Map<String, List<String>> hg() {
        return this.savedResourcePackProfiles;
    }

    public String hh() {
        return this.activeResourcePackProfile;
    }

    public void N(String string) {
        this.activeResourcePackProfile = string;
    }

    public HashSet<String> hi() {
        return this.favoriteCosmetics;
    }

    public HashSet<String> hj() {
        this.gO();
        return this.favoriteCosmeticsIds;
    }

    public void O(String string) {
        this.activeMenuStyle = string;
    }

    public String hk() {
        return this.activeMenuStyle != null ? this.activeMenuStyle : "Dark";
    }

    public C05657_nd hl() {
        if (this.modMenuType == C05657_nd.SLIDEOUT) {
            this.modMenuType = C05657_nd.SLIDEOUT_SQUARE;
        }
        return this.modMenuType;
    }

    public void a(C05657_nd c05657_nd) {
        this.modMenuType = c05657_nd;
    }

    public C06250_yn hm() {
        return this.titleMenuType;
    }

    public void a(C06250_yn c06250_yn) {
        this.titleMenuType = c06250_yn;
    }

    public boolean hn() {
        return this.onboarded;
    }

    public void ho() {
        this.onboarded = true;
    }

    public boolean hp() {
        return this.pickedMenu;
    }

    public void w(boolean bl) {
        this.pickedMenu = bl;
    }

    public boolean hq() {
        return this.skippedTutorial;
    }

    public void x(boolean bl) {
        this.skippedTutorial = bl;
    }

    public String hr() {
        return this.defaultModBackgroundColor;
    }

    public void P(String string) {
        this.defaultModBackgroundColor = string;
    }

    public void a(Set<String> set) {
        this.viewedPanels = set;
    }

    public Set<String> hs() {
        return this.viewedPanels;
    }

    public C05295_gm ht() {
        return this.globalSearchKey;
    }

    public C05295_gm hu() {
        return this.openBlcChat;
    }

    public C05295_gm hv() {
        return this.reloadStylesKey;
    }

    public C05295_gm hw() {
        return this.debugUIKey;
    }

    public C02753_aBX hx() {
        return this.serverListView;
    }

    public void a(C02753_aBX c02753_aBX) {
        this.serverListView = c02753_aBX;
    }

    public void a(C01855_Kb c01855_Kb) {
        this.uiScaleFactor = c01855_Kb;
    }

    public C01855_Kb hy() {
        if (this.uiScaleFactor == null) {
            this.uiScaleFactor = C01855_Kb.NORMAL;
        }
        return this.uiScaleFactor;
    }

    public MutableBoolean hz() {
        return this.showSkyblockInfoBar;
    }

    public MutableBoolean hA() {
        return this.showSkyblockModMenu;
    }

    public Map<String, Integer> hB() {
        return this.viewedInfoPopups;
    }

    public C06018_uT.N07406_a hC() {
        return this.resourcePackSortType;
    }

    public void a(C06018_uT.N07406_a n07406_a) {
        this.resourcePackSortType = n07406_a;
    }

    public boolean hD() {
        return this.transparentResourcePacksMenuBackground;
    }

    public void y(boolean bl) {
        this.transparentResourcePacksMenuBackground = bl;
    }

    public boolean hE() {
        return this.showBLCShadersPopup;
    }

    public void z(boolean bl) {
        this.showBLCShadersPopup = bl;
    }

    public C05116_dS hF() {
        return this.notificationPosition;
    }

    public void a(C05116_dS c05116_dS) {
        this.notificationPosition = c05116_dS;
    }

    public MutableBoolean hG() {
        return this.roundedNotifications;
    }

    public MutableBoolean hH() {
        return this.outlineNotifications;
    }

    public MutableDouble hI() {
        return this.notificationSlideSpeed;
    }

    public MutableBoolean hJ() {
        return this.allowNotificationsFromServers;
    }

    public MutableBoolean hK() {
        return this.menuAnimations;
    }

    public MutableDouble hL() {
        return this.menuAnimationSpeed;
    }

    public MutableBoolean hM() {
        return this.doMemoryDebug;
    }

    public String hN() {
        return this.activeProfile;
    }

    public void Q(String string) {
        this.activeProfile = string;
    }

    public MutableBoolean hO() {
        return this.pmAlerts;
    }

    public MutableBoolean hP() {
        return this.publicChatAlerts;
    }

    public MutableBoolean hQ() {
        return this.alertOfflineFriendRequest;
    }

    public Set<UUID> hR() {
        return this.pendingFriendRequests;
    }

    public C05105_dH hS() {
        return this.dataPackEditorSettings;
    }

    public MutableBoolean hT() {
        return this.launchedLite;
    }

    public Long hU() {
        return this.launchedLiteTime;
    }

    public void a(Long l) {
        this.launchedLiteTime = l;
    }

    public Long hV() {
        return this.checkedAdventTime;
    }

    public void b(Long l) {
        this.checkedAdventTime = l;
    }

    public MutableBoolean hW() {
        return this.interactedLiteTime;
    }

    public MutableBoolean hX() {
        return this.displayLiteProfileIntro;
    }

    public MutableBoolean hY() {
        return this.displayedRawInputPopup;
    }

    public MutableBoolean hZ() {
        return this.displayedLitePromoPopup;
    }

    public MutableBoolean ia() {
        return this.interactedModFromMenu;
    }

    public MutableBoolean ib() {
        return this.blcLite;
    }

    public MutableBoolean ic() {
        return this.insiderAFKAnimation;
    }

    public MutableDouble ie() {
        return this.insiderTimeToAFKMinutes;
    }

    public MutableBoolean if() {
        return this.seenStorePremiumSurvey;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static C05102_dE ig() {
        File file = new File(C05125_db.minecraft.UF(), "badlion_settings.json");
        if (!file.exists()) {
            return null;
        }
        try (BufferedReader bufferedReader = C07072_x.w(file);){
            C05102_dE c05102_dE = (C05102_dE)C05125_db.iQ.fromJson((Reader)bufferedReader, C05102_dE.class);
            return c05102_dE;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public void ih() {
        this.lastViewedEmoteMenu = System.currentTimeMillis();
    }

    public void ii() {
        this.lastViewedCloakMenu = System.currentTimeMillis();
    }

    public void ij() {
        this.lastViewedUpSellCloak = System.currentTimeMillis();
    }

    private void ik() {
        int n;
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        if (this.a(this.lastViewedEmoteMenu, calendar, n = calendar.get(2))) {
            this.lastViewedEmoteMenu = null;
        }
        if (this.a(this.lastViewedCloakMenu, calendar, n)) {
            this.lastViewedCloakMenu = null;
        }
        if (this.a(this.lastViewedUpSellCloak, calendar, n)) {
            this.lastViewedUpSellCloak = null;
        }
    }

    private boolean a(Long l, Calendar calendar, int n) {
        if (l != null) {
            calendar.setTime(new Date(l));
            int n2 = calendar.get(2);
            return n != n2;
        }
        return false;
    }

    public Long il() {
        return this.lastViewedEmoteMenu;
    }

    public Long im() {
        return this.lastViewedCloakMenu;
    }

    public Long in() {
        return this.lastViewedUpSellCloak;
    }

    public boolean R(String string) {
        return !this.stoppedGlowingButtons.contains(string);
    }

    public void S(String string) {
        this.stoppedGlowingButtons.add(string);
    }

    public boolean io() {
        return this.showNvidiaDriverPopup;
    }

    public void A(boolean bl) {
        this.showNvidiaDriverPopup = bl;
    }

    public Set<String> ip() {
        return this.surveysViewed;
    }

    public Set<String> iq() {
        return this.pollsViewed;
    }

    public MutableBoolean ir() {
        return this.seenBlc4LauncherPopup;
    }

    public MutableBoolean is() {
        return this.migrateBlc4Settings;
    }

    public Map<C03374_aNI, Set<Integer>> it() {
        return this.latestCosmeticStoreIds;
    }

    public MutableBoolean iu() {
        return this.autoUpdatePlayerPetSkin;
    }

    public MutableBoolean iv() {
        return this.newlySub;
    }

    public C05295_gm iw() {
        return this.openDataPackEditor;
    }
}

