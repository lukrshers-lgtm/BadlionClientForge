/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01831_KD;
import net.badlion.a.C01834_KG;
import net.badlion.a.C01836_KI;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04055_aiR;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04145_akB;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04172_akc;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C06486_B
extends C04055_aiR {
    @C02746_aBQ
    @C04051_aiN
    private C02797_aCO backgroundColor = new C02797_aCO(Integer.MIN_VALUE);
    private final transient Map<String, Long> bHz = new LinkedHashMap<String, Long>();
    private transient int bHA = 0;
    private transient int bHB = 0;
    private final transient C01834_KG bHC;
    private final transient C01837_KJ bHD = new C01837_KJ().r(() -> (Object)((Object)C02489_WZ.BOLD) + C01883_LC.b("Available Revives: {0}", this.bHA)).s(() -> C04054_aiQ.getSkyblockAddons().healersHudHeaderColor);
    private final transient C01878_Ky bHE;
    private final transient C01878_Ky bHF;
    @C04045_aiH
    private final transient C04170_aka.N05315_a bti;

    public C06486_B() {
        super("HealersCooldownHud", C04053_aiP.DUNGEONS);
        this.bHC = new C01834_KG(true).b(this.bHD);
        this.bHE = new C01831_KD(new C01836_KI(this.bHC).bx(2.0f)).g(() -> this.backgroundColor);
        this.bHF = new C01831_KD(new C01836_KI(new C01834_KG(true).b(new C01837_KJ().r(() -> (Object)((Object)C02489_WZ.BOLD) + C01883_LC.b("Available Revives: 3", new Object[0])).s(() -> C04054_aiQ.getSkyblockAddons().healersHudHeaderColor)).b(new C01834_KG().b(new C01837_KJ("Player 1: ").s(() -> C04054_aiQ.getSkyblockAddons().healersHudNamesColor)).b(new C01837_KJ("1").s(() -> C04054_aiQ.getSkyblockAddons().healersHudReviveReadyColor))).b(new C01834_KG().b(new C01837_KJ("Player 2: ").s(() -> C04054_aiQ.getSkyblockAddons().healersHudNamesColor)).b(new C01837_KJ("2").s(() -> C04054_aiQ.getSkyblockAddons().healersHudReviveReadyColor))).b(new C01834_KG().b(new C01837_KJ("Player 3: ").s(() -> C04054_aiQ.getSkyblockAddons().healersHudNamesColor)).b(new C01837_KJ("0").s(() -> C04054_aiQ.getSkyblockAddons().healersHudReviveReadyColor)))).bx(2.0f)).g(() -> this.backgroundColor);
        this.bti = new C04170_aka.N05315_a().b(Pattern.compile(" \u2763 (?<revivedPlayer>\\w+) was revived by (?<reviver>\\w+)!")).a(C04172_akc.bqF).a((C04171_akb c04171_akb, Matcher matcher) -> {
            String string = matcher.group("revivedPlayer");
            String string2 = matcher.group("reviver");
            if (this.bHz.getOrDefault(string2, 0L) > System.currentTimeMillis()) {
                return;
            }
            C04083_ait.bhE.aJB().ifPresent(c04246_alx -> c04246_alx.hE(string2).ifPresent(c04199_alC2 -> {
                if (c04199_alC2.aJE() != C04145_akB.HEALER) {
                    return;
                }
                if (c04199_alC2.aLv() > 0 && string.equals(string2)) {
                    return;
                }
                long l = c04246_alx.aKP().stream().filter(c04199_alC -> c04199_alC.aJE() == C04145_akB.HEALER).count();
                int n = 100 - c04199_alC2.aLu() - (l == 1L ? 10 : 0);
                this.bHz.put(string2, System.currentTimeMillis() + (long)n * 1000L);
            }));
        });
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Healer Cooldowns", new Object[0]), c04083_ait.showDungeonsHealerCooldownDisplay, c04083_ait.refreshSettings), this.aDW(), runnable).b(c04083_ait.showDungeonsHealerCooldownDisplay.isTrue(), new C04238_alp(C01883_LC.b("Colors", new Object[0]), (MutableBoolean)null, null).b(new C02659_Zk(C01883_LC.b("Header", new Object[0]), c04083_ait.healersHudHeaderColor), new C02659_Zk(C01883_LC.b("Names", new Object[0]), c04083_ait.healersHudNamesColor), new C02659_Zk(C01883_LC.b("Cooldown", new Object[0]), c04083_ait.healersHudCooldownColor), new C02659_Zk(C01883_LC.b("Ready", new Object[0]), c04083_ait.healersHudReviveReadyColor), new C02659_Zk(C01883_LC.b("Background", new Object[0]), this.backgroundColor)));
    }

    @C04049_aiL(aDU=20)
    private void aTx() {
        C04083_ait.bhE.aJB().ifPresent(c04246_alx -> {
            Collection<C04199_alC> collection = c04246_alx.aKP();
            this.bHA = collection.stream().mapToInt(this::e).sum();
            if (this.bHB != collection.size()) {
                this.bHC.Lh();
                this.bHC.b(this.bHD);
                C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
                collection.forEach(c04199_alC -> this.bHC.b(new C01834_KG().b(new C01837_KJ().r(() -> c04199_alC.fs(false) + ": ").s(() -> c04083_ait.healersHudNamesColor)).b(new C01837_KJ().r(() -> String.valueOf(this.e((C04199_alC)c04199_alC))).s(() -> this.e((C04199_alC)c04199_alC) > 0 ? c04083_ait.healersHudReviveReadyColor : c04083_ait.healersHudCooldownColor))));
                this.bHB = collection.size();
            }
        });
    }

    private int e(C04199_alC c04199_alC) {
        int n = c04199_alC.aLv();
        if (c04199_alC.aJE() == C04145_akB.HEALER && this.bHz.getOrDefault(c04199_alC.fs(false), 0L) < System.currentTimeMillis()) {
            ++n;
        }
        return n;
    }

    @C04045_aiH
    private void a(C05206_fC c05206_fC) {
        if (C05125_db.getInstance().fD().isOpen()) {
            this.e(this.bHF);
            return;
        }
        this.e(this.bHE);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (!super.isEnabled() || c04083_ait.showDungeonsHealerCooldownDisplay.isFalse()) {
            return false;
        }
        if (C05125_db.getInstance().fD().isOpen()) {
            return true;
        }
        return C04617_asx.isInDungeon() && C04083_ait.bhE.aJB().isPresent();
    }

    @Override
    protected C05203_f aDY() {
        return new C05097_d(C05521_l.TOP_LEFT, 0.0f, 0.0f, 2.0f);
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Healer Cooldowns", new Object[0]);
    }

    @Override
    public void disable() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showDungeonsHealerCooldownDisplay.setValue(false);
    }
}

