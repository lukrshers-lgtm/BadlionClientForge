/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C03784_adL;
import net.badlion.a.C03786_adN;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04854_axV;
import net.badlion.a.C04899_ayN;
import net.badlion.a.C04901_ayP;
import net.badlion.a.C04902_ayQ;
import net.badlion.a.C04903_ayR;
import net.badlion.a.C04904_ayS;
import net.badlion.a.C04927_ayp;
import net.badlion.a.C05125_db;

public class C04900_ayO
extends C04852_axT {
    private final transient Map<UUID, C04899_ayN> coo = new HashMap<UUID, C04899_ayN>();
    private final transient C03784_adL<String, Object> cop;
    private final transient Map<UUID, C03786_adN<Boolean>> com = new HashMap<UUID, C03786_adN<Boolean>>();
    private transient boolean coq;

    public C04900_ayO(C03784_adL<String, String> c03784_adL, boolean bl) {
        this.cop = (string, object) -> c03784_adL.accept((String)string, object instanceof String ? (String)object : C05125_db.iR.toJson(object));
        this.coq = bl;
        if (!bl) {
            this.cop.accept("LOAD_WAYPOINTS", new Object());
        }
    }

    public void ab(String string, String string2) {
        switch (string) {
            case "LOAD_WAYPOINTS": {
                if (this.coq) {
                    this.bnb();
                }
                return;
            }
            case "ADD_WAYPOINT": {
                C04901_ayP c04901_ayP = (C04901_ayP)C05125_db.iR.fromJson(string2, C04901_ayP.class);
                C04899_ayN c04899_ayN = new C04899_ayN(UUID.fromString(c04901_ayP.uuid), c04901_ayP.waypoint, this);
                this.coo.put(c04899_ayN.aLy(), c04899_ayN);
                if (c04901_ayP.index == -1) {
                    super.a(c04899_ayN);
                } else {
                    super.a(c04901_ayP.index, c04899_ayN);
                }
                this.gO(true);
                return;
            }
            case "REMOVE_WAYPOINT": {
                UUID uUID = UUID.fromString(string2);
                C04899_ayN c04899_ayN = this.coo.get(uUID);
                super.b(c04899_ayN);
                this.coo.remove(c04899_ayN.aLy());
                this.gO(true);
                return;
            }
            case "UPDATE_WAYPOINT": {
                C04904_ayS c04904_ayS = (C04904_ayS)C05125_db.iR.fromJson(string2, C04904_ayS.class);
                C04899_ayN c04899_ayN = this.coo.get(UUID.fromString(c04904_ayS.uuid));
                c04899_ayN.setName(c04904_ayS.waypoint.getName());
                c04899_ayN.B(c04904_ayS.waypoint.getX());
                c04899_ayN.C(c04904_ayS.waypoint.getY());
                c04899_ayN.D(c04904_ayS.waypoint.lg());
                c04899_ayN.setEnabled(c04904_ayS.waypoint.isEnabled());
                c04899_ayN.a(c04904_ayS.waypoint.bmq());
                c04899_ayN.a(c04904_ayS.waypoint.bmn());
                c04899_ayN.bmZ();
                return;
            }
            case "UPDATE_GROUP": {
                C04903_ayR c04903_ayR = (C04903_ayR)C05125_db.iR.fromJson(string2, C04903_ayR.class);
                this.setEnabled(c04903_ayR.enabled);
                this.renderConditions = c04903_ayR.renderConditions;
                this.a(c04903_ayR.visualOptions);
                this.a(c04903_ayR.renderMode);
                this.gO(false);
                return;
            }
            case "FULL_UPDATE": {
                C04902_ayQ c04902_ayQ = (C04902_ayQ)C05125_db.iR.fromJson(string2, C04902_ayQ.class);
                C04854_axV c04854_axV = new C04854_axV(c04902_ayQ.waypointData);
                C04852_axT c04852_axT = c04854_axV.bmA().stream().findFirst().get();
                this.a(c04852_axT.bmx());
                this.renderConditions = c04852_axT.bmy();
                this.a(c04852_axT.bmn());
                this.coo.clear();
                this.bmv().clear();
                int n = 0;
                for (C04851_axS c04851_axS : c04852_axT.bmv()) {
                    UUID uUID = UUID.fromString(c04902_ayQ.ids.get(n));
                    C04899_ayN c04899_ayN = new C04899_ayN(uUID, c04851_axS, this);
                    super.a(c04899_ayN);
                    this.coo.put(uUID, c04899_ayN);
                    ++n;
                }
                this.gO(true);
                return;
            }
        }
    }

    private void bnb() {
        try {
            C04902_ayQ c04902_ayQ = new C04902_ayQ();
            C04927_ayp c04927_ayp = new C04927_ayp(Collections.singletonList(this));
            c04902_ayQ.waypointData = c04927_ayp.bmN();
            c04902_ayQ.ids = new ArrayList<String>();
            for (C04851_axS c04851_axS : this.bmv()) {
                c04902_ayQ.ids.add(((C04899_ayN)c04851_axS).aLy().toString());
            }
            this.cop.accept("FULL_UPDATE", c04902_ayQ);
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    @Override
    public void a(int n, C04851_axS c04851_axS) {
        if (!(c04851_axS instanceof C04899_ayN)) {
            c04851_axS = new C04899_ayN(c04851_axS, this);
        }
        C04899_ayN c04899_ayN = (C04899_ayN)c04851_axS;
        this.coo.put(c04899_ayN.aLy(), c04899_ayN);
        super.a(n, c04851_axS);
        C04901_ayP c04901_ayP = new C04901_ayP();
        c04901_ayP.index = n;
        c04901_ayP.waypoint = c04851_axS;
        c04901_ayP.uuid = c04899_ayN.aLy().toString();
        this.cop.accept("ADD_WAYPOINT", c04901_ayP);
    }

    @Override
    public void a(C04851_axS c04851_axS) {
        if (!(c04851_axS instanceof C04899_ayN)) {
            c04851_axS = new C04899_ayN(c04851_axS, this);
        }
        C04899_ayN c04899_ayN = (C04899_ayN)c04851_axS;
        this.coo.put(c04899_ayN.aLy(), c04899_ayN);
        super.a(c04851_axS);
        C04901_ayP c04901_ayP = new C04901_ayP();
        c04901_ayP.index = -1;
        c04901_ayP.waypoint = c04851_axS;
        c04901_ayP.uuid = c04899_ayN.aLy().toString();
        this.cop.accept("ADD_WAYPOINT", c04901_ayP);
    }

    @Override
    public void b(C04851_axS c04851_axS) {
        if (!(c04851_axS instanceof C04899_ayN)) {
            throw new IllegalArgumentException("Cant remove normal waypoint from SyncedWaypointGroup!");
        }
        C04899_ayN c04899_ayN = (C04899_ayN)c04851_axS;
        super.b(c04899_ayN);
        this.coo.remove(c04899_ayN.aLy());
        this.cop.accept("REMOVE_WAYPOINT", c04899_ayN.aLy().toString());
    }

    public void gO(boolean bl) {
        for (C03786_adN c03786_adN : this.com.values().toArray(new C03786_adN[0])) {
            c03786_adN.accept(bl);
        }
    }

    public UUID e(C03786_adN<Boolean> c03786_adN) {
        UUID uUID = UUID.randomUUID();
        this.com.put(uUID, c03786_adN);
        return uUID;
    }

    public void F(UUID uUID) {
        this.com.remove(uUID);
    }

    public void bna() {
        this.com.clear();
    }

    @Override
    public void bms() {
        C04903_ayR c04903_ayR = new C04903_ayR();
        c04903_ayR.enabled = this.isEnabled();
        c04903_ayR.renderConditions = this.renderConditions;
        c04903_ayR.visualOptions = this.bmw();
        c04903_ayR.renderMode = this.bmx();
        this.cop.accept("UPDATE_GROUP", c04903_ayR);
    }

    public void a(C04899_ayN c04899_ayN) {
        C04904_ayS c04904_ayS = new C04904_ayS();
        c04904_ayS.uuid = c04899_ayN.aLy().toString();
        c04904_ayS.waypoint = c04899_ayN;
        this.cop.accept("UPDATE_WAYPOINT", c04904_ayS);
    }

    @Override
    public void sort() {
        super.sort();
        this.bnb();
    }

    public void gP(boolean bl) {
        this.coq = bl;
    }
}

