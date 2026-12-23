/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import net.badlion.a.C01343_At;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02581_YL;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03000_aGF;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06951_ak;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07008_bo;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C02615_Yt
implements C02613_Yr {
    private static final Logger LOGGER = LogManager.getLogger(C02615_Yt.class);
    protected transient C02402_Us gameInstance;
    protected transient String name;
    protected transient List<String> names = new ArrayList<String>();
    protected transient String description;
    private transient Future<?> reloadingFuture;
    private transient boolean forceDisabled = false;
    private transient boolean forceEnabled = false;
    private transient String forceReason = "";
    private final transient boolean enableDefault;
    private transient boolean shouldUseSettingsCategorySquares;
    private transient String currentCategoryShown = "";
    @C02746_aBQ
    private boolean favorite;
    @C02746_aBQ
    private boolean enabled;
    @C02746_aBQ
    protected int zIndex = 100;
    @Deprecated
    @C02746_aBQ
    private double fontOffset;
    @C02746_aBQ
    private boolean blcLiteModAdded = false;
    protected transient boolean forceAddMod = false;
    protected transient int index;
    protected transient C06935_aU iconDimension;
    protected transient C02474_WK iconTexture;
    protected transient String iconTextureKey;
    protected transient boolean forceNoLiteIcon = false;
    protected transient boolean hasModOptions = true;
    public transient int offsetX;
    public transient int offsetY;
    private final transient C06966_az changed = new C06966_az(false);
    private transient boolean showInModslist = true;
    private transient String wikiUrl = null;
    private final transient List<C02617_Yv> modCredits = new ArrayList<C02617_Yv>();
    private final transient Set<C02581_YL> modTags = new HashSet<C02581_YL>();
    private final transient Set<C02618_Yw> modFilters = new HashSet<C02618_Yw>();
    private transient C04905_ayT section;
    private transient boolean implemented = true;
    private final transient Set<C06391_a> registeredEvents = EnumSet.noneOf(C06391_a.class);
    private transient boolean eventsRegistered = false;
    private transient boolean supportsDisableInF3 = true;
    private transient C07049_cx<?> refreshSettingsPageCallback;
    @C02746_aBQ
    protected Set<String> toggledCategories;
    @C02746_aBQ
    private C06951_ak disableInF3 = new C06951_ak(false);

    public C02615_Yt(String string, String string2, boolean bl, C02618_Yw ... c02618_YwArray) {
        this(string, string2, bl, false, c02618_YwArray);
    }

    public C02615_Yt(String string, String string2, boolean bl, boolean bl2, C02618_Yw ... c02618_YwArray) {
        this.name = string;
        this.description = string2;
        this.enabled = bl;
        this.enableDefault = bl;
        this.shouldUseSettingsCategorySquares = bl2;
        this.names.add(this.name);
        this.iconDimension = new C06935_aU(50, 50);
        this.modFilters.addAll(Arrays.asList(c02618_YwArray));
        if (!C06681_bF.class.equals(this.getClass().getSuperclass()) && !C06637_aO.class.equals(this.getClass().getSuperclass())) {
            this.setSupportsDisableInF3(false);
        }
    }

    @Override
    public Set<C02581_YL> getModTags() {
        return this.modTags;
    }

    @Override
    public Set<C02618_Yw> getModFilters() {
        return this.modFilters;
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
    }

    @Override
    public C04905_ayT getSection() {
        return this.section;
    }

    public void setSection(C04905_ayT c04905_ayT) {
        c04905_ayT.s(this);
        this.section = c04905_ayT;
    }

    @Override
    public void init() {
        this.gameInstance = C05125_db.minecraft;
        this.getDisableInF3().ao(C05125_db.getInstance().getWrapper().getActiveModProfile().getHideModsInF3());
    }

    public void setShowInModslist(boolean bl) {
        this.showInModslist = bl;
    }

    @Override
    public boolean isShowInModslist() {
        return this.showInModslist;
    }

    @Override
    public void registerEvent(C06391_a c06391_a) {
        if (!this.registeredEvents.add(c06391_a)) {
            return;
        }
        if (this.isEnabled()) {
            this.getActiveModProfile().registerEvent(this, c06391_a);
            this.eventsRegistered = true;
        }
    }

    @Override
    public boolean isEventRegistered(C06391_a c06391_a) {
        return this.registeredEvents.contains((Object)c06391_a);
    }

    @Override
    public void handleDisallowedMods(C03000_aGF c03000_aGF) {
        if (c03000_aGF != null) {
            if (c03000_aGF.Tx()) {
                this.forceDisabled = true;
            }
        } else {
            this.forceDisabled = false;
        }
    }

    @Override
    public void setForceDisabled(boolean bl) {
        this.forceDisabled = bl;
    }

    @Override
    public void setForceEnabled(boolean bl) {
        this.forceEnabled = bl;
    }

    public void setForceReason(String string) {
        this.forceReason = string;
    }

    @Override
    public void handleForce(String string, boolean bl) {
        AccessibleObject accessibleObject = null;
        Class<C02615_Yt> clazz = this.getClass();
        while (accessibleObject == null) {
            try {
                accessibleObject = clazz.getDeclaredField(string);
            }
            catch (NoSuchFieldException noSuchFieldException) {
                if (clazz.isAssignableFrom(C02615_Yt.class)) {
                    LOGGER.debug("Failed to force {} for mod {}", (Object)string, (Object)this.getName());
                    return;
                }
                clazz = clazz.getSuperclass();
            }
        }
        accessibleObject.setAccessible(true);
        try {
            C06966_az c06966_az = (C06966_az)((Object)((Field)accessibleObject).get(this));
            if (c06966_az.getForceReason() == null) {
                c06966_az.Z(bl);
            }
        }
        catch (Exception exception) {
            LOGGER.debug("Failed to setForce {} for mod {}", (Object)string, (Object)this.getName(), (Object)exception);
        }
    }

    public void setZIndex(int n) {
        this.zIndex = n;
    }

    @Override
    public int getZIndex() {
        return this.zIndex;
    }

    @Override
    public boolean isCurrentlyEnabled() {
        return this.enabled;
    }

    @Override
    @C02746_aBQ
    public boolean isEnabled() {
        return !this.isForceDisabled() && (this.enabled || this.isForceEnabled());
    }

    @Override
    public void setEnabled(boolean bl) {
        boolean bl2 = this.enabled;
        if (!bl && this.eventsRegistered) {
            for (C06391_a c06391_a : this.registeredEvents) {
                this.getActiveModProfile().unregisterEvent(this, c06391_a);
            }
            this.eventsRegistered = false;
        } else if (bl && !this.eventsRegistered) {
            for (C06391_a c06391_a : this.registeredEvents) {
                this.getActiveModProfile().registerEvent(this, c06391_a);
            }
            this.eventsRegistered = true;
        }
        this.enabled = bl;
        if (bl2 != bl) {
            C05125_db.jn.clearCache();
        }
    }

    @Override
    public void toggle() {
        this.setEnabled(!this.isEnabled());
    }

    @Override
    public boolean isChanged() {
        return this.changed.isTrue();
    }

    public void setChanged(boolean bl) {
        this.changed.setValue(bl);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        return new LinkedHashMap();
    }

    @Override
    public void reset() {
        this.getDisableInF3().hA(C05125_db.getInstance().getWrapper().getActiveModProfile().getHideModsInF3().getValue());
        this.refreshSettingsPage();
    }

    public void refreshSettingsPage() {
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        if (c05656_nc instanceof C05656_nc) {
            c05656_nc.d(this);
        }
    }

    protected <T> C07049_cx<T> refreshSettingsPageCallback() {
        if (this.refreshSettingsPageCallback == null) {
            this.refreshSettingsPageCallback = object -> this.refreshSettingsPage();
        }
        return this.refreshSettingsPageCallback;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getDescriptor() {
        C02615_Yt c02615_Yt = this.getParentMod();
        if (c02615_Yt != null) {
            return c02615_Yt.getDescriptor();
        }
        return this.name.replaceAll(" ", "_").toLowerCase(Locale.ROOT);
    }

    @Override
    public List<String> getNames() {
        return this.names;
    }

    @Override
    public String getDescription() {
        return C01883_LC.translate(this.description, new Object[0]);
    }

    @Override
    public String getDisplayName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    @Override
    public void onEvent(Event event, C04045_aiH.N05172_a n05172_a) {
        if (n05172_a == C04045_aiH.N05172_a.MEDIUM) {
            this.onEvent(event);
        }
    }

    @Override
    public void onEvent(Event event) {
    }

    @Override
    public C06935_aU getIconDimension() {
        return this.iconDimension;
    }

    @Override
    public C02474_WK getIconTexture() {
        this.checkTextureKey();
        return this.iconTexture;
    }

    @Override
    public String getIconTextureKey() {
        this.checkTextureKey();
        return this.iconTextureKey;
    }

    @Override
    public boolean isFavorite() {
        return this.favorite;
    }

    @Override
    public void setFavorite(boolean bl) {
        this.favorite = bl;
    }

    @Override
    public boolean isForceDisabled() {
        return this.forceDisabled;
    }

    @Override
    public boolean isForceEnabled() {
        return this.forceEnabled;
    }

    @Override
    public String getForceReason() {
        return this.forceReason;
    }

    public void setWikiUrl(String string) {
        this.wikiUrl = string;
    }

    @Override
    public String getWikiUrl() {
        return this.wikiUrl;
    }

    @Override
    public List<C02617_Yv> getModCredits() {
        return this.modCredits;
    }

    public void addModCredits(C02617_Yv c02617_Yv) {
        this.modCredits.add(c02617_Yv);
    }

    public boolean isEnabledByDefault() {
        return this.enableDefault;
    }

    @Override
    public boolean isImplemented() {
        return this.implemented;
    }

    public void setImplemented(boolean bl) {
        this.implemented = bl;
    }

    @Override
    public void clearEvents() {
        this.registeredEvents.clear();
    }

    protected C02608_Ym getActiveModProfile() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile();
    }

    public void setDynamicallyEnabled() {
        this.getActiveModProfile().addDynamicallyEnabledMod(this);
    }

    @Override
    public void handleModServerSetting(String string, JsonElement jsonElement, boolean bl) {
    }

    @Override
    public void resetModServerSettings() {
    }

    @Override
    public void setSupportsDisableInF3(boolean bl) {
        this.supportsDisableInF3 = bl;
    }

    @Override
    public boolean doesSupportDisableInF3() {
        return this.supportsDisableInF3;
    }

    @Override
    public C06951_ak getDisableInF3() {
        return this.disableInF3;
    }

    public void setShouldUseSettingsCategorySquares(boolean bl) {
        this.shouldUseSettingsCategorySquares = bl;
    }

    public boolean isShouldUseSettingsCategorySquares() {
        return this.shouldUseSettingsCategorySquares;
    }

    public String getCurrentCategoryShown() {
        return this.currentCategoryShown;
    }

    public void setCurrentCategoryShown(String string) {
        this.currentCategoryShown = string;
    }

    public Set<String> getToggledCategories() {
        if (this.toggledCategories == null) {
            this.toggledCategories = new HashSet<String>();
            this.toggledCategories.add(C01883_LC.b("Advanced Settings", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("Glow", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("Blood", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("Customizer", new Object[0]));
        }
        return this.toggledCategories;
    }

    public static String getSinceVersion(Class<?> clazz) {
        try {
            String string = clazz.getAnnotation(C02754_aBY.class).bpX();
            if (!string.matches("(?!\\.)(\\d+(\\.\\d+)+)(?![\\d.])$")) {
                throw new IllegalArgumentException("@SinceVersion annotation for class " + clazz.getName() + " is not valid!");
            }
            return string;
        }
        catch (NullPointerException nullPointerException) {
            return null;
        }
    }

    public static String getSinceVersion(Field field) {
        try {
            String string = field.getAnnotation(C02754_aBY.class).bpX();
            if (!string.matches("(?!\\.)(\\d+(\\.\\d+)+)(?![\\d.])$")) {
                throw new IllegalArgumentException("@SinceVersion annotation for field " + field.getName() + " is not valid!");
            }
            return string;
        }
        catch (NullPointerException nullPointerException) {
            return null;
        }
    }

    public static Map<C06310_zu<?>, String> addOrSetCategory(Map<String, Map<C06310_zu<?>, String>> map, C02580_YK c02580_YK) {
        return C02615_Yt.addOrSetCategory(map, c02580_YK.getName());
    }

    public static Map<C06310_zu<?>, String> addOrSetCategory(Map<String, Map<C06310_zu<?>, String>> map, String string) {
        Map<C06310_zu<?>, String> map2 = map.get(string);
        if (map2 != null) {
            return map2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        map.put(string, linkedHashMap);
        return linkedHashMap;
    }

    @Override
    public String getCurrentOptionsKey() {
        if (!this.shouldUseSettingsCategorySquares) {
            return this.getName();
        }
        String string = this.getName();
        if (this.currentCategoryShown != null) {
            string = string + this.currentCategoryShown;
        }
        return string;
    }

    private void checkTextureKey() {
        if (this.iconTexture == null) {
            try {
                this.iconTexture = C05125_db.jd.dY(this.getIconPath());
                URL uRL = this.getClass().getResource("/assets/minecraft/" + this.iconTexture.ait());
                if (uRL != null) {
                    this.iconTextureKey = C05125_db.jl.ad("mod-icon-" + this.getName(), this.iconTexture.ait());
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    protected String getIconPath() {
        return "blc/textures/mod/menu/icon/" + this.name.replace(" ", "").toLowerCase(Locale.US) + ".png";
    }

    @Override
    public boolean isForceAdded() {
        return this.forceAddMod;
    }

    @Override
    public boolean isModAdded() {
        if (this.isEnabled() && !this.blcLiteModAdded) {
            this.blcLiteModAdded = true;
        }
        return this.forceAddMod || this.blcLiteModAdded;
    }

    @Override
    public boolean hasModOptions() {
        return this.hasModOptions;
    }

    @Override
    public void setModAdded(boolean bl) {
        this.blcLiteModAdded = bl;
    }

    @Override
    public C02615_Yt getParentMod() {
        return null;
    }

    @Override
    public void setDisabled() {
        this.setEnabled(false);
    }

    public void reloadTextures() {
        if (this.reloadingFuture == null || this.reloadingFuture.isDone()) {
            this.reloadingFuture = C05125_db.jg.cT();
        } else {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(this.getDisplayName()).lN(C01883_LC.b("Please wait for the current reload to finish.", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
        }
    }

    @Override
    public C01343_At.N02094_a getCustomBackButtonCallback() {
        return null;
    }

    @Override
    public C07008_bo getCategory() {
        return C05125_db.getInstance().getActiveModProfile().getModCategories().bCj().stream().filter(c07008_bo -> c07008_bo.bCq().contains(this)).findFirst().orElse(null);
    }

    @Override
    public boolean isSupportingModSquareSizes() {
        return false;
    }
}

