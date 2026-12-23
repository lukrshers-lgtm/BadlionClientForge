/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04314_anL;
import net.badlion.a.C04317_anO;
import net.badlion.a.C04318_anP;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05214_fK;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06523_aa
extends C04084_aiu {
    @C02746_aBQ
    private Map<String, Integer> montezumaSoulPieces = new HashMap<String, Integer>();
    private final transient DecimalFormat bJf = new DecimalFormat("#.##");
    private transient C04318_anP bJg = null;
    private final transient MutableInt[] bHM = new MutableInt[2];
    private transient boolean bJh;

    public C06523_aa() {
        super("Pet Display", "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.0f, 0.5f, 364.0f, 72.0f, 1920, 1080));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.SERVER_SET_SLOT);
        this.bJh = true;
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        Object object3;
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (event instanceof C05206_fC && c04083_ait.isEnabled() && c04083_ait.enablePetDisplay.isTrue() && C04617_asx.isOnSkyblock()) {
            int n;
            if (this.bJh) {
                this.aUB();
            }
            object3 = C04083_ait.bhK.aQg().orElse(null);
            if (C04617_asx.isInTheRift()) {
                object3 = this.bJg;
            }
            object2 = C01883_LC.b("No pet selected!", new Object[0]);
            if (object3 != null) {
                object2 = ((C04318_anP)object3).fH(true);
            }
            boolean bl = c04083_ait.fancyFont.isTrue();
            this.aDZ();
            C06920_aF.glScalef(2.0f, 2.0f, 1.0f);
            int n2 = n = c04083_ait.petDisplayType == N08008_a.NAME_ONLY ? 0 : 35;
            if (c04083_ait.petDisplayType != N08008_a.ICON_ONLY) {
                C06920_aF.glScalef(0.5f, 0.5f, 1.0f);
                this.a(this.bHM[0], (float)n, bl ? 4.0f : 8.0f, (String)object2, bl, C02797_aCO.afV);
                C06920_aF.glScalef(2.0f, 2.0f, 1.0f);
            }
            if (object3 != null) {
                if (c04083_ait.petDisplayType != N08008_a.ICON_ONLY) {
                    object = this.bJf.format(((C04318_anP)object3).aQy().aQq() * 100.0) + "%";
                    if (((C04318_anP)object3).aQy().aQp() == 0) {
                        object = "MAX LEVEL";
                    }
                    C06920_aF.glScalef(0.5f, 0.5f, 1.0f);
                    this.a(this.bHM[1], (float)n, 19.0f, (String)object, bl, C02797_aCO.afV);
                    C06920_aF.glScalef(2.0f, 2.0f, 1.0f);
                }
                if (c04083_ait.petDisplayType != N08008_a.NAME_ONLY) {
                    ((C04318_anP)object3).aQH().ifPresent(c02444_Vh -> {
                        C06920_aF.glPushMatrix();
                        C06920_aF.glScalef(2.25f, 2.25f, 1.0f);
                        this.a((C02444_Vh)c02444_Vh, 0, 0);
                        C06920_aF.glPopMatrix();
                    });
                }
            }
            this.aEa();
        }
        if (c04083_ait.isEnabled() && (c04083_ait.enablePetDisplay.isTrue() || c04083_ait.aDa().showFishingUtilities.isTrue()) && event instanceof C05214_fK) {
            object3 = C05125_db.minecraft.UT();
            if (object3 == null) {
                return;
            }
            object2 = object3.afQ();
            if (object2 == null) {
                return;
            }
            String string = C02489_WZ.getTextWithoutFormattingCodes(object2.ZR());
            if (!string.contains("Pets")) {
                String string2;
                List<String> list;
                C05214_fK c05214_fK;
                if (string.equals("SkyBlock Menu") && C04617_asx.isInTheRift() && !(object = (c05214_fK = (C05214_fK)event).lB()).isEmpty() && (list = object.dB(false)).size() > 3 && (string2 = C02489_WZ.getTextWithoutFormattingCodes(list.get(3))).startsWith("Found: ") && string2.endsWith("/9 Soul Pieces")) {
                    String string3 = string2.split("Found: ")[1].split("/9 Soul Pieces")[0];
                    try {
                        this.montezumaSoulPieces.put(C04617_asx.getProfileName(), Integer.parseInt(string3));
                        this.bJh = true;
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                return;
            }
        }
        if (event instanceof C05165_eO && ((String)(object3 = C02489_WZ.getTextWithoutFormattingCodes(((C05165_eO)event).kE().ajp()))).equals("You found Montezuma, or whatever is left of it...")) {
            object2 = this.montezumaSoulPieces.get(C04617_asx.getProfileName());
            if (object2 == null) {
                object2 = 0;
            }
            this.montezumaSoulPieces.put(C04617_asx.getProfileName(), (Integer)object2 + 1);
            this.bJh = true;
        }
        super.onEvent(event);
    }

    public void aUA() {
        this.bJh = true;
    }

    private void aUB() {
        C04317_anO c04317_anO = C04317_anO.ofId("FRACTURED_MONTEZUMA_SOUL").orElse(null);
        if (c04317_anO == null) {
            return;
        }
        this.bJh = false;
        Integer n = this.montezumaSoulPieces.get(C04617_asx.getProfileName());
        if (n == null || n == 0) {
            this.bJg = null;
            return;
        }
        C04574_asG c04574_asG = n >= 6 ? C04574_asG.EPIC : C04574_asG.RARE;
        this.bJg = new C04318_anP(c04574_asG, c04317_anO, true, C04314_anL.a(100, c04574_asG), null, null, null, null, null);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enablePetDisplay.isTrue() && C04617_asx.isOnSkyblock() && C04317_anO.isLoaded();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enablePetDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Pet Display", new Object[0]);
    }

    public static enum N08008_a {
        BOTH(C01883_LC.cW("Name And Icon")),
        ICON_ONLY("Icon Only"),
        NAME_ONLY("Name Only");

        private final String displayName;

        private N08008_a(String string2) {
            this.displayName = string2;
        }

        public String getDisplayName() {
            return this.displayName;
        }
    }
}

