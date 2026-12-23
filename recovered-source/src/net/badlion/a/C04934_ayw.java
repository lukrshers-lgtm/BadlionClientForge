/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Map;
import java.util.function.Function;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01777_JC;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02584_YO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04152_akI;
import net.badlion.a.C04153_akJ;
import net.badlion.a.C04474_aqM;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04849_axQ;
import net.badlion.a.C04854_axV;
import net.badlion.a.C04894_ayI;
import net.badlion.a.C04927_ayp;
import net.badlion.a.C04935_ayx;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum C04934_ayw {
    TYPE(C01883_LC.cW("Type"), new N06255_f(true, C01883_LC.cW("Singleplayer"), C01883_LC.cW("Multiplayer")), c04849_axQ -> C05125_db.minecraft.Vu() ? "Singleplayer" : "Multiplayer", null, null, (c04927_ayp, object) -> c04927_ayp.writeString((String)object), (c04854_axV, n) -> c04854_axV.readString()),
    WORLD(C01883_LC.cW("World"), (N06254_e)new N06256_g(null), c04849_axQ -> C05125_db.minecraft.VL(), "", TYPE, object -> object.equals("Singleplayer"), (c04927_ayp, object) -> c04927_ayp.writeString((String)object), (c04854_axV, n) -> c04854_axV.readString()),
    SERVER(C01883_LC.cW("Server"), new N06256_g(null), c04849_axQ -> C05125_db.minecraft.Vz(), "", TYPE, object -> object.equals("Multiplayer"), object -> object.equals(C05125_db.minecraft.Vz()) || C05125_db.iS.bEj().matcher((String)object).matches() && C05125_db.iS.atB(), (c04927_ayp, object) -> c04927_ayp.writeString((String)object), (c04854_axV, n) -> c04854_axV.readString()),
    WORLD_DIMENSION(C01883_LC.cW("Dimension"), new N06253_d<C02537_XU>(C02537_XU.class, C02537_XU::getDisplay), c04849_axQ -> C05125_db.minecraft.kA().anj(), WORLD, object -> true, (c04927_ayp, object) -> c04927_ayp.writeByte(((C02537_XU)((Object)((Object)object))).getId()), (c04854_axV, n) -> C02537_XU.fromMinecraftId(c04854_axV.readByte())),
    SERVER_DIMENSION(C01883_LC.cW("Dimension"), new N06253_d<C02537_XU>(C02537_XU.class, C02537_XU::getDisplay), c04849_axQ -> C05125_db.minecraft.kA().anj(), SERVER, object -> !C05125_db.iS.bEj().matcher((String)object).matches(), (c04927_ayp, object) -> c04927_ayp.writeByte(((C02537_XU)((Object)((Object)object))).getId()), (c04854_axV, n) -> C02537_XU.fromMinecraftId(c04854_axV.readByte())),
    HYPIXEL_MINIGAME(C01883_LC.cW("Hypixel Minigame"), (N06254_e)new N06256_g(null), c04849_axQ -> {
        C03255_aKw.N04287_b n04287_b = C05125_db.iS.bEc();
        if (n04287_b == null) {
            return null;
        }
        return n04287_b.bEl();
    }, "", SERVER, object -> C05125_db.iS.bEj().matcher((String)object).matches(), (c04927_ayp, object) -> c04927_ayp.writeString((String)object), (c04854_axV, n) -> c04854_axV.readString()),
    SKYBLOCK_ISLAND(C01883_LC.cW("Skyblock Island"), new N06253_d<C04617_asx.N05870_b>(C04617_asx.N05870_b.class, C04617_asx.N05870_b::getTablistName), c04849_axQ -> C04617_asx.getCurrentIsland(), (Object)((Object)C04617_asx.N05870_b.HUB), HYPIXEL_MINIGAME, object -> object.equals("SKYBLOCK"), (c04927_ayp, object) -> c04927_ayp.ar(((C04617_asx.N05870_b)((Object)((Object)object))).ordinal()), (c04854_axV, n) -> C04617_asx.N05870_b.values()[(int)c04854_axV.bmF()]),
    DUNGEON_FLOOR(C01883_LC.cW("Dungeon Floor"), new N06253_d<C04146_akC>(C04146_akC.class, C04146_akC::getNameTranslated), c04849_axQ -> C04083_ait.bhE.aJf(), (Object)((Object)C04146_akC.FLOOR_VII), SKYBLOCK_ISLAND, object -> object == C04617_asx.N05870_b.DUNGEON, (c04927_ayp, object) -> c04927_ayp.ar(((C04146_akC)((Object)((Object)object))).ordinal()), (c04854_axV, n) -> C04146_akC.values()[(int)c04854_axV.bmF()]),
    KUUDRA_PHASE(C01883_LC.cW("Kuudra Phase"), (N06254_e)new N06255_f(true, C01883_LC.cW("Supplies"), C01883_LC.cW("Build Ballista"), C01883_LC.cW("Fuel Ballista"), C01883_LC.cW("Killed"), C01883_LC.cW("P5")), c04849_axQ -> C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aCT().aVI(), "Supplies", SKYBLOCK_ISLAND, object -> object == C04617_asx.N05870_b.KUUDRA, (c04927_ayp, object) -> c04927_ayp.writeString((String)object), (c04854_axV, n) -> c04854_axV.readString()),
    FLOOR_TIMER(C01883_LC.cW("Floor Running Timer"), new N06253_d<C04153_akJ>(C04153_akJ.class, c04849_axQ -> C04153_akJ.getTimers((C04146_akC)((Object)((Object)c04849_axQ.a(DUNGEON_FLOOR)))).toArray(new C04153_akJ[0]), C04153_akJ::getName), c04849_axQ -> {
        if (C04083_ait.bhE.aJf() != c04849_axQ.a(DUNGEON_FLOOR)) {
            return null;
        }
        for (Map.Entry<C04153_akJ, C04152_akI> entry : C04474_aqM.bQn.entrySet()) {
            if (!entry.getValue().isActive()) continue;
            return entry.getKey();
        }
        return null;
    }, (Object)((Object)C04153_akJ.BLOOD_OPEN), DUNGEON_FLOOR, object -> true, object -> {
        C04152_akI c04152_akI = C04474_aqM.bQn.get(object);
        return c04152_akI != null && c04152_akI.isActive();
    }, (c04927_ayp, object) -> c04927_ayp.writeString(((C04153_akJ)((Object)((Object)object))).name()), (c04854_axV, n) -> C04153_akJ.valueOf(c04854_axV.readString()));

    private static final Logger LOGGER;
    private final String optionName;
    private final N06254_e conditionType;
    private final Function<C04849_axQ, Object> defaul;
    private final Object forcedDefault;
    private final C04934_ayw dependancy;
    private final Function<Object, Boolean> shouldShowSetting;
    private final Function<Object, Boolean> shouldShowWaypoint;
    private final N06252_c encoder;
    private final N06250_a decoder;

    private C04934_ayw(String string2, N06254_e n06254_e, Function<C04849_axQ, Object> function, C04934_ayw c04934_ayw, Function<Object, Boolean> function2, N06252_c n06252_c, N06250_a n06250_a) {
        this(string2, n06254_e, function, null, c04934_ayw, function2, object -> object.equals(function.apply(null)), n06252_c, n06250_a);
    }

    private C04934_ayw(String string2, N06254_e n06254_e, Function<C04849_axQ, Object> function, C04934_ayw c04934_ayw, Function<Object, Boolean> function2, Function<Object, Boolean> function3, N06252_c n06252_c, N06250_a n06250_a) {
        this(string2, n06254_e, function, null, c04934_ayw, function2, function3, n06252_c, n06250_a);
    }

    private C04934_ayw(String string2, N06254_e n06254_e, Function<C04849_axQ, Object> function, Object object2, C04934_ayw c04934_ayw, Function<Object, Boolean> function2, N06252_c n06252_c, N06250_a n06250_a) {
        this(string2, n06254_e, function, object2, c04934_ayw, function2, object -> object.equals(function.apply(null)), n06252_c, n06250_a);
    }

    private C04934_ayw(String string2, N06254_e n06254_e, Function<C04849_axQ, Object> function, Object object, C04934_ayw c04934_ayw, Function<Object, Boolean> function2, Function<Object, Boolean> function3, N06252_c n06252_c, N06250_a n06250_a) {
        this.optionName = string2;
        this.conditionType = n06254_e;
        this.defaul = function;
        this.forcedDefault = object;
        this.dependancy = c04934_ayw;
        this.shouldShowSetting = function2;
        this.shouldShowWaypoint = function3;
        this.encoder = n06252_c;
        this.decoder = n06250_a;
    }

    public Object getDefault(C04849_axQ c04849_axQ) {
        try {
            return this.defaul.apply(c04849_axQ);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public boolean shouldShowSetting(C04849_axQ c04849_axQ) {
        if (this.dependancy == null) {
            return true;
        }
        return this.dependancy.shouldShowSetting(c04849_axQ) && c04849_axQ.b(this.dependancy).isTrue() && this.shouldShowSetting.apply(c04849_axQ.a(this.dependancy)) != false;
    }

    public boolean shouldShowWaypoint(C04849_axQ c04849_axQ) {
        Boolean bl = c04849_axQ.d(this);
        if (bl != null) {
            return bl;
        }
        return this.shouldShowWaypoint.apply(c04849_axQ.a(this));
    }

    public Object ensureCorrectType(Object object) {
        return this.conditionType.ensureCorrectType(object);
    }

    public void writeVal(C04927_ayp c04927_ayp, Object object) {
        this.encoder.encode(c04927_ayp, object);
    }

    public Object readVal(C04854_axV c04854_axV, int n) {
        return this.decoder.decode(c04854_axV, n);
    }

    public C02584_YO<?, ?> buildOption(C04849_axQ c04849_axQ, Runnable runnable) {
        return new C04894_ayI(C01883_LC.translate(this.optionName, new Object[0]), c04849_axQ.b(this), c04849_axQ.b(this).isFalse() ? null : this.conditionType.a(c04849_axQ, c04849_axQ.a(this), object -> {
            c04849_axQ.a(this, object);
            C05125_db.jp.b(runnable, 50L);
        }), () -> {
            if (c04849_axQ.a(this) == null) {
                Object object = this.getDefault(c04849_axQ);
                if (object == null) {
                    object = this.forcedDefault;
                }
                if (object == null) {
                    LOGGER.warn("No forced default value for " + (Object)((Object)this));
                }
                c04849_axQ.a(this, object);
                c04849_axQ.b(this).setValue(true);
            }
            runnable.run();
        }, () -> {
            c04849_axQ.a(this, this.getDefault(c04849_axQ));
            runnable.run();
        });
    }

    static {
        LOGGER = LogManager.getLogger(C04934_ayw.class);
    }

    private static class N06253_d<T extends Enum<T>>
    extends N06251_b<T> {
        private final Class<T> type;
        private final Function<C04849_axQ, T[]> cnJ;
        private final Function<T, String> cnK;

        public N06253_d(Class<T> clazz) {
            this(clazz, c04849_axQ -> (Enum[])clazz.getEnumConstants(), null);
        }

        public N06253_d(Class<T> clazz, Function<T, String> function) {
            this(clazz, c04849_axQ -> (Enum[])clazz.getEnumConstants(), function);
        }

        public N06253_d(Class<T> clazz, Function<C04849_axQ, T[]> function, Function<T, String> function2) {
            super(null);
            this.type = clazz;
            this.cnJ = function;
            if (function2 == null) {
                function2 = Enum::name;
            }
            this.cnK = function2;
        }

        @Override
        public Object ensureCorrectType(Object object) {
            if (object instanceof String) {
                try {
                    return Enum.valueOf(this.type, (String)object);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    return null;
                }
            }
            return super.ensureCorrectType(object);
        }

        protected T[] c(C04849_axQ c04849_axQ) {
            return (Enum[])this.cnJ.apply(c04849_axQ);
        }

        protected String f(T t) {
            return this.cnK.apply(t);
        }

        @Override
        protected /* synthetic */ String format(Object object) {
            return this.f((Enum)object);
        }

        @Override
        protected /* synthetic */ Object[] b(C04849_axQ c04849_axQ) {
            return this.c(c04849_axQ);
        }
    }

    private static class N06255_f
    extends N06251_b<String> {
        private final boolean cnL;
        private final String[] cnM;

        public N06255_f(boolean bl, String ... stringArray) {
            super(null);
            this.cnL = bl;
            this.cnM = stringArray;
        }

        protected String[] d(C04849_axQ c04849_axQ) {
            return this.cnM;
        }

        @Override
        protected String format(String string) {
            return this.cnL ? C01883_LC.translate(string, new Object[0]) : string;
        }

        @Override
        protected /* synthetic */ Object[] b(C04849_axQ c04849_axQ) {
            return this.d(c04849_axQ);
        }
    }

    private static abstract class N06251_b<T>
    implements N06254_e {
        private N06251_b() {
        }

        @Override
        public C06310_zu<?> a(C04849_axQ c04849_axQ, Object object, C07049_cx<Object> c07049_cx) {
            C01489_Dg<Object> c01489_Dg = new C01489_Dg<Object>(object, this.b(c04849_axQ), c07049_cx, this::format);
            C01777_JC.b(c01489_Dg, 0.0f);
            c01489_Dg.bT("waypoint-group-list-rendermode");
            return c01489_Dg;
        }

        protected abstract T[] b(C04849_axQ var1);

        protected abstract String format(T var1);

        /* synthetic */ N06251_b(C04935_ayx c04935_ayx) {
            this();
        }
    }

    private static class N06256_g
    implements N06254_e {
        private N06256_g() {
        }

        @Override
        public C06310_zu<?> a(C04849_axQ c04849_axQ, Object object, C07049_cx<Object> c07049_cx) {
            C01518_EI c01518_EI = new C01518_EI("", (String)object);
            C01777_JC.b(c01518_EI, 0.0f);
            c01518_EI.Eg().t(c07049_cx::update);
            c01518_EI.Eg().r(c07049_cx::update);
            return c01518_EI;
        }

        /* synthetic */ N06256_g(C04935_ayx c04935_ayx) {
            this();
        }
    }

    private static interface N06254_e {
        public C06310_zu<?> a(C04849_axQ var1, Object var2, C07049_cx<Object> var3);

        default public Object ensureCorrectType(Object object) {
            return object;
        }
    }

    private static interface N06250_a {
        public Object decode(C04854_axV var1, int var2);
    }

    private static interface N06252_c {
        public void encode(C04927_ayp var1, Object var2);
    }
}

