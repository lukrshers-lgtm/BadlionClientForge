/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 */
package net.badlion.a;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04784_awE;
import net.badlion.a.C04789_awJ;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C04801_awV;
import net.badlion.a.C04803_awX;
import net.badlion.a.C04805_awZ;
import net.badlion.a.C04860_axb;
import net.badlion.a.C05121_dX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05129_df;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05246_fq;
import net.badlion.a.C06310_zu;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class C04785_awF
extends C02615_Yt {
    private static final Logger LOGGER;
    public static final C04784_awE ckU;
    public static boolean ckV;
    public static Vector3d ckW;
    public static C04796_awQ ckX;
    public static C02525_XI ckY;
    public static C02525_XI ckZ;
    public static C02525_XI cla;
    public static C02525_XI clb;
    public static RenderDirection clc;
    public static RenderDirection cld;
    public static RenderDirection cle;
    private static int clf;
    @C02746_aBQ
    public final MutableBoolean enableAlpha = new MutableBoolean(false);
    @C02746_aBQ
    public final MutableDouble alpha = new MutableDouble(1.0);
    @C02746_aBQ
    public final MutableBoolean highlight = new MutableBoolean(true);
    @C02746_aBQ
    public final MutableBoolean highlightAir = new MutableBoolean(true);
    @C02746_aBQ
    public final MutableDouble blockDelta = new MutableDouble(0.005);
    @C02746_aBQ
    public final MutableDouble renderDistance = new MutableDouble(8.0);
    @C02746_aBQ
    public final MutableDouble timeout = new MutableDouble(10.0);
    @C02746_aBQ
    public final MutableDouble placeDistance = new MutableDouble(5.0);
    @C02746_aBQ
    public final MutableBoolean placeInstantly = new MutableBoolean(false);
    @C02746_aBQ
    public final MutableBoolean destroyBlocks = new MutableBoolean(false);
    @C02746_aBQ
    public final MutableBoolean destroyInstantly = new MutableBoolean(false);
    @C02746_aBQ
    public final MutableBoolean placeAdjacent = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableDouble placeDelay = new MutableDouble(1.0);
    public final transient Queue<Integer> clg = new ArrayDeque<Integer>();
    private final transient Queue<C04801_awV> arS = new ConcurrentLinkedQueue<C04801_awV>();
    @C02746_aBQ
    private final transient C06966_az printerEnabled = new C06966_az(false);
    @C02746_aBQ
    public final transient C06966_az headRotationEnabled = new C06966_az(true);
    private transient int adj = -1;

    public C04785_awF() {
        super(C01883_LC.cW("Schematica"), C01883_LC.cW("Display a hologram for easier rebuilding"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(80, 80);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991799-Schematica-Mod");
        this.clg.offer(5);
        this.clg.offer(6);
        this.clg.offer(7);
        this.clg.offer(8);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        super.init();
    }

    @Override
    public void reset() {
        this.enableAlpha.setValue(false);
        this.alpha.setValue(1.0);
        this.highlight.setValue(true);
        this.highlightAir.setValue(true);
        this.blockDelta.setValue(0.005);
        this.renderDistance.setValue(8.0);
        this.timeout.setValue(10.0);
        this.placeDistance.setValue(5.0);
        this.placeInstantly.setValue(false);
        this.destroyBlocks.setValue(false);
        this.destroyInstantly.setValue(false);
        this.placeAdjacent.setValue(true);
        this.placeDelay.setValue(1.0);
        this.printerEnabled.setValue(false);
        this.headRotationEnabled.setValue(true);
        super.reset();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (ckX != null) {
            if (!bl && ckX.ei()) {
                ckX.ek();
            } else if (bl && !ckX.ei()) {
                ckX.ek();
            }
        }
    }

    public static boolean bkM() {
        return C05129_df.gf().lc;
    }

    public static void gI(boolean bl) {
        C05129_df.gf().lc = bl;
    }

    public static void b(C02374_UQ c02374_UQ, float f2) {
        C04785_awF.ckW.x = c02374_UQ.Xy() + (c02374_UQ.lO() - c02374_UQ.Xy()) * (double)f2;
        C04785_awF.ckW.y = c02374_UQ.Xz() + (c02374_UQ.lP() - c02374_UQ.Xz()) * (double)f2;
        C04785_awF.ckW.z = c02374_UQ.XA() + (c02374_UQ.lQ() - c02374_UQ.XA()) * (double)f2;
        cle = C04785_awF.s(c02374_UQ);
        clf = C02524_XH.w(c02374_UQ.WK() / 90.0f) & 3;
    }

    private static RenderDirection s(C02374_UQ c02374_UQ) {
        if (c02374_UQ.WL() > 45.0f) {
            return RenderDirection.DOWN;
        }
        if (c02374_UQ.WL() < -45.0f) {
            return RenderDirection.UP;
        }
        switch (C02524_XH.w((double)c02374_UQ.WK() / 90.0 + 0.5) & 3) {
            case 0: {
                return RenderDirection.SOUTH;
            }
            case 1: {
                return RenderDirection.WEST;
            }
            case 2: {
                return RenderDirection.NORTH;
            }
            case 3: {
                return RenderDirection.EAST;
            }
        }
        return null;
    }

    public static void c(C04796_awQ c04796_awQ) {
        if (c04796_awQ != null) {
            C02525_XI c02525_XI = c04796_awQ.em();
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            c02525_XI.Q(C02524_XH.w(c02374_UQ.lO()), C02524_XH.w(c02374_UQ.lP()), C02524_XH.w(c02374_UQ.lQ()));
            switch (clf) {
                case 0: {
                    c02525_XI.Q(c02525_XI.getX() - c04796_awQ.eh().getWidth(), c02525_XI.getY(), c02525_XI.getZ() + 1);
                    break;
                }
                case 1: {
                    c02525_XI.Q(c02525_XI.getX() - c04796_awQ.eh().getWidth(), c02525_XI.getY(), c02525_XI.getZ() - c04796_awQ.eh().getLength());
                    break;
                }
                case 2: {
                    c02525_XI.Q(c02525_XI.getX() + 1, c02525_XI.getY(), c02525_XI.getZ() - c04796_awQ.eh().getLength());
                    break;
                }
                case 3: {
                    c02525_XI.Q(c02525_XI.getX() + 1, c02525_XI.getY(), c02525_XI.getZ() + 1);
                }
            }
        }
    }

    public static void c(C02525_XI c02525_XI) {
        c02525_XI.Q((int)Math.floor(C04785_awF.ckW.x), (int)Math.floor(C04785_awF.ckW.y), (int)Math.floor(C04785_awF.ckW.z));
        switch (clf) {
            case 0: {
                c02525_XI.dW(c02525_XI.getX() - 1);
                c02525_XI.dY(c02525_XI.getZ() + 1);
                break;
            }
            case 1: {
                c02525_XI.dW(c02525_XI.getX() - 1);
                c02525_XI.dY(c02525_XI.getZ() - 1);
                break;
            }
            case 2: {
                c02525_XI.dW(c02525_XI.getX() + 1);
                c02525_XI.dY(c02525_XI.getZ() - 1);
                break;
            }
            case 3: {
                c02525_XI.dW(c02525_XI.getX() + 1);
                c02525_XI.dY(c02525_XI.getZ() + 1);
            }
        }
    }

    public static void bkN() {
        cla.Q(Math.min(ckY.getX(), ckZ.getX()), Math.min(ckY.getY(), ckZ.getY()), Math.min(ckY.getZ(), ckZ.getZ()));
        clb.Q(Math.max(ckY.getX(), ckZ.getX()), Math.max(ckY.getY(), ckZ.getY()), Math.max(ckY.getZ(), ckZ.getZ()));
    }

    public static boolean a(C02374_UQ c02374_UQ, File file, String string, String string2, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl, C02554_Xl c02554_Xl2) {
        try {
            String string3 = "";
            try {
                String[] stringArray = string.split(";");
                if (stringArray.length == 2) {
                    string3 = stringArray[0];
                    string = stringArray[1];
                }
            }
            catch (Exception exception) {
                LOGGER.error("Failed to parse icon data!", (Throwable)exception);
            }
            int n = Math.min(c02554_Xl.getX(), c02554_Xl2.getX());
            int n2 = Math.max(c02554_Xl.getX(), c02554_Xl2.getX());
            int n3 = Math.min(c02554_Xl.getY(), c02554_Xl2.getY());
            int n4 = Math.max(c02554_Xl.getY(), c02554_Xl2.getY());
            int n5 = Math.min(c02554_Xl.getZ(), c02554_Xl2.getZ());
            int n6 = Math.max(c02554_Xl.getZ(), c02554_Xl2.getZ());
            short s = (short)(Math.abs(n2 - n) + 1);
            short s2 = (short)(Math.abs(n4 - n3) + 1);
            short s3 = (short)(Math.abs(n6 - n5) + 1);
            C04860_axb c04860_axb = new C04860_axb(C04805_awZ.kV(string3), s, s2, s3);
            C04801_awV c04801_awV = new C04801_awV(c04860_axb, c02374_UQ, c02599_Yd, new File(file, string), string2, n, n2, n3, n4, n5, n6);
            C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematica().arS.offer(c04801_awV);
            return true;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to save schematic!", (Throwable)exception);
            return false;
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C05121_dX c05121_dX = C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings();
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Enable Alpha", new Object[0]), this.enableAlpha), new C02657_Zi(C01883_LC.b("Highlight", new Object[0]), this.highlight), new C02657_Zi(C01883_LC.b("Highlight Air", new Object[0]), this.highlightAir), new C02665_Zq(C01883_LC.b("Load Key", new Object[0]), c05121_dX.jB()), new C02665_Zq(C01883_LC.b("Move Key", new Object[0]), c05121_dX.jC()), new C02665_Zq(C01883_LC.b("Export Key", new Object[0]), c05121_dX.jD()), new C02661_Zm(C01883_LC.b("Alpha", new Object[0]), this.alpha, 0.0f, 1.0f, 0.01f), new C02661_Zm(C01883_LC.b("Block Delta", new Object[0]), this.blockDelta, 0.0f, 0.2f, 0.01f));
        if (C05125_db.getInstance().fr() != C02749_aBT.v1_7) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Render Distance", new Object[0]), this.renderDistance, 2.0f, 16.0f, 1.0f)});
        }
        c02585_YP.fg(C01883_LC.b("Blocks", new Object[0])).a(new C02657_Zi(C01883_LC.b("Place Instantly", new Object[0]), this.placeInstantly), new C02657_Zi(C01883_LC.b("Destroy Blocks", new Object[0]), this.destroyBlocks), new C02657_Zi(C01883_LC.b("Destroy Instantly", new Object[0]), this.destroyInstantly), new C02657_Zi(C01883_LC.b("Place Adjacent", new Object[0]), this.placeAdjacent), new C02661_Zm(C01883_LC.b("Place Delay", new Object[0]), this.placeDelay, 0.0f, 20.0f, 1.0f), new C02661_Zm(C01883_LC.b("Place Distance", new Object[0]), this.placeDistance, 1.0f, 5.0f, 1.0f), new C02661_Zm(C01883_LC.b("Timeout", new Object[0]), this.timeout, 0.0f, 100.0f, 1.0f));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05246_fq) {
            Object object;
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ != null && !this.arS.isEmpty()) {
                object = this.arS.poll();
                if (((C04801_awV)object).hasNext()) {
                    if (((C04801_awV)object).isFirst()) {
                        ((C04801_awV)object).ri.f(C06942_ab.mp("Started saving " + ((C04801_awV)object).clp + " chunks into " + ((C04801_awV)object).file.getName() + "."));
                    }
                    ((C04801_awV)object).next();
                }
                if (((C04801_awV)object).hasNext()) {
                    this.arS.offer((C04801_awV)object);
                } else {
                    C04803_awX.a(((C04801_awV)object).file, ((C04801_awV)object).format, ((C04801_awV)object).gO, ((C04801_awV)object).ri);
                }
            }
            if (!C05125_db.minecraft.Vt() && this.isEnabled()) {
                object = C05125_db.minecraft.kA();
                C04796_awQ c04796_awQ = ckX;
                if (object != null && c02374_UQ != null && c04796_awQ != null && c04796_awQ.ei()) {
                    C04789_awJ c04789_awJ = ckU.getPrinter();
                    if ((this.printerEnabled.isTrue() || C05125_db.minecraft.Vu()) && c04789_awJ.dV() && this.adj-- < 0) {
                        this.adj = this.placeDelay.intValue();
                        c04789_awJ.a((C02599_Yd)object, c02374_UQ);
                    }
                }
            }
        } else if (event instanceof C05212_fI) {
            ckX = null;
            ckU.getRenderSchematic().ec();
            ckU.getPrinter().a(null);
        }
        super.onEvent(event);
    }

    @Override
    public void handleForce(String string, boolean bl) {
        super.handleForce(string, bl);
        if ("printerEnabled".equals(string) && bl) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Schematica", new Object[0])).lN(C01883_LC.b("Printer is enabled on this server.", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
        }
    }

    static {
        C04784_awE c04784_awE;
        LOGGER = LogManager.getLogger(C04785_awF.class);
        ckV = false;
        ckW = new Vector3d();
        ckX = null;
        ckY = new C02525_XI();
        ckZ = new C02525_XI();
        cla = new C02525_XI();
        clb = new C02525_XI();
        clc = RenderDirection.UP;
        cld = RenderDirection.UP;
        cle = null;
        clf = 0;
        try {
            c04784_awE = (C04784_awE)Class.forName("net.badlion.client.mods.render.schematica.SchematicaImpl").newInstance();
        }
        catch (Exception exception) {
            c04784_awE = null;
        }
        ckU = c04784_awE;
    }
}

