/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04655_ati;
import net.badlion.a.C04656_atj;
import net.badlion.a.C04657_atk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05228_fY;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07024_cD;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C04654_ath
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C04654_ath.class);
    @C02746_aBQ
    private final MutableFloat lineThickness = new MutableFloat(1.0f);
    @C02746_aBQ
    private final MutableFloat markerOutlineOffset = new MutableFloat(0.02f);
    @C02746_aBQ
    private final C02797_aCO cuboidFirstPos = new C02797_aCO(-16711936);
    @C02746_aBQ
    private final C02797_aCO cuboidSecondPos = new C02797_aCO(-16776961);
    @C02746_aBQ
    private final C02797_aCO cuboidGrid = new C02797_aCO(0x40FF0000);
    @C02746_aBQ
    private final C02797_aCO ellipsoidMarker = new C02797_aCO(-5176324);
    @C02746_aBQ
    private final C02797_aCO ellipsoidGrid = new C02797_aCO(0x40FF0000);
    @C02746_aBQ
    private final C02797_aCO cylBottom = new C02797_aCO(0x400000FF);
    @C02746_aBQ
    private final C02797_aCO cylTop = new C02797_aCO(0x4000FF00);
    @C02746_aBQ
    private final C02797_aCO cylMarker = new C02797_aCO(-5176324);
    @C02746_aBQ
    private final C02797_aCO cylGrid = new C02797_aCO(0x40FF0000);
    @C02746_aBQ
    private final C02797_aCO polyMarker = new C02797_aCO(-15614782);
    @C02746_aBQ
    private final C02797_aCO polyGrid = new C02797_aCO(0x40FF0000);
    @C02746_aBQ
    private final C02797_aCO polyhedronFirstMarker = new C02797_aCO(-16711936);
    @C02746_aBQ
    private final C02797_aCO polyhedronSecondaryMarker = new C02797_aCO(-15614782);
    @C02746_aBQ
    private final C02797_aCO polyhedronLine = new C02797_aCO(-65536);
    private static final Map<Integer, N05923_c> bYz = new HashMap<Integer, N05923_c>();
    private static final Set<N05924_d> bYA = new HashSet<N05924_d>();
    private static final C07024_cD bYB = new C07024_cD();
    private static N05926_f bYC = N05926_f.CUBOID;
    private static N05922_b bYD;
    private static N05925_e bYE;
    private static N05921_a bYF;
    private static boolean bYG;
    private transient boolean Cj = true;

    public C04654_ath() {
        super(C01883_LC.cW("World Edit CUI"), C01883_LC.cW("Visualize your world edit selection"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(128, 129);
        this.forceNoLiteIcon = true;
    }

    @Override
    public void init() {
        super.init();
        this.cuboidFirstPos.e(C02797_aCO.N03726_a.STATIC);
        this.cuboidSecondPos.e(C02797_aCO.N03726_a.STATIC);
        this.cuboidGrid.e(C02797_aCO.N03726_a.STATIC);
        this.ellipsoidMarker.e(C02797_aCO.N03726_a.STATIC);
        this.ellipsoidGrid.e(C02797_aCO.N03726_a.STATIC);
        this.cylBottom.e(C02797_aCO.N03726_a.STATIC);
        this.cylTop.e(C02797_aCO.N03726_a.STATIC);
        this.cylMarker.e(C02797_aCO.N03726_a.STATIC);
        this.cylGrid.e(C02797_aCO.N03726_a.STATIC);
        this.polyMarker.e(C02797_aCO.N03726_a.STATIC);
        this.polyGrid.e(C02797_aCO.N03726_a.STATIC);
        this.polyhedronFirstMarker.e(C02797_aCO.N03726_a.STATIC);
        this.polyhedronSecondaryMarker.e(C02797_aCO.N03726_a.STATIC);
        this.polyhedronLine.e(C02797_aCO.N03726_a.STATIC);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.Cj = true;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05228_fY) {
            this.cuboidFirstPos.awr();
            this.cuboidSecondPos.awr();
            this.cuboidGrid.awr();
            this.ellipsoidMarker.awr();
            this.ellipsoidGrid.awr();
            this.cylBottom.awr();
            this.cylTop.awr();
            this.cylMarker.awr();
            this.cylGrid.awr();
            this.polyMarker.awr();
            this.polyGrid.awr();
            this.polyhedronFirstMarker.awr();
            this.polyhedronSecondaryMarker.awr();
            this.polyhedronLine.awr();
            if (this.Cj) {
                try {
                    bYB.bDm();
                    switch (bYC) {
                        case CUBOID: {
                            this.bcd();
                            break;
                        }
                        case ELLIPSOID: {
                            this.bce();
                            break;
                        }
                        case CYLINDER: {
                            this.bcf();
                            break;
                        }
                        case POLYGON2D: {
                            this.bcg();
                            break;
                        }
                        case POLYHEDRON: {
                            this.bch();
                        }
                    }
                    bYB.bDn();
                }
                catch (Throwable throwable) {
                    bYB.bDm();
                    LOGGER.catching(throwable);
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("World Edit CUI", new Object[0])).lN(C01883_LC.b("The area has become too big to be rendered", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
                }
                this.Cj = false;
            }
            bYB.ee(this.lineThickness.getValue().floatValue());
        }
        if (event instanceof C05212_fI) {
            bYC = N05926_f.CUBOID;
            bYz.clear();
            bYA.clear();
            bYD = null;
            bYE = null;
            bYF = null;
            bYB.bDm();
            bYG = false;
        }
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (bl) {
            this.bcc();
        }
    }

    @Override
    public void reset() {
        this.lineThickness.setValue(1.0f);
        this.markerOutlineOffset.setValue(0.02f);
        this.cuboidFirstPos.setColor(-16711936);
        this.cuboidSecondPos.setColor(-16776961);
        this.cuboidGrid.setColor(0x40FF0000);
        this.ellipsoidMarker.setColor(-5176324);
        this.ellipsoidGrid.setColor(0x40FF0000);
        this.cylBottom.setColor(0x400000FF);
        this.cylTop.setColor(0x4000FF00);
        this.cylMarker.setColor(-5176324);
        this.cylGrid.setColor(0x40FF0000);
        this.polyMarker.setColor(-15614782);
        this.polyGrid.setColor(0x40FF0000);
        this.polyhedronFirstMarker.setColor(-16711936);
        this.polyhedronSecondaryMarker.setColor(-15614782);
        this.polyhedronLine.setColor(-65536);
        super.reset();
        this.Cj = true;
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C04655_ati c04655_ati = new C04655_ati(this);
        c02587_YR.a((C02584_YO<?, ?>)new C02661_Zm(C01883_LC.b("Line Thickness", new Object[0]), new C04656_atj(this), this.lineThickness.floatValue(), 1.0f, 10.0f, 1.0f));
        c02587_YR.a((C02584_YO<?, ?>)new C02661_Zm(C01883_LC.b("Marker Outline Offset", new Object[0]), new C04657_atk(this), this.markerOutlineOffset.floatValue(), 0.0f, 1.0f, 0.01f));
        C02587_YR c02587_YR2 = c02585_YP.fg(C01883_LC.b("Cuboid", new Object[0]));
        c02587_YR2.a(new C02659_Zk(C01883_LC.b("First Marker", new Object[0]), this.cuboidFirstPos, c04655_ati).aoL(), new C02659_Zk(C01883_LC.b("Second Marker", new Object[0]), this.cuboidSecondPos, c04655_ati).aoL(), new C02659_Zk(C01883_LC.b("Grid", new Object[0]), this.cuboidGrid, c04655_ati).aoL());
        C02587_YR c02587_YR3 = c02585_YP.fg(C01883_LC.b("Ellipsoid", new Object[0]));
        c02587_YR3.a(new C02659_Zk(C01883_LC.b("Marker", new Object[0]), this.ellipsoidMarker, c04655_ati).aoL(), new C02659_Zk(C01883_LC.b("Grid", new Object[0]), this.ellipsoidGrid, c04655_ati).aoL());
        C02587_YR c02587_YR4 = c02585_YP.fg(C01883_LC.b("Cylinder", new Object[0]));
        c02587_YR4.a(new C02659_Zk(C01883_LC.b("Bottom", new Object[0]), this.cylBottom, c04655_ati).aoL(), new C02659_Zk(C01883_LC.b("Top", new Object[0]), this.cylTop, c04655_ati).aoL(), new C02659_Zk(C01883_LC.b("Marker", new Object[0]), this.cylMarker, c04655_ati).aoL(), new C02659_Zk(C01883_LC.b("Grid", new Object[0]), this.cylGrid, c04655_ati).aoL());
        C02587_YR c02587_YR5 = c02585_YP.fg(C01883_LC.b("Polygon", new Object[0]));
        c02587_YR5.a(new C02659_Zk(C01883_LC.b("Marker", new Object[0]), this.polyMarker, c04655_ati).aoL(), new C02659_Zk(C01883_LC.b("Grid", new Object[0]), this.polyGrid, c04655_ati).aoL());
        C02587_YR c02587_YR6 = c02585_YP.fg(C01883_LC.b("Polyhedron", new Object[0]));
        c02587_YR6.a(new C02659_Zk(C01883_LC.b("First Marker", new Object[0]), this.polyhedronFirstMarker, c04655_ati).aoL(), new C02659_Zk(C01883_LC.b("Secondary Markers", new Object[0]), this.polyhedronSecondaryMarker, c04655_ati).aoL(), new C02659_Zk(C01883_LC.b("Lines", new Object[0]), this.polyhedronLine, c04655_ati).aoL());
        return c02585_YP.r(this);
    }

    public void bcc() {
        if (this.isEnabled() && !bYG) {
            String string = "REGISTER";
            String string2 = "WECUI\u0000worldedit:cui";
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                string = "minecraft:register";
                string2 = "worldedit:cui";
            }
            C05125_db.minecraft.k(string, string2);
            bYG = true;
        }
    }

    public void kp(String string) {
        try {
            String[] stringArray = string.split("\\|");
            switch (stringArray[0]) {
                case "s": {
                    bYC = N05926_f.valueOf(stringArray[1].toUpperCase(Locale.ROOT));
                    bYz.clear();
                    bYA.clear();
                    bYD = null;
                    bYE = null;
                    bYF = null;
                    break;
                }
                case "p": {
                    N05923_c n05923_c = new N05923_c(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), Integer.parseInt(stringArray[4]), null);
                    bYz.put(n05923_c.id, n05923_c);
                    if (bYC != N05926_f.POLYHEDRON) break;
                    bYA.clear();
                    break;
                }
                case "p2": {
                    N05923_c n05923_c = new N05923_c(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), 0, Integer.parseInt(stringArray[3]), null);
                    bYz.put(n05923_c.id, n05923_c);
                    break;
                }
                case "poly": {
                    bYA.add(new N05924_d(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), null));
                    break;
                }
                case "mm": {
                    bYD = new N05922_b(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), null);
                    break;
                }
                case "e": {
                    int n = Integer.parseInt(stringArray[1]);
                    if (n == 0) {
                        bYz.put(0, new N05923_c(0, Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), Integer.parseInt(stringArray[4]), null));
                        break;
                    }
                    bYE = new N05925_e(Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), Integer.parseInt(stringArray[4]));
                    break;
                }
                case "cyl": {
                    bYF = new N05921_a(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), Double.parseDouble(stringArray[4]), Double.parseDouble(stringArray[5]));
                }
            }
            this.Cj = true;
        }
        catch (Exception exception) {
            LOGGER.error("Received invalid world edit data: " + string);
        }
    }

    private void bcd() {
        N05923_c n05923_c = bYz.get(0);
        N05923_c n05923_c2 = bYz.get(1);
        if (n05923_c != null && n05923_c2 != null) {
            bYB.a(n05923_c.bci(), n05923_c2.bci(), this.cuboidGrid);
        }
        if (n05923_c != null) {
            this.a(n05923_c, this.cuboidFirstPos);
        }
        if (n05923_c2 != null) {
            this.a(n05923_c2, this.cuboidSecondPos);
        }
    }

    private void bce() {
        if (bYE != null && bYz.size() >= 1) {
            N05923_c n05923_c = bYz.get(0);
            int n = n05923_c.x - bYE.bYP;
            int n2 = n05923_c.x + bYE.bYP;
            int n3 = n05923_c.y - bYE.bYQ;
            int n4 = n05923_c.y + bYE.bYQ;
            int n5 = n05923_c.z - bYE.bYR;
            int n6 = n05923_c.z + bYE.bYR;
            Vector3d vector3d = new Vector3d((double)n05923_c.x, (double)n05923_c.y, (double)n05923_c.z);
            Vector3d vector3d2 = new Vector3d((double)bYE.bYP + 0.5, (double)bYE.bYQ + 0.5, (double)bYE.bYR + 0.5);
            Set<Vector3ic> set = new HashSet<Vector3ic>();
            for (int i = n; i <= n2; ++i) {
                for (int j = n3; j <= n4; ++j) {
                    for (int k = n5; k <= n6; ++k) {
                        Vector3d vector3d3 = new Vector3d((double)i, (double)j, (double)k);
                        double d2 = vector3d3.sub((Vector3dc)vector3d).div(vector3d2).lengthSquared();
                        if (!(d2 <= 1.0)) continue;
                        set.add((Vector3ic)new Vector3i(i, j, k));
                    }
                }
            }
            set = this.a(set, false);
            for (Vector3ic vector3ic : set) {
                bYB.a(new C02525_XI(vector3ic.x(), vector3ic.y(), vector3ic.z()), this.ellipsoidGrid);
            }
            this.a(n05923_c, this.ellipsoidMarker);
            this.a(new N05923_c(0, n05923_c.x + bYE.bYP, n05923_c.y, n05923_c.z, null), this.ellipsoidMarker);
            this.a(new N05923_c(0, n05923_c.x, n05923_c.y + bYE.bYQ, n05923_c.z, null), this.ellipsoidMarker);
            this.a(new N05923_c(0, n05923_c.x, n05923_c.y, n05923_c.z + bYE.bYR, null), this.ellipsoidMarker);
        }
    }

    private void bcf() {
        int n;
        if (bYF == null || bYD == null) {
            return;
        }
        double d2 = bYF.x;
        double d3 = bYF.z;
        double d4 = bYF.bYJ + 0.5;
        double d5 = bYF.bYK;
        int n2 = bYF.x - (int)bYF.bYJ;
        int n3 = bYF.x + (int)bYF.bYJ;
        int n4 = bYF.z - (int)bYF.bYK;
        int n5 = bYF.z + (int)bYF.bYK;
        Set<Vector3ic> set = new HashSet<Vector3ic>();
        for (n = n2; n <= n3; ++n) {
            for (int i = n4; i <= n5; ++i) {
                double d6 = ((double)n - d2) / d4;
                double d7 = ((double)i - d3) / d5;
                double d8 = d6 * d6 + d7 * d7;
                if (!(d8 <= 1.0)) continue;
                set.add((Vector3ic)new Vector3i(n, 0, i));
            }
        }
        set = this.a(set, true);
        for (n = bYD.min; n <= bYD.max; ++n) {
            for (Vector3ic vector3ic : set) {
                C02797_aCO c02797_aCO = n == bYD.min ? this.cylBottom : (n == bYD.max ? this.cylTop : this.cylGrid);
                bYB.a(new C02525_XI(vector3ic.x(), n, vector3ic.z()), c02797_aCO);
            }
        }
        n = (bYD.min + bYD.max) / 2;
        this.a(new N05923_c(0, bYF.x, bYD.min, bYF.z, null), this.cylMarker);
        this.a(new N05923_c(0, bYF.x, bYD.max, bYF.z, null), this.cylMarker);
        this.a(new N05923_c(0, bYF.x, n, bYF.z, null), this.cylMarker);
        this.a(new N05923_c(0, bYF.x + (int)bYF.bYJ, n, bYF.z, null), this.cylMarker);
        this.a(new N05923_c(0, bYF.x, n, bYF.z + (int)bYF.bYJ, null), this.cylMarker);
    }

    private void bcg() {
        if (bYD == null) {
            return;
        }
        int n = Integer.MAX_VALUE;
        int n2 = Integer.MAX_VALUE;
        int n3 = -2147483647;
        int n4 = -2147483647;
        for (N05923_c n05923_c : bYz.values()) {
            n = Math.min(n, n05923_c.x);
            n3 = Math.max(n3, n05923_c.x);
            n2 = Math.min(n2, n05923_c.z);
            n4 = Math.max(n4, n05923_c.z);
        }
        Set<Vector3ic> set = new HashSet();
        for (int i = n; i <= n3; ++i) {
            for (int j = n2; j <= n4; ++j) {
                if (!this.e(i, j)) continue;
                set.add((Vector3ic)new Vector3i(i, bYD.min, j));
            }
        }
        set = this.a(set, true);
        for (Vector3ic vector3ic : set) {
            bYB.f(vector3ic.x(), bYD.min, vector3ic.z(), vector3ic.x() + 1, bYD.max, vector3ic.z() + 1, this.polyGrid);
        }
        for (N05923_c n05923_c : bYz.values()) {
            bYB.f(n05923_c.x, bYD.min, n05923_c.z, n05923_c.x + 1, bYD.max, n05923_c.z + 1, this.polyMarker);
        }
    }

    private void bch() {
        for (N05924_d object : bYA) {
            N05923_c n05923_c = bYz.get(object.bYM);
            N05923_c n05923_c2 = bYz.get(object.bYN);
            N05923_c n05923_c3 = bYz.get(object.bYO);
            bYB.h((float)n05923_c.x + 0.5f, (float)n05923_c.y + 0.5f, (float)n05923_c.z + 0.5f, (float)n05923_c2.x + 0.5f, (float)n05923_c2.y + 0.5f, (float)n05923_c2.z + 0.5f, this.polyhedronLine);
            bYB.h((float)n05923_c2.x + 0.5f, (float)n05923_c2.y + 0.5f, (float)n05923_c2.z + 0.5f, (float)n05923_c3.x + 0.5f, (float)n05923_c3.y + 0.5f, (float)n05923_c3.z + 0.5f, this.polyhedronLine);
            bYB.h((float)n05923_c3.x + 0.5f, (float)n05923_c3.y + 0.5f, (float)n05923_c3.z + 0.5f, (float)n05923_c.x + 0.5f, (float)n05923_c.y + 0.5f, (float)n05923_c.z + 0.5f, this.polyhedronLine);
        }
        for (Map.Entry entry : bYz.entrySet()) {
            this.a((N05923_c)entry.getValue(), (Integer)entry.getKey() == 0 ? this.polyhedronFirstMarker : this.polyhedronSecondaryMarker);
        }
    }

    public void a(N05923_c n05923_c, C02797_aCO c02797_aCO) {
        bYB.f(n05923_c.x, n05923_c.y, n05923_c.z, n05923_c.x + 1, n05923_c.y + 1, n05923_c.z + 1, c02797_aCO);
        bYB.f((float)n05923_c.x - this.markerOutlineOffset.getValue().floatValue(), (float)n05923_c.y - this.markerOutlineOffset.getValue().floatValue(), (float)n05923_c.z - this.markerOutlineOffset.getValue().floatValue(), (float)(n05923_c.x + 1) + this.markerOutlineOffset.getValue().floatValue(), (float)(n05923_c.y + 1) + this.markerOutlineOffset.getValue().floatValue(), (float)(n05923_c.z + 1) + this.markerOutlineOffset.getValue().floatValue(), c02797_aCO);
    }

    private boolean e(long l, long l2) {
        boolean bl = false;
        int n = bYz.size();
        int n2 = bYz.get(n - 1).x;
        int n3 = bYz.get(n - 1).z;
        for (int i = 0; i < n; ++i) {
            long l3;
            long l4;
            long l5;
            long l6;
            int n4 = bYz.get(i).x;
            int n5 = bYz.get(i).z;
            if ((long)n4 == l && (long)n5 == l2) {
                return false;
            }
            if (n4 > n2) {
                l6 = n2;
                l5 = n4;
                l4 = n3;
                l3 = n5;
            } else {
                l6 = n4;
                l5 = n2;
                l4 = n5;
                l3 = n3;
            }
            if (l6 <= l && l <= l5) {
                long l7 = (l2 - l4) * (l5 - l6) - (l3 - l4) * (l - l6);
                if (l7 == 0L) {
                    if (l4 <= l2 && l2 <= l3) {
                        return true;
                    }
                } else if (l7 < 0L && l6 != l) {
                    bl = !bl;
                }
            }
            n2 = n4;
            n3 = n5;
        }
        return bl;
    }

    private Set<Vector3ic> a(Set<Vector3ic> set, boolean bl) {
        HashSet<Vector3ic> hashSet = new HashSet<Vector3ic>();
        for (Vector3ic vector3ic : set) {
            boolean bl2;
            int n;
            int n2;
            int n3 = vector3ic.x();
            boolean bl3 = set.contains(new Vector3i(n3 - 1, n2 = vector3ic.y(), n = vector3ic.z())) && set.contains(new Vector3i(n3 + 1, n2, n));
            boolean bl4 = set.contains(new Vector3i(n3, n2 - 1, n)) && set.contains(new Vector3i(n3, n2 + 1, n));
            boolean bl5 = bl2 = set.contains(new Vector3i(n3, n2, n + 1)) && set.contains(new Vector3i(n3, n2, n - 1));
            if (bl3 && (bl || bl4) && bl2) continue;
            hashSet.add(vector3ic);
        }
        return hashSet;
    }

    static /* synthetic */ boolean a(C04654_ath c04654_ath, boolean bl) {
        c04654_ath.Cj = bl;
        return c04654_ath.Cj;
    }

    static /* synthetic */ MutableFloat a(C04654_ath c04654_ath) {
        return c04654_ath.lineThickness;
    }

    static /* synthetic */ MutableFloat b(C04654_ath c04654_ath) {
        return c04654_ath.markerOutlineOffset;
    }

    static {
        bYG = false;
    }

    private static final class N05921_a {
        private final int x;
        private final int y;
        private final int z;
        private final double bYJ;
        private final double bYK;

        public N05921_a(int n, int n2, int n3, double d2, double d3) {
            this.x = n;
            this.y = n2;
            this.z = n3;
            this.bYJ = d2;
            this.bYK = d3;
        }
    }

    private static final class N05925_e {
        private final int bYP;
        private final int bYQ;
        private final int bYR;

        public N05925_e(int n, int n2, int n3) {
            this.bYP = n;
            this.bYQ = n2;
            this.bYR = n3;
        }
    }

    private static final class N05922_b {
        private final int min;
        private final int max;

        private N05922_b(int n, int n2) {
            this.min = n;
            this.max = n2;
        }

        /* synthetic */ N05922_b(int n, int n2, C04655_ati c04655_ati) {
            this(n, n2);
        }
    }

    private static final class N05924_d {
        private final int bYM;
        private final int bYN;
        private final int bYO;

        private N05924_d(int n, int n2, int n3) {
            this.bYM = n;
            this.bYN = n2;
            this.bYO = n3;
        }

        /* synthetic */ N05924_d(int n, int n2, int n3, C04655_ati c04655_ati) {
            this(n, n2, n3);
        }
    }

    private static final class N05923_c {
        private final int id;
        private final int x;
        private final int y;
        private final int z;
        private final C02525_XI bYL;

        private N05923_c(int n, int n2, int n3, int n4) {
            this.id = n;
            this.x = n2;
            this.y = n3;
            this.z = n4;
            this.bYL = new C02525_XI(this.x, this.y, this.z);
        }

        public C02525_XI bci() {
            return this.bYL;
        }

        /* synthetic */ N05923_c(int n, int n2, int n3, int n4, C04655_ati c04655_ati) {
            this(n, n2, n3, n4);
        }
    }

    private static enum N05926_f {
        CUBOID,
        ELLIPSOID,
        CYLINDER,
        POLYGON2D,
        POLYHEDRON;

    }
}

