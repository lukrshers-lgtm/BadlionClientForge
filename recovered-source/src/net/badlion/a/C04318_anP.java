/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04311_anI;
import net.badlion.a.C04314_anL;
import net.badlion.a.C04317_anO;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04574_asG;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C04318_anP {
    private static final Logger LOGGER = LogManager.getLogger(C04318_anP.class);
    private String displayName = "";
    private C04317_anO bCp;
    private float bCq = 0.0f;
    private Pair<Float, C04314_anL.N05483_a> bCr;
    private String bCs = "";
    private float bCt = 0.0f;
    private boolean bCu;
    private final C04574_asG bCv;
    private C04574_asG bCw;
    private UUID uuid;
    private String uniqueId;
    private String skin;
    private C02444_Vh stack;

    public C04318_anP(C04574_asG c04574_asG, @NotNull C04317_anO c04317_anO, boolean bl, float f2, String string, String string2, UUID uUID, String string3, C02444_Vh c02444_Vh) {
        this.bCv = c04574_asG;
        this.bCw = c04574_asG;
        this.displayName = c04317_anO.getName();
        this.bCu = bl;
        this.bCq = f2;
        this.bCp = c04317_anO;
        this.uuid = uUID;
        this.uniqueId = string3;
        this.skin = string2;
        this.stack = c02444_Vh;
    }

    private void ik(String string) {
        if (string == null) {
            return;
        }
        String[] stringArray = string.split("_");
        if (stringArray.length >= 3) {
            this.bCs = stringArray[2];
            String string2 = stringArray[stringArray.length - 1];
            if (string.contains("TIER_BOOST") && C04574_asG.values().length > this.bCv.ordinal() + 1) {
                this.bCw = C04574_asG.values()[this.bCv.ordinal() + 1];
            }
            if (string.contains("VAMPIRE") && this.displayName.equalsIgnoreCase("bat") || string.contains("JERRY") && this.displayName.equalsIgnoreCase("jerry")) {
                this.bCw = C04574_asG.MYTHIC;
            } else {
                switch (string2) {
                    case "COMMON": {
                        this.bCt = 0.2f;
                        break;
                    }
                    case "UNCOMMON": {
                        this.bCt = 0.3f;
                        break;
                    }
                    case "RARE": {
                        this.bCt = 0.4f;
                        break;
                    }
                    case "EPIC": {
                        this.bCt = 0.5f;
                    }
                }
            }
        }
    }

    public static C04318_anP a(C04314_anL.N05484_b n05484_b, C02444_Vh c02444_Vh) {
        C04574_asG c04574_asG = C04574_asG.COMMON;
        try {
            c04574_asG = C04574_asG.valueOf(n05484_b.tier.toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        C04317_anO c04317_anO = C04317_anO.ofId(n05484_b.type.toUpperCase(Locale.ROOT)).orElseThrow(() -> new C04311_anI("Unknown pet type! " + n05484_b.type));
        return new C04318_anP(c04574_asG, c04317_anO, n05484_b.active, n05484_b.exp, n05484_b.heldItem, n05484_b.skin, n05484_b.uuid, n05484_b.uniqueId, c02444_Vh);
    }

    public C04314_anL.N05483_a aQy() {
        if (this.bCr != null && this.bCq == this.bCr.getA().floatValue()) {
            return this.bCr.getB();
        }
        C04314_anL.N05483_a n05483_a = C04314_anL.a(this.bCq, this.aQI(), this.aQw());
        this.bCr = Pair.of(Float.valueOf(this.bCq), n05483_a);
        return n05483_a;
    }

    public int aQw() {
        return this.bCp.aQw();
    }

    public void b(C04574_asG c04574_asG) {
        this.bCw = c04574_asG;
    }

    public C04574_asG aQz() {
        return this.bCw;
    }

    public int aQA() {
        return this.aQy().getLevel();
    }

    public void di(float f2) {
        this.bCq = f2;
    }

    public float aQB() {
        return this.bCq;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setDisplayName(String string) {
        this.displayName = string;
    }

    public String fH(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        if (bl) {
            stringBuilder.append((Object)C02489_WZ.GRAY).append("[Lvl ").append(this.aQA()).append("] ");
        }
        stringBuilder.append((Object)this.aQz().getColorCode()).append(this.getDisplayName());
        if (this.aQG()) {
            stringBuilder.append(" \u2726");
        }
        return stringBuilder.toString();
    }

    public C04317_anO aQC() {
        return this.bCp;
    }

    public String aQD() {
        return this.bCs;
    }

    public float aQE() {
        return this.bCt;
    }

    public boolean isActive() {
        return this.bCu;
    }

    public String aQF() {
        return this.uniqueId;
    }

    public boolean aQG() {
        return this.skin != null;
    }

    public void b(C04314_anL.N05484_b n05484_b, C02444_Vh c02444_Vh) {
        C04574_asG c04574_asG = C04574_asG.COMMON;
        try {
            c04574_asG = C04574_asG.valueOf(n05484_b.tier.toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        this.bCw = c04574_asG;
        C04317_anO c04317_anO = C04317_anO.ofId(n05484_b.type.toUpperCase(Locale.ROOT)).orElse(null);
        if (c04317_anO != null) {
            this.bCp = c04317_anO;
        } else {
            LOGGER.debug("Pet type not found, petType: {}", (Object)n05484_b.type);
        }
        this.skin = n05484_b.skin;
        this.stack = c02444_Vh;
        this.ik(n05484_b.heldItem);
    }

    public Optional<C02444_Vh> aQH() {
        Optional<C02444_Vh> optional = Optional.ofNullable(this.stack);
        if (!optional.isPresent() && this.aQG()) {
            optional = Optional.ofNullable(C04083_ait.bhy.aFL().get("PET_SKIN_" + this.skin)).map(C04364_aoI::BB);
        }
        if (!optional.isPresent()) {
            optional = Optional.ofNullable(C04083_ait.bhy.aFL().get(this.aQC().getId() + ";" + this.aQz().ordinal())).map(C04364_aoI::BB);
        }
        if (!optional.isPresent()) {
            optional = Optional.ofNullable(C04083_ait.bhy.aFL().get(this.aQC().getId() + ";" + (this.aQz().ordinal() - 1))).map(C04364_aoI::BB);
        }
        return optional;
    }

    public C04574_asG aQI() {
        if (this.aQC().gS("BINGO")) {
            return C04574_asG.COMMON;
        }
        return this.bCw;
    }
}

