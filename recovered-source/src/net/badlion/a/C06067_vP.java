/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.commons.io.FilenameUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01684_HP;
import net.badlion.a.C01685_HQ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C05125_db;
import net.badlion.a.C06068_vQ;
import net.badlion.a.C06069_vR;
import net.badlion.a.C06070_vS;
import net.badlion.a.C06071_vT;
import net.badlion.a.C06072_vU;
import net.badlion.a.C06073_vV;
import net.badlion.a.C06074_vW;
import net.badlion.a.C06075_vX;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06067_vP
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C06067_vP.class);
    @C02752_aBW
    public static final String Qu = C01883_LC.b("Load Schematic", new Object[0]);
    @C02752_aBW
    public static final String Qv = C01883_LC.b("Select the schematic to load", new Object[0]);
    private static final FileFilter Qw = new C06068_vQ();
    private static final FileFilter Qx = new C06069_vR();
    private static final File Qf = new File(C05125_db.minecraft.UF() + "/schematics");
    private final File MO = Qf;
    private final AtomicReference<List<N07457_a>> Qy = new AtomicReference(new LinkedList());
    private final Executor Qz = C02777_aBv.newFixedThreadPool(1, new ThreadFactoryBuilder().setNameFormat("Schematica Thread %d").build());
    public N07457_a QA;

    public C06067_vP() {
        this.aM(true);
        C01685_HQ c01685_HQ = (C01685_HQ)new C01685_HQ(Qu, Qv).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("schematica-menu-load-anchor")).l(this.xq()), ((C01325_Ab)new C01325_Ab().bT("schematica-menu-load-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Open Scheme Folder", new Object[0])).bT("schematica-menu-load-footer-button")).f(new C06070_vS(this)), ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Load Schematic", new Object[0])).bT("schematica-menu-load-footer-button")).bT("schematica-menu-load-footer-load-button")).f(new C06071_vT(this))})});
        this.p(c01685_HQ);
        this.zy().v(c01685_HQ);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private List<C06310_zu<?>> xq() {
        this.xr();
        ArrayList arrayList = new ArrayList();
        for (N07457_a n07457_a : this.Qy.get()) {
            if (this.QA == null) {
                this.QA = n07457_a;
            }
            arrayList.add(new C01684_HP(this, n07457_a).s(new C06072_vU(this, n07457_a)));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C01684_HP(this));
        }
        return arrayList;
    }

    /*
     * WARNING - void declaration
     */
    private void xr() {
        String string;
        int n;
        File[] fileArray;
        Object object2;
        LinkedList<Object> linkedList = new LinkedList<Object>();
        if (!this.MO.getAbsolutePath().equals(Qf.getAbsolutePath())) {
            object2 = new N07457_a(this.MO.getParentFile(), "..", true, null);
            ((N07457_a)object2).Nd = false;
            ((N07457_a)object2).itemStack = C05125_db.minecraft.UX().b(C02449_Vm.LAVA_BUCKET);
            linkedList.add(object2);
        }
        if ((object2 = this.MO.listFiles(Qw)) != null) {
            Arrays.sort(object2, new C06073_vV(this));
            fileArray = object2;
            int n2 = fileArray.length;
            for (n = 0; n < n2; ++n) {
                File file = fileArray[n];
                if (file == null) continue;
                string = file.getName();
                File[] fileArray2 = file.listFiles();
                C02449_Vm c02449_Vm = fileArray2 == null || fileArray2.length == 0 ? C02449_Vm.BUCKET : C02449_Vm.WATER_BUCKET;
                N07457_a n07457_a = new N07457_a(file, string, file.isDirectory(), null);
                n07457_a.Nd = false;
                n07457_a.itemStack = C05125_db.minecraft.UX().b(c02449_Vm);
                linkedList.add(n07457_a);
            }
        }
        if ((fileArray = this.MO.listFiles(Qx)) == null || fileArray.length == 0) {
            N07457_a object = new N07457_a(null, "-- " + C01883_LC.b("No schematic", new Object[0]) + " --", false, null);
            object.Nd = false;
            object.itemStack = C05125_db.minecraft.UX().b(C02382_UY.DIRT);
            linkedList.add(object);
        } else {
            void var8_17;
            Arrays.sort(fileArray, new C06074_vW(this));
            File[] fileArray3 = fileArray;
            n = fileArray3.length;
            boolean bl = false;
            while (var8_17 < n) {
                File file = fileArray3[var8_17];
                string = file.getName();
                linkedList.add(new N07457_a(file, string, file.isDirectory(), null));
                ++var8_17;
            }
            this.Qz.execute(new C06075_vX(this, linkedList));
        }
        this.Qy.set(new ArrayList(linkedList));
        if (this.QA == null && !linkedList.isEmpty()) {
            void var6_10;
            Object var6_8 = null;
            for (N07457_a n07457_a : linkedList) {
                if (n07457_a.QE || n07457_a.file == null) continue;
                N07457_a n07457_a2 = n07457_a;
                break;
            }
            this.QA = var6_10;
        }
    }

    static /* synthetic */ File xs() {
        return Qf;
    }

    static {
        if (!Qf.exists() && !Qf.mkdirs()) {
            LOGGER.warn("Failed to create schematic directory " + Qf.getAbsolutePath());
        }
    }

    public class N07457_a {
        private final File file;
        private final String name;
        private final String displayName;
        private final boolean QE;
        private C02444_Vh itemStack;
        private boolean Nd;

        private N07457_a(File file, String string, boolean bl) {
            this.file = file;
            this.name = string;
            this.QE = bl;
            this.displayName = bl ? string + "/" : FilenameUtils.getBaseName((String)string);
            this.itemStack = null;
            this.Nd = true;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        /* synthetic */ N07457_a(File file, String string, boolean bl, C06068_vQ c06068_vQ) {
            this(file, string, bl);
        }

        static /* synthetic */ boolean c(N07457_a n07457_a) {
            return n07457_a.Nd;
        }
    }
}

