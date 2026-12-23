/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06982_bO;
import net.badlion.clientcommon.util.C07022_cB;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06564_l
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C06564_l.class);
    private static final String bRE = "blc/skyblock/dwarven_mines_locations.json";
    private transient C04083_ait bGg;
    private transient List<N08064_a> bRF = new ArrayList<N08064_a>();

    public C06564_l() {
        super("Dwarven Mines Waypoints", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.bGg = this.getActiveModProfile().getSkyblockAddons();
        this.aPg();
    }

    @Override
    public boolean isEnabled() {
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        return this.bGg.isEnabled() && this.bGg.showDwarvenMinesWaypoints.isTrue() && c04617_asx != null && c04617_asx.isDwarvenMines() && !c04617_asx.isCrystalHollows();
    }

    public void render() {
        if (!this.isEnabled()) {
            return;
        }
        if (this.bRF == null || this.bRF.isEmpty()) {
            return;
        }
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        for (N08064_a n08064_a : this.bRF) {
            double d2;
            double d3;
            double d4 = (double)n08064_a.getX() - c02460_Vx.act();
            double d5 = Math.sqrt(d4 * d4 + (d3 = (double)n08064_a.getY() - c02460_Vx.acu()) * d3 + (d2 = (double)n08064_a.getZ() - c02460_Vx.acv()) * d2);
            C02489_WZ c02489_WZ = d5 > 100.0 ? C02489_WZ.RED : (d5 > 50.0 ? C02489_WZ.YELLOW : C02489_WZ.GREEN);
            String string = (this.bGg.dwarvenMinesWaypointsDynamicColor.isTrue() ? c02489_WZ.toString() : "") + (int)d5 + "m\u00a7r";
            double d6 = (double)C05125_db.minecraft.getGameSettings().agr() * 12.0;
            if (d5 > d6) {
                d4 = d4 / d5 * d6;
                d3 = d3 / d5 * d6;
                d2 = d2 / d5 * d6;
                d5 = d6;
            }
            float f2 = ((float)d5 * 0.1f + 1.0f) * 0.0266f;
            String string2 = n08064_a.aYc().startsWith("NPC: ") ? n08064_a.aYc().split("NPC: ")[1] : n08064_a.aYb().getScoreboardName();
            boolean bl = this.bGg.dwarvenMinesWaypointsFocusOnAim.isFalse() || this.bGg.dwarvenMinesWaypointsFocusOnAim.isTrue() && C07022_cB.j(n08064_a.getX(), n08064_a.getY(), n08064_a.getZ(), 10.0);
            String string3 = (bl ? string2 + " " : "") + "[" + string + "]";
            C02797_aCO c02797_aCO = this.bGg.dwarvenMinesWaypointText;
            C02797_aCO c02797_aCO2 = this.bGg.dwarvenMinesWaypointBackground;
            ArrayList<C07022_cB.N08611_a> arrayList = new ArrayList<C07022_cB.N08611_a>();
            if (this.bGg.dwarvenMinesWaypointsDynamicColor.isTrue()) {
                arrayList.add(new C07022_cB.N08611_a(string3, c02797_aCO));
            } else {
                String string4 = (bl ? string2 + " " : "") + "[";
                arrayList.add(new C07022_cB.N08611_a(string4, c02797_aCO));
                string4 = C02489_WZ.getTextWithoutFormattingCodes(string);
                arrayList.add(new C07022_cB.N08611_a(string4, this.bGg.dwarvenMinesWaypointsDistanceColor));
                string4 = "]";
                arrayList.add(new C07022_cB.N08611_a(string4, c02797_aCO));
            }
            C07022_cB.a(arrayList, this.bGg.dwarvenMinesWaypointsBadlionFont.booleanValue(), this.bGg.dwarvenMinesWaypointsTextShadow.booleanValue(), d4, d3 + 1.5, d2, f2, c02797_aCO2);
        }
    }

    public void aPg() {
        InputStream inputStream = C07072_x.getResourceAsStream(bRE);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                this.bRF = (List)C05125_db.iQ.fromJson((Reader)bufferedReader, (Type)C06982_bO.a(List.class, new Type[]{N08064_a.class}));
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the dwarven locations file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the dwarven locations file!");
        }
    }

    @C02744_aBO
    public static class N08064_a {
        private final int x;
        private final int y;
        private final int z;
        private final String location;

        public N08064_a(int n, int n2, int n3, String string) {
            this.x = n;
            this.y = n2;
            this.z = n3;
            this.location = string;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getZ() {
            return this.z;
        }

        public C04617_asx aYb() {
            return C04617_asx.valueOf(this.location);
        }

        public String aYc() {
            return this.location;
        }
    }
}

