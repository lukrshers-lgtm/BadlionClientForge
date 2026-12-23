/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04323_anU;
import net.badlion.a.C04324_anV;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04325_anW
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C04325_anW.class);
    private UUID bBW;
    private C04324_anV bCM;
    private Map<String, Consumer<C04324_anV>> bCN = new HashMap<String, Consumer<C04324_anV>>();
    private boolean failed;
    private boolean Nd;

    @C04049_aiL(aDU=5)
    private void Cz() {
        this.aQS();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(String string, Consumer<C04324_anV> consumer) {
        if (this.failed) {
            return;
        }
        if (this.aQT()) {
            consumer.accept(this.bCM);
            return;
        }
        C04325_anW c04325_anW = this;
        synchronized (c04325_anW) {
            this.bCN.put(string, consumer);
        }
    }

    public void aQS() {
        if (this.aQT() || this.Nd || this.failed) {
            return;
        }
        this.Nd = true;
        this.bCM = null;
        this.bBW = null;
        C05125_db.jp.l(() -> {
            try {
                UUID uUID = C05125_db.minecraft.UQ().WM();
                LOGGER.info("Fetching initial skyblock stats for player: {}", (Object)uUID);
                String string = C05125_db.iR.toJson((Object)new C04323_anU(uUID));
                LOGGER.info("Checking initial skyblock stats request : '{}'", (Object)string);
                String string2 = C05125_db.getInstance().getWrapper().getHypixelData(string);
                LOGGER.info("Checking initial skyblock stats response : '{}'", (Object)string2);
                C04324_anV c04324_anV = (C04324_anV)C05125_db.iR.fromJson(string2, C04324_anV.class);
                if (c04324_anV == null || c04324_anV.allProfiles == null) {
                    throw new IllegalStateException("Failed to load profile data!");
                }
                C05125_db.jp.b(() -> {
                    C04325_anW c04325_anW = this;
                    synchronized (c04325_anW) {
                        this.bCM = c04324_anV;
                        this.bBW = uUID;
                        this.bCN.values().forEach(consumer -> consumer.accept(this.bCM));
                        this.bCN.clear();
                        this.Nd = false;
                    }
                }, 0L);
            }
            catch (Throwable throwable) {
                LOGGER.warn("Error checking initial skyblock : " + throwable.getMessage());
                C04325_anW c04325_anW = this;
                synchronized (c04325_anW) {
                    this.bCN.clear();
                    this.Nd = false;
                    this.failed = true;
                }
            }
        });
    }

    private boolean aQT() {
        return this.bCM != null && this.bBW.equals(C05125_db.minecraft.lT().getPlayerUUID());
    }
}

