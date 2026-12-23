/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02433_VW;
import net.badlion.a.C02529_XM;
import net.badlion.a.C02530_XN;
import net.badlion.a.C02531_XO;
import net.badlion.a.C02532_XP;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C02528_XL {
    private static final Logger LOGGER = LogManager.getLogger(C02528_XL.class);
    private static final Executor aqO = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Screenshot Thread").build());
    private static final AtomicBoolean aPL = new AtomicBoolean(false);

    public abstract void a(File var1, String var2, int var3, int var4, C02433_VW var5, boolean var6);

    public void s(String string, String string2) {
        C05125_db.jp.b(new C02529_XM(this, string, string2), 0L);
    }

    public boolean eJ(String string) {
        String[] stringArray = string.split(" ");
        switch (stringArray[0].replace("/", "")) {
            case "deletescreenshot": {
                if (stringArray.length == 2) {
                    this.eK(stringArray[1]);
                }
                return true;
            }
            case "uploadscreenshot": {
                if (stringArray.length == 2) {
                    this.eL(stringArray[1]);
                }
                return true;
            }
            case "tweetscreenshot": {
                if (stringArray.length == 2) {
                    this.eM(stringArray[1]);
                }
                return true;
            }
            case "copyscreenshot": {
                if (stringArray.length == 2) {
                    this.eN(stringArray[1]);
                }
                return true;
            }
        }
        return false;
    }

    public void eK(String string) {
        try {
            File file = this.eO(string);
            if (file != null) {
                if (file.delete()) {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Success", new Object[0])).lN(C01883_LC.b("Deleted screenshot: {0}", string)).a(C03056_aHI.N04018_a.SUCCESS).aC(3000L).byT());
                } else {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Couldn't delete screenshot: {0}", string)).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void eL(String string) {
        try {
            if (!aPL.compareAndSet(false, true)) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Warning", new Object[0])).lN(C01883_LC.b("You are already uploading an image.", new Object[0])).a(C03056_aHI.N04018_a.WARNING).aC(3000L).byT());
                return;
            }
            File file = this.eO(string);
            if (file != null) {
                aqO.execute(new C02530_XN(this, file));
            } else {
                aPL.set(false);
            }
        }
        catch (Exception exception) {
            aPL.set(false);
        }
    }

    public void eM(String string) {
        try {
            if (!aPL.compareAndSet(false, true)) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Warning", new Object[0])).lN(C01883_LC.b("You are already uploading an image.", new Object[0])).a(C03056_aHI.N04018_a.WARNING).aC(3000L).byT());
                return;
            }
            File file = this.eO(string);
            if (file != null) {
                aqO.execute(new C02531_XO(this, file, string));
            } else {
                aPL.set(false);
            }
        }
        catch (Exception exception) {
            aPL.set(false);
        }
    }

    public void eN(String string) {
        try {
            File file = this.eO(string);
            if (file != null) {
                aqO.execute(new C02532_XP(this, file, string));
            }
        }
        catch (Exception exception) {
            LOGGER.info("Unable to copy image: " + string);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Could not copy screenshot {0}", string)).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
        }
    }

    private JsonElement m(File file) {
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Uploading image...", new Object[0])).lN(C01883_LC.b("Your image is uploading.", new Object[0])).a(C03056_aHI.N04018_a.INFO).aC(3000L).byT());
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", file.getName());
        jsonObject.addProperty("path", file.toString());
        jsonObject.addProperty("type", "screenshot");
        String string = C05125_db.getInstance().getWrapper().uploadImage(jsonObject.toString());
        return new JsonParser().parse(string);
    }

    private File eO(String string) {
        File[] fileArray;
        File file = new File(C05125_db.minecraft.UF(), "screenshots");
        file.mkdir();
        if (!file.isFile() && file.isDirectory() && (fileArray = file.listFiles()) != null) {
            for (File file2 : fileArray) {
                if (!file2.getName().equalsIgnoreCase(string)) continue;
                return file2;
            }
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Could not find screenshot: {0}", string)).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
        return null;
    }

    static /* synthetic */ JsonElement a(C02528_XL c02528_XL, File file) {
        return c02528_XL.m(file);
    }

    static /* synthetic */ AtomicBoolean akj() {
        return aPL;
    }

    static /* synthetic */ Logger LC() {
        return LOGGER;
    }
}

