/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.Reader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Semaphore;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04193_akx;
import net.badlion.a.C04359_aoD;
import net.badlion.a.C04378_aoW;
import net.badlion.a.C04468_aqG;
import net.badlion.a.C04606_asm;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PersistentValuesManager {
    private static final Logger LOGGER = LogManager.getLogger(PersistentValuesManager.class);
    private final File file;
    private a blt;
    private transient boolean blu;
    private transient Semaphore blv = new Semaphore(1);

    public PersistentValuesManager() {
        this.file = new File(C05125_db.minecraft.UF() + "/config", "skyblockaddons_persistent.cfg");
        this.load();
    }

    private void load() {
        if (this.file.isFile()) {
            a a2 = null;
            try (BufferedReader bufferedReader = C07072_x.w(this.file);){
                a2 = (a)C05125_db.iR.fromJson((Reader)bufferedReader, a.class);
            }
            catch (Exception exception) {
                LOGGER.error("Failed to load SkyblockAddons persistent values : " + exception.getMessage(), (Throwable)exception);
            }
            if (a2 == null) {
                a2 = new a();
            }
            this.blt = a2;
        } else {
            this.blt = new a();
        }
    }

    public void save() {
        if (!C05125_db.minecraft.isMainThread()) {
            C05125_db.jp.m(this::save);
            return;
        }
        if (!this.blv.tryAcquire()) {
            this.blu = true;
            return;
        }
        this.blu = false;
        String string = C05125_db.iR.toJson((Object)this.blt);
        C05125_db.jp.l(() -> {
            try {
                this.gK(string);
            }
            finally {
                this.blv.release();
            }
            C05125_db.jp.m(() -> {
                if (this.blu) {
                    this.save();
                }
            });
        });
    }

    public void aFe() {
        try {
            this.blv.acquire();
        }
        catch (InterruptedException interruptedException) {
            return;
        }
        this.blu = false;
        try {
            this.gK(C05125_db.iR.toJson((Object)this.blt));
        }
        finally {
            this.blv.release();
        }
    }

    private void gK(String string) {
        File file = this.file.getParentFile();
        if (!file.isDirectory() && !file.mkdirs()) {
            LOGGER.error("Failed to create SkyblockAddons persistent values directory : " + this.file.getAbsolutePath());
            return;
        }
        try (BufferedWriter bufferedWriter = C07072_x.v(this.file);){
            bufferedWriter.write(string);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to save SkyblockAddons persistent values : " + exception.getMessage(), (Throwable)exception);
        }
    }

    public a aFf() {
        return this.blt;
    }

    @C02746_aBQ
    @C02744_aBO
    public static class SkyblockProfileKey {
        private final UUID playerUUID;
        private final String profileName;

        public SkyblockProfileKey(UUID uUID, String string) {
            this.playerUUID = uUID;
            this.profileName = string;
        }

        private static SkyblockProfileKey getCurrentKey() {
            UUID uUID = C05125_db.minecraft.lT().getPlayerUUID();
            String string = C04083_ait.bhB.getProfileName();
            return new SkyblockProfileKey(uUID, string);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof SkyblockProfileKey)) {
                return false;
            }
            SkyblockProfileKey skyblockProfileKey = (SkyblockProfileKey)object;
            return Objects.equals(this.playerUUID, skyblockProfileKey.playerUUID) && Objects.equals(this.profileName, skyblockProfileKey.profileName);
        }

        public int hashCode() {
            return Objects.hash(this.playerUUID, this.profileName);
        }
    }

    @C02744_aBO
    public static class a {
        public int kills;
        public int totalKills;
        public int summoningEyeCount;
        private Map<UUID, b> zealotKillsMap = new HashMap<UUID, b>();
        private final Map<SkyblockProfileKey, b> zealotKillsMapNew = new HashMap<SkyblockProfileKey, b>();
        private Map<SkyblockProfileKey, Map<C04606_asm, Integer>> essenceCounts = new HashMap<SkyblockProfileKey, Map<C04606_asm, Integer>>();
        public C04378_aoW slayerData = new C04378_aoW();
        public C04193_akx dragonTracker = new C04193_akx();
        public Map<UUID, C04359_aoD> skyblockSkillsToUUID = new HashMap<UUID, C04359_aoD>();
        public Map<String, Integer> swordKillsTracker = new HashMap<String, Integer>();
        public int oresMined = 0;
        public int seaCreaturesKilled = 0;
        public int greenJerryBoxes = 0;
        public int blueJerryBoxes = 0;
        public int purpleJerryBoxes = 0;
        public int goldenJerryBoxes = 0;
        public long lastJerryBoxTime = 0L;
        public Map<String, List<C04468_aqG>> storageGuiInventories = new HashMap<String, List<C04468_aqG>>();

        public C04359_aoD y(UUID uUID) {
            C04359_aoD c04359_aoD = this.skyblockSkillsToUUID.get(uUID);
            if (c04359_aoD == null) {
                c04359_aoD = new C04359_aoD();
                this.skyblockSkillsToUUID.put(uUID, c04359_aoD);
            }
            return c04359_aoD;
        }

        public C04359_aoD aFg() {
            return this.y(C05125_db.minecraft.lT().getPlayerUUID());
        }

        public b z(UUID uUID) {
            b b2 = this.zealotKillsMap.get(uUID);
            SkyblockProfileKey skyblockProfileKey = SkyblockProfileKey.getCurrentKey();
            if (b2 != null) {
                this.zealotKillsMapNew.put(skyblockProfileKey, b2);
                this.zealotKillsMap.clear();
            }
            return this.zealotKillsMapNew.get(skyblockProfileKey);
        }

        public void aFh() {
            this.zealotKillsMap.clear();
            this.zealotKillsMapNew.computeIfPresent(SkyblockProfileKey.getCurrentKey(), (skyblockProfileKey, b2) -> new b());
        }

        public void a(b b2) {
            this.zealotKillsMapNew.put(SkyblockProfileKey.getCurrentKey(), b2);
        }

        public Map<C04606_asm, Integer> aFi() {
            SkyblockProfileKey skyblockProfileKey2 = SkyblockProfileKey.getCurrentKey();
            if (this.essenceCounts == null) {
                this.essenceCounts = new HashMap<SkyblockProfileKey, Map<C04606_asm, Integer>>();
            }
            return this.essenceCounts.computeIfAbsent(skyblockProfileKey2, skyblockProfileKey -> new HashMap());
        }
    }

    @C02744_aBO
    public static class b {
        public int kills = 0;
        public int totalKills = 0;
        public int summoningEyeCount = 0;

        public b() {
        }

        public b(int n, int n2, int n3) {
            this.kills = n;
            this.totalKills = n2;
            this.summoningEyeCount = n3;
        }
    }
}

