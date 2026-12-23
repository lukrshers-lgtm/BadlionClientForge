/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import java.io.File;
import java.io.FileInputStream;
import net.badlion.a.C02596_Ya;
import net.badlion.a.C03198_aJs;
import net.badlion.a.C03199_aJt;
import net.badlion.a.C03200_aJu;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06965_ay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.SaveFormatComparator;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;

public class C03531_aQG
implements C02596_Ya {
    private final String fileName;
    private final String displayName;
    private final long cXx;
    private final long cXy;
    private final boolean cXz;
    private final int cXA;
    private final boolean cXB;
    private final boolean cXC;
    private final int position;
    private final long bjE;

    public C03531_aQG(SaveFormatComparator saveFormatComparator, int n) {
        this.fileName = saveFormatComparator.getFileName();
        this.displayName = saveFormatComparator.getDisplayName();
        this.cXx = saveFormatComparator.getLastTimePlayed();
        this.cXy = saveFormatComparator.getSizeOnDisk();
        this.cXz = saveFormatComparator.requiresConversion();
        this.cXA = saveFormatComparator.getEnumGameType().getID();
        this.cXB = saveFormatComparator.isHardcoreModeEnabled();
        this.cXC = saveFormatComparator.getCheatsEnabled();
        this.position = n;
        this.bjE = C06965_ay.mu(this.fileName);
    }

    @Override
    public int amG() {
        return this.cXA;
    }

    @Override
    public Object amH() {
        return this.bJN().getGeneratorOptions();
    }

    @Override
    public long amI() {
        return this.bJN().getSeed();
    }

    @Override
    public boolean amJ() {
        return this.bJN().isMapFeaturesEnabled();
    }

    @Override
    public boolean amK() {
        return this.bJN().areCommandsAllowed();
    }

    @Override
    public C03198_aJs amL() {
        EnumDifficulty enumDifficulty = this.bJN().getDifficulty();
        return enumDifficulty == null ? null : C03198_aJs.valueOf(enumDifficulty.name());
    }

    @Override
    public C03199_aJt amM() {
        return this.bJN().isHardcoreModeEnabled() ? C03199_aJt.HARDCORE : C03199_aJt.valueOf(this.bJN().getGameType().name());
    }

    @Override
    public C03200_aJu amN() {
        return C03200_aJu.getTypeFromMcName(this.bJN().getTerrainType().getWorldTypeName());
    }

    @Override
    public long amO() {
        return this.cXx;
    }

    @Override
    public long getSizeOnDisk() {
        return this.cXy;
    }

    @Override
    public String getDisplayName() {
        return this.displayName;
    }

    @Override
    public String getFileName() {
        return this.fileName;
    }

    @Override
    public boolean amP() {
        return this.cXC;
    }

    @Override
    public boolean isHardcore() {
        return this.cXB;
    }

    @Override
    public boolean isRequiresConversion() {
        return this.cXz;
    }

    @Override
    public void amQ() {
    }

    @Override
    public void dC(String string) {
        Minecraft.getMinecraft().getSaveLoader().renameWorld(this.fileName, string);
    }

    @Override
    public void amR() {
    }

    @Override
    public void amS() {
    }

    @Override
    public void amT() {
    }

    @Override
    public void amU() {
    }

    @Override
    public void amV() {
    }

    @Override
    public boolean amW() {
        String string = this.fileName;
        if (string == null) {
            string = "World" + this.position;
        }
        String string2 = this.displayName;
        if (StringUtils.isEmpty((CharSequence)string)) {
            string2 = I18n.format("selectWorld.world", new Object[0]) + " " + (this.position + 1);
        }
        if (string2 == null) {
            string2 = "World" + this.position;
        }
        if (Minecraft.getMinecraft().getSaveLoader().canLoadWorld(string)) {
            Minecraft.getMinecraft().launchIntegratedServer(string, string2, null);
            return true;
        }
        return false;
    }

    @Override
    public void flushCache() {
        Minecraft.getMinecraft().getSaveLoader().flushCache();
    }

    @Override
    public void delete() {
        Minecraft.getMinecraft().getSaveLoader().deleteWorldDirectory(this.fileName);
    }

    @Override
    public String getVersion() {
        File file;
        File file2 = new File(C05125_db.minecraft.UF(), "saves");
        if (file2.exists() && (file = new File(file2, this.fileName + "/level.dat")).exists()) {
            try {
                NBTTagCompound nBTTagCompound;
                NBTTagCompound nBTTagCompound2;
                NBTTagCompound nBTTagCompound3 = CompressedStreamTools.readCompressed(new FileInputStream(file));
                if (nBTTagCompound3.hasKey("Data") && (nBTTagCompound2 = nBTTagCompound3.getCompoundTag("Data")).hasKey("Version") && (nBTTagCompound = nBTTagCompound2.getCompoundTag("Version")).hasKey("Name")) {
                    return nBTTagCompound.getString("Name");
                }
            }
            catch (Exception exception) {
                LogManager.getLogger().catching((Throwable)exception);
            }
        }
        return "Unknown";
    }

    @Override
    public long getCreationTime() {
        return this.bjE;
    }

    private WorldInfo bJN() {
        ISaveHandler iSaveHandler = Minecraft.getMinecraft().getSaveLoader().getSaveLoader(this.fileName, false);
        return iSaveHandler.loadWorldInfo();
    }
}

