/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  org.joml.Vector2d
 *  org.joml.Vector2dc
 */
package net.badlion.a;

import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04377_aoV;
import net.badlion.a.C05125_db;
import net.badlion.a.C05221_fR;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.util.C07034_ci;
import org.joml.Vector2d;
import org.joml.Vector2dc;

public class C04379_aoX {
    private static final Map<C04377_aoV, N05561_c> bEA = new HashMap<C04377_aoV, N05561_c>();
    private static final C02797_aCO bEB = new C02797_aCO(0.0f, 1.0f, 0.0f, 1.0f);
    public static final Pattern bEC;
    private final List<N05559_a> bED = new ArrayList<N05559_a>();

    public void b(C05221_fR c05221_fR) {
        if (!c05221_fR.lM().equals("random.explode") && !c05221_fR.lM().equals("entity.generic.explode") || !C02524_XH.F(c05221_fR.lR(), 0.6, 1.0E-5)) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C04377_aoV c04377_aoV = C04083_ait.bhG.aGK();
        if (c04377_aoV == null) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (C04083_ait.bhG.aGR() && c04083_ait.slayerMinibossDisableWhenBoss.isTrue()) {
            return;
        }
        if (Math.abs(c05221_fR.lP() - c02374_UQ.lP()) > 5.0 || Math.abs(c05221_fR.lO() - c02374_UQ.lO()) > 20.0 || Math.abs(c05221_fR.lQ() - c02374_UQ.lQ()) > 20.0) {
            return;
        }
        if (c04083_ait.slayerMinibossSpawnAlert.isTrue()) {
            C04083_ait.bhb.a(C06479_u.N07949_b.MINIBOSS_SPAWN, System.currentTimeMillis());
        }
        if (c04083_ait.slayerMinibossSpawnPing.isTrue()) {
            c02374_UQ.b("random.orb", 1.0f, 1.0f);
        }
    }

    public void update() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C04377_aoV c04377_aoV = C04083_ait.bhG.aGK();
        if (c04377_aoV == null) {
            return;
        }
        N05561_c n05561_c = bEA.get((Object)c04377_aoV);
        this.bED.clear();
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (C04083_ait.bhG.aGR() && c04083_ait.slayerMinibossDisableWhenBoss.isTrue()) {
            return;
        }
        for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
            String string;
            Matcher matcher;
            String string2;
            if (!c02367_UJ.WP() || c02367_UJ.Xw() <= 0.0f || (string2 = c02367_UJ.WR()) == null || !(matcher = bEC.matcher(string = C02489_WZ.getTextWithoutFormattingCodes(string2).trim())).matches() || matcher.group("name") == null) continue;
            String string3 = matcher.group("name");
            if (c04083_ait.slayerMinibossHighlight.isTrue() && n05561_c.bEG.contains(string3)) {
                this.bED.add(new N05559_a(c02367_UJ, N05560_b.SLAYER, c04377_aoV));
            }
            if (!c04083_ait.slayerAreaMinibossHighlight.isTrue() || !n05561_c.bEH.contains(string3)) continue;
            this.bED.add(new N05559_a(c02367_UJ, N05560_b.AREA, c04377_aoV));
        }
    }

    public void cZ(float f2) {
        C04377_aoV c04377_aoV = C04083_ait.bhG.aGK();
        if (c04377_aoV == null) {
            return;
        }
        for (N05559_a n05559_a : this.bED) {
            n05559_a.cM(f2);
        }
    }

    static {
        bEA.put(C04377_aoV.REVENANT, new N05561_c((Set<String>)ImmutableSet.of((Object)"Revenant Sycophant", (Object)"Revenant Champion", (Object)"Deformed Revenant", (Object)"Atoned Champion", (Object)"Atoned Revenant"), (Set<String>)ImmutableSet.of((Object)"Golden Ghoul"), new C02797_aCO(1.0f, 0.6666667f, 0.0f, 1.0f), (Vector2dc)new Vector2d(1.0, 2.0)));
        bEA.put(C04377_aoV.TARANTULA, new N05561_c((Set<String>)ImmutableSet.of((Object)"Tarantula Vermin", (Object)"Tarantula Beast", (Object)"Mutant Tarantula"), Collections.emptySet(), null, (Vector2dc)new Vector2d(2.0, 1.0)));
        bEA.put(C04377_aoV.SVEN, new N05561_c((Set<String>)ImmutableSet.of((Object)"Pack Enforcer", (Object)"Sven Follower", (Object)"Sven Alpha"), (Set<String>)ImmutableSet.of((Object)"Old Wolf", (Object)"Soul of the Alpha"), new C02797_aCO(0.0f, 0.6666667f, 0.6666667f, 1.0f), (Vector2dc)new Vector2d(1.0, 1.0)));
        bEA.put(C04377_aoV.VOIDGLOOM, new N05561_c((Set<String>)ImmutableSet.of((Object)"Voidling Devotee", (Object)"Voidling Radical", (Object)"Voidcrazed Maniac"), (Set<String>)ImmutableSet.of((Object)"Voidling Extremist"), new C02797_aCO(1.0f, 0.33333334f, 1.0f, 1.0f), (Vector2dc)new Vector2d(1.0, 3.0)));
        bEA.put(C04377_aoV.INFERNO_DEMONLORD, new N05561_c((Set<String>)ImmutableSet.of((Object)"Flare Demon", (Object)"Kindleheart Demon", (Object)"Burningsoul Demon"), (Set<String>)ImmutableSet.of((Object)"Millenia-Aged Blaze"), new C02797_aCO(0.6666667f, 0.0f, 0.0f, 1.0f), (Vector2dc)new Vector2d(1.0, 2.0)));
        bEA.put(C04377_aoV.RIFTSTALKER_BLOODFIEND, new N05561_c((Set<String>)ImmutableSet.of(), (Set<String>)ImmutableSet.of(), new C02797_aCO(0.6666667f, 0.0f, 0.0f, 1.0f), (Vector2dc)new Vector2d(1.0, 2.0)));
        bEC = Pattern.compile("(?:\\[Lv\\d+\\] )?(?<name>[a-zA-Z ]+) [\\d+,.]+\\w?(?:\\/[\\d+,.]+\\w?)?.");
    }

    private static class N05561_c {
        public final Set<String> bEG;
        public final Set<String> bEH;
        public final C02797_aCO bEI;
        public final Vector2dc bEJ;

        public N05561_c(Set<String> set, Set<String> set2, C02797_aCO c02797_aCO, Vector2dc vector2dc) {
            this.bEG = set;
            this.bEH = set2;
            this.bEI = c02797_aCO;
            this.bEJ = vector2dc;
        }
    }

    private static enum N05560_b {
        SLAYER,
        AREA;

    }

    private static class N05559_a {
        private final C02367_UJ qw;
        private final N05560_b bEE;
        private final C04377_aoV bEF;

        public N05559_a(C02367_UJ c02367_UJ, N05560_b n05560_b, C04377_aoV c04377_aoV) {
            this.qw = c02367_UJ;
            this.bEE = n05560_b;
            this.bEF = c04377_aoV;
        }

        public void cM(float f2) {
            N05561_c n05561_c = (N05561_c)bEA.get((Object)this.bEF);
            C02797_aCO c02797_aCO = this.bEE == N05560_b.AREA ? n05561_c.bEI : bEB;
            C07034_ci.a(this.qw, n05561_c.bEJ.x(), -n05561_c.bEJ.y(), c02797_aCO, 2.0f, false, true, f2);
        }
    }
}

