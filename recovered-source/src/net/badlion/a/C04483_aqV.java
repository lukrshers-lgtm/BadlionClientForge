/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02505_Wp;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04484_aqW;
import net.badlion.a.C04485_aqX;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06993_bZ;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04483_aqV
extends C04084_aiu {
    private static final Map<String, String> bQN = new LinkedHashMap<String, String>();
    @C02746_aBQ
    private final Map<C04485_aqX, C04484_aqW> enabledStateByBlessing = new HashMap<C04485_aqX, C04484_aqW>();
    private final transient Map<String, String> bQO = new HashMap<String, String>();
    private final transient MutableInt[] bHM = new MutableInt[7];
    private transient String bQP = "";

    public C04483_aqV() {
        super("BlessingDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.5f, 0.5f, 340.0f, 160.0f, 1920, 1080));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        for (C04485_aqX c04485_aqX : C04485_aqX.values()) {
            C04484_aqW c04484_aqW = this.enabledStateByBlessing.get((Object)c04485_aqX);
            if (c04484_aqW != null) continue;
            this.enabledStateByBlessing.put(c04485_aqX, new C04484_aqW(c04485_aqX));
        }
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void reset() {
        this.enabledStateByBlessing.values().forEach(C04484_aqW::reset);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event.getEventType() == C06391_a.TICK_EVENT) {
            this.aXJ();
        } else if (event.getEventType() == C06391_a.RENDER_GAME) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            this.eF(bl);
        }
    }

    @Override
    protected void eF(boolean bl) {
        Object object;
        int n;
        if (!bl && !C04617_asx.isInDungeon()) {
            return;
        }
        C04083_ait c04083_ait = this.getSkyblockAddons();
        Map<String, String> map = bl && this.bQO.isEmpty() ? bQN : this.bQO;
        this.aDZ();
        boolean bl2 = c04083_ait.fancyFont.isTrue();
        boolean bl3 = this.graphicModeSettings.jp().booleanValue();
        int n2 = n = bl2 ? 1 : 2;
        int n3 = bl2 ? 12 : 11;
        boolean bl4 = c04083_ait.showBlessingDisplayTitle.isTrue();
        if (bl4) {
            object = C01883_LC.b("{0}Blessings:", (Object)((Object)c04083_ait.blessingDisplayTitleColor) + "" + (Object)((Object)C02489_WZ.BOLD));
            this.a(this.bHM[0], (float)n, (float)n2, (String)object, bl2, bl3, C02797_aCO.afV);
            n2 += bl2 ? 4 : 3;
        }
        if (map.isEmpty()) {
            object = C01883_LC.b("{0}No active blessings", (Object)((Object)C02489_WZ.GRAY) + " ");
            this.a(this.bHM[1], (float)n, (float)(n2 += n3), (String)object, bl2, bl3, C02797_aCO.afV);
        } else {
            object = c04083_ait.blessingNameColor;
            C02489_WZ c02489_WZ = c04083_ait.blessingLevelColor;
            boolean bl5 = c04083_ait.showBlessingLevelsRoman.isTrue();
            int n4 = 1;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (n4 >= this.bHM.length) break;
                String string = entry.getKey();
                if (!this.jD(string)) continue;
                if (bl4 || n4 > 1) {
                    n2 += n3;
                }
                String string2 = entry.getValue();
                String string3 = bl5 ? string2 : "" + C06993_bZ.mF(string2);
                String string4 = (Object)object + " - " + string + ": " + (Object)((Object)c02489_WZ) + string3;
                this.a(this.bHM[n4], (float)n, (float)n2, string4, bl2, bl3, C02797_aCO.afV);
                ++n4;
            }
            if (n4 == 1) {
                String string = C01883_LC.b("{0}No displayable blessings", (Object)((Object)C02489_WZ.GRAY) + " ");
                this.a(this.bHM[1], (float)n, (float)(n2 += n3), string, bl2, bl3, C02797_aCO.afV);
            }
        }
        this.aEa();
    }

    private void aXJ() {
        String string;
        if (!C04617_asx.isInDungeon()) {
            return;
        }
        C02505_Wp c02505_Wp = C05125_db.minecraft.UU().afw();
        C02555_Xm c02555_Xm = c02505_Wp.afC();
        String string2 = string = c02555_Xm == null ? "" : C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajp());
        if (string.isEmpty() || string.equals(this.bQP)) {
            return;
        }
        this.bQP = string;
        if (!this.bQP.contains("Dungeon Buffs")) {
            this.bQO.clear();
            return;
        }
        String[] stringArray = this.bQP.split("Dungeon Buffs");
        if (stringArray.length > 1) {
            String string3 = stringArray[1];
            for (String string4 : string3.split("\n")) {
                String string5;
                String[] stringArray2;
                String string6 = "Blessing of ";
                if (!string4.startsWith(string6) || (stringArray2 = (string5 = string4.replace(string6, "")).split(" ")).length != 2) continue;
                String string7 = stringArray2[0];
                String string8 = stringArray2[1];
                this.bQO.put(string7, string8);
            }
        }
    }

    private boolean jD(String string) {
        Optional<C04485_aqX> optional = C04485_aqX.getByDisplayName(string);
        if (!optional.isPresent()) {
            return false;
        }
        C04484_aqW c04484_aqW = this.enabledStateByBlessing.get((Object)optional.get());
        if (c04484_aqW == null) {
            return false;
        }
        return c04484_aqW.isEnabled();
    }

    public Map<C04485_aqX, C04484_aqW> aXK() {
        return this.enabledStateByBlessing;
    }

    private C04083_ait getSkyblockAddons() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    public String aDQ() {
        return "Blessing Display";
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = this.getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableDungeonBlessingDisplay.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        this.getSkyblockAddons().enableDungeonBlessingDisplay.setFalse();
    }

    static {
        bQN.put("Life", "V");
        bQN.put("Power", "II");
        bQN.put("Wisdom", "VII");
        bQN.put("Stone", "V");
        bQN.put("Time", "X");
    }
}

