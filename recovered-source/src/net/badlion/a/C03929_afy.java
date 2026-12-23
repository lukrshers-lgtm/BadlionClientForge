/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03879_afA;
import net.badlion.a.C03881_afC;
import net.badlion.a.C03882_afD;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05224_fU;
import net.badlion.a.C05253_fx;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@C02754_aBY(bpX="3.5")
public class C03929_afy
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C03929_afy.class);
    private static final File bbG = new File(C05125_db.minecraft.UF(), "config/oofmod/sounds");
    @C02746_aBQ
    private final Map<C03881_afC, C03882_afD> killsoundSettings = new HashMap<C03881_afC, C03882_afD>();
    private final transient C03879_afA bbH = new C03879_afA();

    public C03929_afy() {
        super(C01883_LC.cW("OofMod"), C01883_LC.cW("Play custom sounds when you kill another player"), false, C02618_Yw.HYPIXEL, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(133, 128);
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Created by powns")).a(C02617_Yv.N03516_a.YOUTUBE, "https://www.youtube.com/pownsdev").a(C02617_Yv.N03516_a.TWITTER, "https://twitter.com/P0WNS"));
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        if (!bbG.exists()) {
            bbG.mkdirs();
        }
        Arrays.stream(C03881_afC.values()).map(C03882_afD::new).forEach(c03882_afD -> this.killsoundSettings.putIfAbsent(c03882_afD.axB(), (C03882_afD)c03882_afD));
        this.killsoundSettings.values().forEach(C03882_afD::axI);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.ENTITY_ADDED);
        this.registerEvent(C06391_a.PLAYER_HIT_ENTITY);
        this.registerEvent(C06391_a.TITLE_EVENT);
        super.init();
    }

    @Override
    public void reset() {
        this.killsoundSettings.values().forEach(C03882_afD::reset);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        this.killsoundSettings.values().forEach(C03882_afD::axI);
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        c02587_YR.a(C01883_LC.b("Open Sounds Folder", new Object[0]), () -> C05125_db.minecraft.k(bbG));
        for (Map.Entry<C03881_afC, C03882_afD> entry : this.killsoundSettings.entrySet()) {
            C03881_afC c03881_afC = entry.getKey();
            String string = c03881_afC.getDisplayName();
            String string2 = c03881_afC.getDescription();
            C03882_afD c03882_afD = entry.getValue();
            C02587_YR c02587_YR2 = c02587_YR.b(C01883_LC.b("{0} Sound Settings", string), C05272_gP.vT);
            if (string2 != null) {
                c02587_YR2.fh(string2);
            }
            c02587_YR2.a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Enabled", new Object[0]), c03882_afD.getEnabled()));
            String string3 = C01883_LC.b("Selected Sound File", new Object[0]);
            c02587_YR2.a((C02584_YO<?, ?>)new C02654_Zf<String>(string3, c03882_afD.axF(), this.axx().toArray(new String[0]), c03882_afD::fU));
            c02587_YR2.a((C02584_YO<?, ?>)new C02661_Zm(C01883_LC.b("{0} Sound Volume", string), (c01764_Iq, f2) -> c03882_afD.axG().setValue(f2 - 20.0f), c03882_afD.axG().floatValue() + 20.0f, 1.0f, 50.0f, 1.0f));
        }
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05165_eO) {
            this.bbH.c((C05165_eO)event);
        } else if (event instanceof C05224_fU) {
            this.bbH.a((C05224_fU)event);
        } else if (event instanceof C05223_fT) {
            this.bbH.atQ();
        } else if (event instanceof C05172_eV) {
            this.bbH.a((C05172_eV)event);
        } else if (event instanceof C05253_fx) {
            this.bbH.a((C05253_fx)event);
        }
        super.onEvent(event);
    }

    public void a(C03881_afC c03881_afC) {
        InputStream inputStream;
        C03882_afD c03882_afD = this.killsoundSettings.get((Object)c03881_afC);
        if (c03882_afD == null) {
            LOGGER.info("Kill sound setting not found, this should not be possible!");
            return;
        }
        if (!c03882_afD.getEnabled().getValue().booleanValue()) {
            return;
        }
        if (this.axx().isEmpty()) {
            inputStream = C07072_x.getResourceAsStream("assets/minecraft/sounds/oof.wav");
        } else {
            try {
                inputStream = c03882_afD.axH();
            }
            catch (IOException iOException) {
                LOGGER.error("Could not open input stream", (Throwable)iOException);
                return;
            }
        }
        if (inputStream == null) {
            LOGGER.error("Could not find kill sound");
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(bufferedInputStream);){
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            FloatControl floatControl = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
            floatControl.setValue(c03882_afD.axG().getValue().floatValue() - 30.0f);
            clip.start();
        }
    }

    public C03879_afA axw() {
        return this.bbH;
    }

    private List<String> axx() {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add("oof.wav");
        for (File file : bbG.listFiles()) {
            String string = file.getName();
            if (!string.endsWith(".wav") || arrayList.contains(string)) continue;
            arrayList.add(file.getName());
        }
        return arrayList;
    }

    public C03882_afD axy() {
        return this.killsoundSettings.get((Object)C03881_afC.PLAYER_KILL);
    }

    public C03882_afD axz() {
        return this.killsoundSettings.get((Object)C03881_afC.BEDWARS_WIN);
    }

    public static C03929_afy axA() {
        return C05125_db.getInstance().getActiveModProfile().getOofMod();
    }
}

