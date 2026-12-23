/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01343_At;
import net.badlion.a.C01739_IR;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02581_YL;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C03000_aGF;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05294_gl;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06951_ak;
import net.badlion.clientcommon.util.C07008_bo;
import org.jetbrains.annotations.Nullable;

public interface C02613_Yr
extends C05294_gl {
    public String getName();

    public String getDescriptor();

    public List<String> getNames();

    public String getDescription();

    public String getDisplayName();

    public void onEvent(Event var1, C04045_aiH.N05172_a var2);

    public void onEvent(Event var1);

    public C04905_ayT getSection();

    public Set<C02581_YL> getModTags();

    public Set<C02618_Yw> getModFilters();

    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR var1, float var2);

    public void reset();

    public void init();

    public boolean isShowInModslist();

    public void registerEvent(C06391_a var1);

    public boolean isEventRegistered(C06391_a var1);

    public void handleDisallowedMods(C03000_aGF var1);

    public void setForceDisabled(boolean var1);

    public void setForceEnabled(boolean var1);

    public void handleForce(String var1, boolean var2);

    public int getZIndex();

    public boolean isCurrentlyEnabled();

    public boolean isEnabled();

    public void setEnabled(boolean var1);

    public void toggle();

    public boolean isChanged();

    public C06935_aU getIconDimension();

    public C02474_WK getIconTexture();

    public String getIconTextureKey();

    public boolean isFavorite();

    public void setFavorite(boolean var1);

    public boolean isForceDisabled();

    public boolean isForceEnabled();

    public String getForceReason();

    public String getWikiUrl();

    public List<C02617_Yv> getModCredits();

    public boolean isImplemented();

    public void clearEvents();

    public void handleModServerSetting(String var1, JsonElement var2, boolean var3);

    public void resetModServerSettings();

    public void setSupportsDisableInF3(boolean var1);

    public boolean doesSupportDisableInF3();

    public C06951_ak getDisableInF3();

    public String getCurrentOptionsKey();

    public boolean isForceAdded();

    public boolean isModAdded();

    public boolean hasModOptions();

    public void setModAdded(boolean var1);

    public C02613_Yr getParentMod();

    public void setDisabled();

    public C01343_At.N02094_a getCustomBackButtonCallback();

    public C07008_bo getCategory();

    public boolean isSupportingModSquareSizes();

    @Nullable
    default public C06223_yM anA() {
        return null;
    }
}

