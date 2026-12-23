/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02741_aBL;
import net.badlion.a.C02742_aBM;
import net.badlion.a.C03257_aKy;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import net.badlion.a.C05136_dm;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;

@Deprecated
public class C02640_ZR
implements C05131_dh {
    public C02608_Ym aSJ;

    @Override
    public C02573_YD getModProfileManager() {
        return C05125_db.getInstance().getModProfileManager();
    }

    @Override
    public C02608_Ym getActiveModProfile() {
        return this.aSJ;
    }

    @Override
    public void setBacServers(List<C02741_aBL> list) {
    }

    @Override
    public String getAvailableProfiles(String string) {
        return null;
    }

    @Override
    public String refreshProfile(String string, String string2) {
        return null;
    }

    @Override
    public String loginProfile(String string, String string2, String string3) {
        return null;
    }

    @Override
    public String saveProfile(String string, String string2, String string3, String string4, String string5) {
        return null;
    }

    @Override
    public String deleteProfile(String string, String string2) {
        return null;
    }

    @Override
    public String disableCosmetic(String string) {
        return null;
    }

    @Override
    public String enableCosmetic(String string) {
        return null;
    }

    @Override
    public String disableCosmeticBulk(String string) {
        return null;
    }

    @Override
    public String enableCosmeticsBulk(String string) {
        return null;
    }

    @Override
    public String getAvailableCosmetics(String string) {
        return null;
    }

    @Override
    public String checkCosmeticsBulk(String string) {
        return null;
    }

    @Override
    public String getStoreItems() {
        return null;
    }

    @Override
    public String updateCosmetic(String string) {
        return null;
    }

    @Override
    public boolean Unlock(String string) {
        return false;
    }

    @Override
    public void verifyLogin(String string) {
    }

    @Override
    public String chatChangeColor(String string) {
        return null;
    }

    @Override
    public String chatGetPendingMessages() {
        return null;
    }

    @Override
    public String chatSendMessage(String string) {
        return null;
    }

    @Override
    public String chatModifyMessage(String string) {
        return null;
    }

    @Override
    public String chatFetchMessage(String string) {
        return null;
    }

    @Override
    public String chatSelectChannels(String string) {
        return null;
    }

    @Override
    public String chatMuteUser(String string) {
        return null;
    }

    @Override
    public String friendsGetPendingUpdates() {
        return null;
    }

    @Override
    public String friendsList(String string) {
        return null;
    }

    @Override
    public String friendsCheck(String string) {
        return null;
    }

    @Override
    public String friendsSettingsUpdate(String string) {
        return null;
    }

    @Override
    public String friendsStateChange(String string) {
        return null;
    }

    @Override
    public String getBACServers() {
        return null;
    }

    @Override
    public List<C02741_aBL> getBacServers() {
        return null;
    }

    @Override
    public String getWebPermissions() {
        return null;
    }

    @Override
    public String getMenu() {
        return null;
    }

    @Override
    public void sendClientToServerComparisonHash(String string, int n) {
    }

    @Override
    public void sendServerToClientComparisonHash(String string, int n) {
    }

    @Override
    public int doesServerHaveBACEnabled(String string, int n) {
        return 0;
    }

    @Override
    public String isServerBACEnabled(String string, int n) {
        return null;
    }

    @Override
    public String sendInitialHeartbeat(String string, int n, String string2) {
        return null;
    }

    @Override
    public boolean submitHash(String string, String string2) {
        return false;
    }

    @Override
    public String uploadImage(String string) {
        return null;
    }

    @Override
    public void updateConnectionStatus(String string) {
    }

    @Override
    public void sendClientAnalytics(String string) {
    }

    @Override
    public String getLevelHeadBulk(String string) {
        return null;
    }

    @Override
    public String getHypixelData(String string) {
        return null;
    }

    @Override
    public String getPendingSpotifyUpdate() {
        return null;
    }

    @Override
    public String spotifyRequest(String string) {
        return null;
    }

    @Override
    public boolean hasPerm(String string) {
        return false;
    }

    @Override
    public void sortMods() {
    }

    @Override
    public List<String> getPermissions() {
        return Collections.singletonList("");
    }

    @Override
    public String getBadlionUsername() {
        return null;
    }

    @Override
    public UUID getBadlionUUID() {
        return null;
    }

    @Override
    public String getBadlionPath() {
        return null;
    }

    @Override
    public C02742_aBM getBuildType() {
        return null;
    }

    @Override
    public void checkResourcePacks() {
    }

    @Override
    public String getCurrentConnection() {
        return null;
    }

    @Override
    public boolean shouldDisplayResourcePackWarning() {
        return false;
    }

    @Override
    public void setDisplayedResourcePackWarning(boolean bl) {
    }

    @Override
    public boolean hasDisplayedResourcePackWarning() {
        return false;
    }

    @Override
    public void hideResourcePackWarning() {
    }

    @Override
    public boolean isOneShotStat(C02555_Xm c02555_Xm) {
        return false;
    }

    @Override
    public ArrayList oneShotStatFormattedStringList(C02555_Xm c02555_Xm) {
        return null;
    }

    @Override
    public String minecraftVersionString() {
        return null;
    }

    @Override
    public void openRealmsMenu() {
    }

    @Override
    public String playCosmetic(String string) {
        return null;
    }

    @Override
    public String sendPlayerUpdate(String string) {
        return null;
    }

    @Override
    public String getPendingPlayerUpdate() {
        return null;
    }

    @Override
    public int initMumble() {
        return 0;
    }

    @Override
    public int updateMumbleContext(String string, String string2) {
        return 0;
    }

    @Override
    public int updateMumblePosition(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        return 0;
    }

    @Override
    public String getBlcVersion() {
        return null;
    }

    @Override
    public String getCurrentPremiumConnection() {
        return null;
    }

    @Override
    public void setCurrentPremiumConnection(String string) {
    }

    @Override
    public String getCurrentIp() {
        return null;
    }

    @Override
    public void setCurrentIp(String string) {
    }

    @Override
    public String getConnectingHostname() {
        return null;
    }

    @Override
    public void setConnectingHostname(String string) {
    }

    @Override
    public boolean isPremium() {
        return false;
    }

    @Override
    public void setPremium(boolean bl) {
    }

    @Override
    public String contactOnlineResourcePacks(String string) {
        return null;
    }

    @Override
    public int getShaderIndex() {
        return 0;
    }

    @Override
    public void setShaderIndex(int n) {
    }

    @Override
    public void loadShader(C02474_WK c02474_WK) {
    }

    @Override
    public String createOrUpdateModProfile(String string) {
        return null;
    }

    @Override
    public String getModProfiles(String string) {
        return null;
    }

    @Override
    public String browseModProfiles(String string) {
        return null;
    }

    @Override
    public String trackModProfileDownload(String string) {
        return null;
    }

    @Override
    public String openFileSelector(int n) {
        return null;
    }

    @Override
    public String getSkins(String string) {
        return null;
    }

    @Override
    public C05136_dm getGlData() {
        return null;
    }

    @Override
    public String setCursor(String string) {
        return null;
    }

    @Override
    public void crashData(String string) {
    }

    @Override
    public boolean hasLoadedSettings() {
        return false;
    }

    @Override
    public String copyImage(String string) {
        return null;
    }

    @Override
    public String loginMicrosoftProfile() {
        return null;
    }

    @Override
    public void cancelLoginMicrosoftProfile() {
    }

    @Override
    public void closeLoginPopup(boolean bl) {
    }

    @Override
    public void suggestCommand(String string) {
    }

    @Override
    public String getVersionName() {
        return null;
    }

    @Override
    public C03257_aKy getHypixelApiLoader() {
        return null;
    }

    @Override
    public void handleFullScreen() {
    }

    @Override
    public String searchDataPacks(String string) {
        return null;
    }

    @Override
    public String incrementPackStat(String string) {
        return null;
    }

    @Override
    public String sendStreamsMessage(String string) {
        return null;
    }

    @Override
    public String getStreamsMessage() {
        return null;
    }

    @Override
    public ByteBuffer[] loadResource(ByteBuffer byteBuffer, AVIFInfo aVIFInfo) {
        return null;
    }

    @Override
    public void deleteResource(ByteBuffer byteBuffer) {
    }
}

