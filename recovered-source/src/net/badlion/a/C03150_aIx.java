/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03104_aID;
import net.badlion.a.C03105_aIE;
import net.badlion.a.C03106_aIF;
import net.badlion.a.C03107_aIG;
import net.badlion.a.C03110_aIJ;
import net.badlion.a.C03112_aIL;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C03149_aIw;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;

class C03150_aIx
implements Runnable {
    final /* synthetic */ C03149_aIw cBC;

    C03150_aIx(C03149_aIw c03149_aIw) {
        this.cBC = c03149_aIw;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Object object;
                Object object2;
                Object object3;
                C07049_cx c07049_cx = C03149_aIw.a(this.cBC).getAndSet(null);
                if (c07049_cx != null) {
                    object3 = new C03105_aIE();
                    ((C03105_aIE)object3).requestType = C03104_aID.GET_CATEGORIES;
                    object2 = C05125_db.getInstance().getWrapper().contactOnlineResourcePacks(C05125_db.iR.toJson(object3));
                    object = (C03106_aIF)C05125_db.iR.fromJson((String)object2, C03106_aIF.class);
                    if (((C03106_aIF)object).success) {
                        c07049_cx.update(((C03106_aIF)object).categories);
                    } else {
                        C03149_aIw.eR().error("Failed to load RP24 categories : " + (Object)((Object)((C03106_aIF)object).reason));
                    }
                }
                if ((object3 = (Pair)C03149_aIw.b(this.cBC).getAndSet(null)) != null) {
                    Integer n;
                    Integer n2;
                    C03112_aIL c03112_aIL;
                    object2 = (C03105_aIE)((Pair)object3).getA();
                    object = C05125_db.getInstance().getWrapper().contactOnlineResourcePacks(C05125_db.iR.toJson(object2));
                    if (((C03105_aIE)object2).requestType != C03104_aID.GET_RESOURCE_PACKS_BY_CATEGORY) {
                        c03112_aIL = (C03110_aIJ)C05125_db.iR.fromJson((String)object, C03110_aIJ.class);
                        if (c03112_aIL.success) {
                            C03149_aIw.a(this.cBC, c03112_aIL.resourcePacks);
                            ((C07049_cx)((Pair)object3).getB()).update(c03112_aIL.resourcePacks);
                            this.cBC.cBz.clear();
                            for (C03114_aIN c03114_aIN : c03112_aIL.resourcePacks) {
                                c03114_aIN.thumbnailKey = "rp_24_" + c03114_aIN.rp_id;
                                this.cBC.cBz.add(c03114_aIN);
                                for (C03114_aIN.N04090_a n04090_a : c03114_aIN.screenshots) {
                                    n2 = C03149_aIw.cBw;
                                    n = C03149_aIw.cBw = Integer.valueOf(C03149_aIw.cBw + 1);
                                    n04090_a.screenshotKey = "rp_24_ss_" + n2;
                                }
                            }
                        } else {
                            C03149_aIw.eR().error("Failed to load RP24 packs for " + object2 + " : " + (Object)((Object)c03112_aIL.reason));
                            ((C07049_cx)((Pair)object3).getB()).update(null);
                        }
                    } else {
                        c03112_aIL = (C03107_aIG)C05125_db.iR.fromJson((String)object, C03107_aIG.class);
                        if (((C03107_aIG)c03112_aIL).success) {
                            C03149_aIw.a(this.cBC, ((C03107_aIG)c03112_aIL).category.data);
                            ((C07049_cx)((Pair)object3).getB()).update(((C03107_aIG)c03112_aIL).category.data);
                            this.cBC.cBz.clear();
                            for (C03114_aIN c03114_aIN : ((C03107_aIG)c03112_aIL).category.data) {
                                c03114_aIN.thumbnailKey = "rp_24_" + c03114_aIN.rp_id;
                                this.cBC.cBz.add(c03114_aIN);
                                for (C03114_aIN.N04090_a n04090_a : c03114_aIN.screenshots) {
                                    n2 = C03149_aIw.cBw;
                                    n = C03149_aIw.cBw = Integer.valueOf(C03149_aIw.cBw + 1);
                                    n04090_a.screenshotKey = "rp_24_ss_" + n2;
                                }
                            }
                        } else {
                            C03149_aIw.eR().error("Failed to load RP24 packs by category for " + object2 + " : " + (Object)((Object)((C03107_aIG)c03112_aIL).reason));
                            ((C07049_cx)((Pair)object3).getB()).update(null);
                        }
                    }
                }
            }
            catch (Throwable throwable) {
                C03149_aIw.eR().error("Failed to execute RP24 native : " + throwable.getMessage(), throwable);
            }
            try {
                Thread.sleep(1L);
            }
            catch (InterruptedException interruptedException) {
                return;
            }
        }
    }
}

