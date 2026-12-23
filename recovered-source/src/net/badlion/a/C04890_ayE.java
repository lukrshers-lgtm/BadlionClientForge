/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04891_ayF;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04890_ayE
extends C06310_zu<C04891_ayF> {
    private final Collection<C04852_axT> cnA;
    private final Set<C04852_axT> cnS = new HashSet<C04852_axT>();
    private final Set<C04851_axS> cnT = new HashSet<C04851_axS>();
    private final Map<C04852_axT, MutableBoolean> cnU = new HashMap<C04852_axT, MutableBoolean>();
    private final float agb;

    public C04890_ayE(float f2, Collection<C04852_axT> collection, boolean bl) {
        this.bT("waypoint-group-list-elm");
        this.h(f2, 0.0f, f2, Float.MAX_VALUE);
        this.agb = f2;
        this.cnA = collection;
        if (bl) {
            this.cnS.addAll(collection);
        }
        for (C04852_axT c04852_axT : this.cnA) {
            this.cnU.put(c04852_axT, new MutableBoolean(false));
            if (!bl) continue;
            this.cnT.addAll(c04852_axT.bmv());
        }
        this.bmQ();
    }

    private void bmQ() {
        for (C06310_zu<?> object : this.getChildren()) {
            object.rE();
        }
        this.Bi();
        C04843_axK c04843_axK = C05125_db.getInstance().getActiveModProfile().getWaypoints();
        for (C04852_axT c04852_axT : this.cnA) {
            C04891_ayF c04891_ayF = C04891_ayF.a(this.agb, this::bmQ, c04852_axT, this.cnS, this.cnT, this.cnU.get(c04852_axT), c04843_axK);
            this.y(c04891_ayF);
        }
        this.Bl();
    }

    public List<C04852_axT> blI() {
        ArrayList<C04852_axT> arrayList = new ArrayList<C04852_axT>();
        for (C04852_axT c04852_axT : this.cnA) {
            if (!this.cnS.contains(c04852_axT)) continue;
            C04852_axT c04852_axT2 = new C04852_axT(c04852_axT);
            c04852_axT2.bmv().clear();
            for (C04851_axS c04851_axS : c04852_axT.bmv()) {
                if (!this.cnT.contains(c04851_axS)) continue;
                c04852_axT2.a(c04851_axS);
            }
            arrayList.add(c04852_axT2);
        }
        return arrayList;
    }
}

