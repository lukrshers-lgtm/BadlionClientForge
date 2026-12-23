/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C01742_IU;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;

class C01743_IV
implements Runnable {
    final /* synthetic */ C01742_IU amf;

    C01743_IV(C01742_IU c01742_IU) {
        this.amf = c01742_IU;
    }

    @Override
    public void run() {
        List<C02804_aCV> list;
        C06869_a c06869_a = C05125_db.getInstance().eY().bsd();
        boolean bl = false;
        if (c06869_a != null) {
            list = C05125_db.getInstance().eY().bsd().buL();
            block3: for (C02804_aCV object : list) {
                switch (object.brw()) {
                    case INSIDER_NAMETAG_ICON: 
                    case INSIDER_NAMETAG_MESSAGE: 
                    case INSIDER_NAMETAG_BORDER: {
                        bl = true;
                        break block3;
                    }
                    default: {
                        continue block3;
                    }
                }
            }
        }
        if (!bl) {
            list = new ArrayList<C02804_aCV>();
            for (Map.Entry entry : C01740_IS.a(this.amf.ame).entrySet()) {
                if (!((C01739_IR)entry.getValue()).Hx()) continue;
                list.add((C02804_aCV)entry.getKey());
                if (!C01740_IS.b(this.amf.ame).equals(entry.getValue())) continue;
                this.amf.ame.cE("Dark");
            }
            for (String string : list) {
                C01740_IS.a(this.amf.ame).remove(string);
            }
        }
    }
}

