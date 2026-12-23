/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02057_OR;
import net.badlion.a.C02058_OS;
import net.badlion.a.C02062_OW;
import net.badlion.a.C02064_OY;
import net.badlion.a.C02130_Pl;
import net.badlion.a.C02131_Pm;
import net.badlion.a.C02133_Po;
import net.badlion.a.C02136_Pr;
import net.badlion.a.C02137_Ps;
import net.badlion.a.C02139_Pu;
import net.badlion.a.C02140_Pv;
import net.badlion.a.C02142_Px;
import net.badlion.a.C02477_WN;
import net.badlion.a.C02524_XH;
import net.badlion.a.C04861_axc;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class C02063_OX
extends C02057_OR {
    protected static List<C02063_OX> aEJ = new ArrayList<C02063_OX>();
    protected static final FloatBuffer aEK = BufferUtils.createFloatBuffer((int)264);
    protected static final FloatBuffer aEL = BufferUtils.createFloatBuffer((int)8);
    protected static boolean initialized = false;
    protected boolean aql = false;
    protected final FloatBuffer aEM = BufferUtils.createFloatBuffer((int)16);
    protected final FloatBuffer aEN = BufferUtils.createFloatBuffer((int)16);

    public C02063_OX() {
        this("blc/shaders/shaders/terrainv.glsl", "blc/shaders/shaders/terrainf.glsl");
    }

    public C02063_OX(String string, String string2) {
        super(string, string2);
        aEJ.add(this);
    }

    public static void RX() {
        initialized = false;
    }

    @Override
    protected void b(String string, String string2, boolean bl) {
        super.b(string, string2, bl);
        int n = C05125_db.getInstance().ft() ? 1 : 0;
        this.e(0, "position");
        this.e(1, "color");
        this.e(2, "tex0");
        this.e(3 + n, "tex1");
        this.e(4 + n, "normals");
        this.RF();
        this.RY();
        this.validate();
    }

    protected void RY() {
        this.a(new C02133_Po("defaultSampler"));
        this.a(new C02133_Po("lightMapSampler"));
        this.a(new C02133_Po("shadowTextures"));
        this.a(new C02133_Po("chunkColor"));
        this.a(new C02133_Po("chunkDepth"));
        this.a(new C02142_Px("blocks"));
        this.a(new C02142_Px("water"));
        this.a(new C02136_Pr("modelViewMatrix"));
        this.a(new C02136_Pr("projectionMatrix"));
        this.a(new C02136_Pr("inverseProjectionMatrix"));
        this.a(new C02139_Pu("chunkOffset"));
        this.a(new C02131_Pm("time"));
        this.a(new C02130_Pl("waving"));
        this.a(new C02131_Pm("plantSpeed"));
        this.a(new C02139_Pu("cameraPosition"));
        this.a(new C02139_Pu("lightDirection"));
        this.a(new C02140_Pv("lightColor"));
        this.a(new C02130_Pl("shadowMapping"));
        this.a(new C02137_Ps("shadowSpaces"));
        this.a(new C02133_Po("pass"));
        this.a(new C02140_Pv("color0"));
        this.a(new C02140_Pv("FogColor"));
        this.a(new C02131_Pm("FogStart"));
        this.a(new C02131_Pm("FogEnd"));
        this.a(new C02130_Pl("of"));
        this.a(new C02130_Pl("reflection"));
        this.a(new C02131_Pm("shaderTime"));
        this.a(new C02130_Pl("customSky"));
        this.a(new C02133_Po("skyBox"));
        this.enable();
        int n = C05125_db.getInstance().ft() ? 1 : 0;
        this.dr("of").r(C05125_db.getInstance().ft());
        this.dr("defaultSampler").r(0);
        this.dr("lightMapSampler").r(1 + n);
        this.dr("shadowTextures").r(2 + n);
        this.dr("chunkColor").r(3 + n);
        this.dr("chunkDepth").r(4 + n);
        this.dr("skyBox").r(5 + n);
        this.disable();
    }

    public void a(C02062_OW c02062_OW, Vector3f vector3f) {
        if (!initialized) {
            C02063_OX.RZ();
            initialized = true;
        }
        C04861_axc c04861_axc = C05125_db.getInstance().getWrapper().getActiveModProfile().getShaders();
        int n = C05125_db.getInstance().ft() ? 1 : 0;
        this.enable();
        this.aEN.rewind();
        this.aEM.rewind();
        this.dr("modelViewMatrix").r(new Matrix4f(this.aEN));
        this.dr("projectionMatrix").r(new Matrix4f(this.aEM));
        this.aEM.rewind();
        this.dr("inverseProjectionMatrix").r(new Matrix4f(this.aEM).invert());
        this.dr("color0").r(C05125_db.jx.RS());
        this.dr("FogColor").r(C05125_db.jx.RT());
        this.dr("FogStart").r(Float.valueOf(C05125_db.jx.RU()));
        this.dr("FogEnd").r(Float.valueOf(C05125_db.jx.RV()));
        this.dr("time").r(Float.valueOf(C05125_db.jx.RW()));
        this.dr("waving").r(c04861_axc.bkT() && (c02062_OW == C02062_OW.CUTOUT || c02062_OW == C02062_OW.CUTOUT_MIPPED));
        this.dr("plantSpeed").r(Float.valueOf(C02524_XH.e((c04861_axc.bkV() - 1.0f) / 10.0f, 1.0f, 1.5f)));
        this.dr("pass").r(c02062_OW == C02062_OW.CUTOUT ? 1 : (c02062_OW == C02062_OW.CUTOUT_MIPPED ? 2 : 0));
        this.dr("cameraPosition").r(vector3f);
        Vector3f vector3f2 = C05125_db.jx.RR().negate().normalize();
        Vector4f vector4f = C05125_db.jx.RQ();
        this.dr("lightDirection").r(vector3f2);
        this.dr("lightColor").r(vector4f);
        if (this.aql) {
            C02064_OY.RZ();
            this.dr("of").r(C05125_db.getInstance().ft());
            this.dr("defaultSampler").r(0);
            this.dr("lightMapSampler").r(1 + n);
            this.dr("shadowTextures").r(2 + n);
            this.dr("chunkColor").r(3 + n);
            this.dr("chunkDepth").r(4 + n);
            this.dr("skyBox").r(5 + n);
            this.dr("blocks").r(aEK);
            this.dr("water").r(aEL);
            this.aql = false;
        }
        boolean bl = c04861_axc.bkR() && !C05125_db.jA.ei();
        this.dr("shadowMapping").r(bl);
        this.dr("reflection").r(c02062_OW == C02062_OW.TRANSLUCENT && c04861_axc.bkU());
        this.dr("shaderTime").r(Float.valueOf(C02058_OS.aEE));
        if (bl) {
            GL13.glActiveTexture((int)(33986 + n));
            GL11.glBindTexture((int)35866, (int)C05125_db.jA.Sm());
            this.dr("shadowSpaces").r(C05125_db.jA.Sg());
        }
        GL13.glActiveTexture((int)(33987 + n));
        GL11.glBindTexture((int)3553, (int)C02058_OS.aEC.cd(0).getId());
        GL13.glActiveTexture((int)(33988 + n));
        GL11.glBindTexture((int)3553, (int)C02058_OS.aEC.cd(1).getId());
        GL13.glActiveTexture((int)33984);
    }

    public void s(double d2, double d3, double d4) {
        this.d(C07002_bi.N((float)d2, (float)d3, (float)d4));
    }

    public void d(Vector3f vector3f) {
        this.dr("chunkOffset").r(vector3f);
    }

    public void b(Matrix4f matrix4f) {
        this.aEN.rewind();
        matrix4f.get(this.aEN);
        this.aEN.rewind();
        this.dr("modelViewMatrix").r(new Matrix4f(this.aEN));
    }

    public static void RZ() {
        C02477_WN c02477_WN;
        String[] stringArray = aEJ.iterator();
        while (stringArray.hasNext()) {
            String[] stringArray2 = stringArray.next();
            stringArray2.aql = true;
        }
        aEK.clear();
        aEL.clear();
        for (String string : stringArray = new String[]{"minecraft:block/oak_leaves", "minecraft:block/spruce_leaves", "minecraft:block/jungle_leaves", "minecraft:block/dark_oak_leaves", "minecraft:block/birch_leaves", "minecraft:block/acacia_leaves", "minecraft:block/azalea_leaves", "minecraft:block/flowering_azalea_leaves", "minecraft:block/bamboo_large_leaves", "minecraft:block/bamboo_small_leaves", "minecraft:block/vine", "minecraft:block/cave_vines", "minecraft:block/cave_vines_lit", "minecraft:block/cave_vines_plant", "minecraft:block/cave_vines_plant_lit", "minecraft:block/spore_blossom", "minecraft:block/grass", "minecraft:block/fern", "minecraft:block/seagrass", "minecraft:block/sweet_berry_bush", "minecraft:block/lily_of_the_valley", "minecraft:block/wither_rose", "minecraft:block/dead_bush", "minecraft:block/poppy", "minecraft:block/dandelion", "minecraft:block/blue_orchid", "minecraft:block/allium", "minecraft:block/azure_bluet", "minecraft:block/red_tulip", "minecraft:block/orange_tulip", "minecraft:block/white_tulip", "minecraft:block/pink_tulip", "minecraft:block/oxeye_daisy", "minecraft:block/cornflower", "minecraft:block/tube_coral", "minecraft:block/brain_coral", "minecraft:block/bubble_coral", "minecraft:block/fire_coral", "minecraft:block/horn_coral", "minecraft:block/dead_tube_coral", "minecraft:block/dead_brain_coral", "minecraft:block/dead_bubble_coral", "minecraft:block/dead_fire_coral", "minecraft:block/dead_horn_coral", "minecraft:block/tube_coral_fan", "minecraft:block/brain_coral_fan", "minecraft:block/bubble_coral_fan", "minecraft:block/fire_coral_fan", "minecraft:block/horn_coral_fan", "minecraft:block/dead_tube_coral_fan", "minecraft:block/dead_brain_coral_fan", "minecraft:block/dead_bubble_coral_fan", "minecraft:block/dead_fire_coral_fan", "minecraft:block/dead_horn_coral_fan", "minecraft:block/tall_grass_bottom", "minecraft:block/sunflower_bottom", "minecraft:block/lilac_bottom", "minecraft:block/large_fern_bottom", "minecraft:block/rose_bush_bottom", "minecraft:block/peony_bottom", "minecraft:block/tall_grass_top", "minecraft:block/sunflower_top", "minecraft:block/peony_top", "minecraft:block/rose_bush_top", "minecraft:block/large_fern_top", "minecraft:block/lilac_top"}) {
            c02477_WN = C05125_db.minecraft.dG(string);
            aEK.put(c02477_WN.aiD());
            aEK.put(c02477_WN.aiE());
            aEK.put(c02477_WN.aiF());
            aEK.put(c02477_WN.aiG());
        }
        for (String string : stringArray = new String[]{"minecraft:block/water_flow", "minecraft:block/water_still"}) {
            c02477_WN = C05125_db.minecraft.dG(string);
            aEL.put(c02477_WN.aiD());
            aEL.put(c02477_WN.aiE());
            aEL.put(c02477_WN.aiF());
            aEL.put(c02477_WN.aiG());
        }
        aEK.rewind();
        aEL.rewind();
    }

    public FloatBuffer Sa() {
        this.aEM.rewind();
        return this.aEM;
    }

    public FloatBuffer Sb() {
        this.aEN.rewind();
        return this.aEN;
    }
}

