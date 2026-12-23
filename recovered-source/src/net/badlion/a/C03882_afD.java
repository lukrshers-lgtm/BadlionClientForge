/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03881_afC;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03882_afD {
    private static final Logger LOGGER = LogManager.getLogger(C03882_afD.class);
    @C02746_aBQ
    private final MutableBoolean enabled = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableFloat soundVolume = new MutableFloat(-10.0f);
    @C02746_aBQ
    private String selectedKillSoundName = "";
    @C02746_aBQ
    private C03881_afC hitType;
    private transient File bbR;

    public C03882_afD() {
        this(null);
    }

    public C03882_afD(C03881_afC c03881_afC) {
        if (c03881_afC != null) {
            this.hitType = c03881_afC;
        }
        this.fV(this.selectedKillSoundName);
    }

    public String axF() {
        return this.selectedKillSoundName;
    }

    public void fU(String string) {
        this.selectedKillSoundName = string;
        this.fV(string);
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public MutableFloat axG() {
        return this.soundVolume;
    }

    public InputStream axH() {
        File file = this.bbR;
        if (file != null) {
            try {
                return new FileInputStream(file);
            }
            catch (IOException iOException) {
                this.selectedKillSoundName = "oof.wav";
                this.bbR = null;
                throw iOException;
            }
        }
        try {
            return C07072_x.getResourceAsStream("assets/minecraft/sounds/oof.wav");
        }
        catch (Exception exception) {
            LOGGER.error(exception.getMessage(), (Throwable)exception);
            return null;
        }
    }

    public C03881_afC axB() {
        return this.hitType;
    }

    public void reset() {
        this.enabled.setValue(true);
        this.soundVolume.setValue(-10.0f);
        this.fV("");
    }

    public void axI() {
        this.fV(this.selectedKillSoundName);
    }

    private void fV(String string) {
        if (string.isEmpty()) {
            string = "oof.wav";
            this.selectedKillSoundName = "oof.wav";
        }
        String string2 = "config/oofmod/sounds/" + string;
        File file = new File(C05125_db.minecraft.UF(), string2);
        if (!file.exists() || string.equals("oof.wav")) {
            this.selectedKillSoundName = "oof.wav";
            this.bbR = null;
            return;
        }
        this.bbR = new File(C05125_db.minecraft.UF(), string2);
    }
}

