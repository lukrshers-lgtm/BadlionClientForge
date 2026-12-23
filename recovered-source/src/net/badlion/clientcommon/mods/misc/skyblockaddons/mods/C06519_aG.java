/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04613_ast;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3dc;

public class C06519_aG
extends C02615_Yt {
    private final transient Map<String, C02367_UJ> bLV = new HashMap<String, C02367_UJ>();
    private transient Map<Integer, List<Pair<String, Boolean>>> bLW;
    private transient C02554_Xl qB;

    public C06519_aG() {
        super("Weirdos Riddle Solver", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.bLW = new HashMap<Integer, List<Pair<String, Boolean>>>();
        this.bLW.put(1, Arrays.asList(Pair.of("One of us is telling the truth!", false), Pair.of("They are both telling the truth. The reward isn't in {x}'s chest.", false), Pair.of("The reward is not in my chest!", true)));
        this.bLW.put(2, Arrays.asList(Pair.of("The reward is not in my chest. They are both lying.", false), Pair.of("The reward is in my chest!", false), Pair.of("The reward isn't in any of our chests.", true)));
        this.bLW.put(3, Arrays.asList(Pair.of("My chest doesn't have the reward. At least one of the others is telling the truth!", false), Pair.of("My chest doesn't have the reward. We are all telling the truth.", true), Pair.of("The reward isn't in any of our chests.", false)));
        this.bLW.put(4, Arrays.asList(Pair.of("They are both lying, the reward is in my chest!", false), Pair.of("They are both telling the truth, the reward is in {x}'s chest!", false), Pair.of("My chest has the reward and I'm telling the truth!", true)));
        this.bLW.put(5, Arrays.asList(Pair.of("We are all telling the truth!", false), Pair.of("At least one of them is lying, and the reward is not in {x}'s chest!", true), Pair.of("{x} is telling the truth and the reward is in his chest.", false)));
        this.bLW.put(6, Arrays.asList(Pair.of("Both of them are telling the truth. Also, {x} has the reward in their chest!", true), Pair.of("{x} is telling the truth.", false), Pair.of("My chest has the reward.", false)));
    }

    @Override
    public void init() {
        super.init();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableWeirdosRiddleSolver.isTrue() && C04617_asx.isInDungeon();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableWeirdosRiddleSolver.setValue(false);
        super.setDisabled();
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
    }

    public void aVe() {
        if (this.qB != null) {
            C02541_XY c02541_XY = C05125_db.minecraft.UQ().kA().k(this.qB);
            if (c02541_XY.alX() != null && c02541_XY.alX().afO()) {
                this.D(this.qB);
            } else {
                this.qB = null;
                this.bLV.clear();
            }
        }
    }

    public void A(C02555_Xm c02555_Xm) {
        Object object;
        Object object2;
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajp());
        if (this.bLW == null) {
            return;
        }
        boolean bl = false;
        for (Map.Entry<Integer, List<Pair<String, Boolean>>> stringArray2 : this.bLW.entrySet()) {
            object2 = stringArray2.getValue().iterator();
            while (object2.hasNext()) {
                object = object2.next();
                String bl2 = ((Pair)object).getA();
                if (!this.Q(string, bl2)) continue;
                bl = ((Pair)object).getB();
                break;
            }
            if (!bl) continue;
            break;
        }
        if (!bl) {
            return;
        }
        Object object3 = null;
        String[] stringArray = string.split(" ");
        if (stringArray.length > 1 && stringArray[1].endsWith(":") && !this.bLV.containsKey(object3 = stringArray[1].replace(":", "")) && (object2 = this.iX((String)object3)) != null) {
            this.bLV.put((String)object3, (C02367_UJ)object2);
        }
        object2 = this.bLV.get(object3);
        if (object3 != null && object2 != null && this.qB == null) {
            C02540_XX c02540_XX;
            C02541_XY c02541_XY;
            C02525_XI c02525_XI;
            int n;
            object = this.bLV.get(object3);
            if (object == null) {
                return;
            }
            boolean bl2 = false;
            C02554_Xl c02554_Xl = null;
            int n2 = (int)(object2.lO() - 0.5);
            int n3 = (int)(object2.lQ() - 0.5);
            for (n = n2 - 2; n < n2 + 2; ++n) {
                c02554_Xl = new C02525_XI(n, (int)object2.lP(), n3);
                c02525_XI = c02554_Xl;
                c02541_XY = C05125_db.minecraft.UQ().kA().k(c02525_XI);
                c02540_XX = c02541_XY.alX();
                if (!c02540_XX.afO()) continue;
                bl2 = true;
                break;
            }
            if (!bl2) {
                for (n = n3 - 2; n < n3 + 2; ++n) {
                    c02554_Xl = new C02525_XI(n2, (int)object2.lP(), n);
                    c02525_XI = c02554_Xl;
                    c02541_XY = C05125_db.minecraft.UQ().kA().k(c02525_XI);
                    c02540_XX = c02541_XY.alX();
                    if (!c02540_XX.afO()) continue;
                    bl2 = true;
                    break;
                }
            }
            if (bl2) {
                this.qB = C05125_db.minecraft.Vs().T(c02554_Xl.getX(), (int)object2.lP(), c02554_Xl.getZ());
            }
        }
    }

    public C02367_UJ iX(String string) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        List<C02367_UJ> list = c02374_UQ.kA().e(c02374_UQ.lO() - 10.0, c02374_UQ.lP() - 1.0, c02374_UQ.lQ() - 10.0, c02374_UQ.lO() + 10.0, c02374_UQ.lP() + 5.0, c02374_UQ.lQ() + 10.0);
        for (C02367_UJ c02367_UJ : list) {
            String string2;
            if (!c02367_UJ.WP() || !c02367_UJ.WQ() || !(string2 = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR())).equalsIgnoreCase(string) && !string2.contains(string)) continue;
            return c02367_UJ;
        }
        return null;
    }

    public boolean Q(String string, String string2) {
        String[] stringArray;
        String[] stringArray2 = string.split(":")[1].substring(1).split(" ");
        if (stringArray2.length != (stringArray = string2.split(" ")).length) {
            return false;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            if (!stringArray[i].startsWith("{x}")) continue;
            stringArray[i] = "";
            stringArray2[i] = "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string3 : stringArray2) {
            stringBuilder.append(string3).append(" ");
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        for (String string4 : stringArray) {
            stringBuilder2.append(string4).append(" ");
        }
        return stringBuilder.toString().equals(stringBuilder2.toString()) || stringBuilder.toString().startsWith(stringBuilder2.toString());
    }

    public void D(C02554_Xl c02554_Xl) {
        C06908_U c06908_U = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().weirdosChestBorderColor.Ay();
        C05125_db.iW.aet();
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        C02496_Wg c02496_Wg = C05125_db.ja;
        Vector3dc vector3dc = C05125_db.ja.aff();
        C04613_ast c04613_ast = new C04613_ast(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), c02554_Xl.getX() + 1, c02554_Xl.getY() + 1, c02554_Xl.getZ() + 1).W(0.002f, 0.002f, 0.002f).X(-vector3dc.x(), -vector3dc.y(), -vector3dc.z());
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.aeu();
    }
}

