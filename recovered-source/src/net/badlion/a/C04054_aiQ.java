/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C04044_aiG;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04046_aiI;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04050_aiM;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04052_aiO;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04056_aiS;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.clientcommon.event.Event;
import org.jetbrains.annotations.Nullable;

public abstract class C04054_aiQ
implements C04052_aiO {
    private final transient String biO = UUID.randomUUID().toString();
    private final transient C04046_aiI biP = new C04046_aiI(this::w);
    private final transient C04046_aiI biQ = new C04046_aiI(this::w);
    private final transient Set<Class<? extends Event>> registeredEvents = new HashSet<Class<? extends Event>>();
    private final transient List<Field> biR = new ArrayList<Field>();
    private final transient List<C04052_aiO> biS = new ArrayList<C04052_aiO>();
    private final transient List<C04054_aiQ> biB = new ArrayList<C04054_aiQ>();
    private transient C04054_aiQ biT = null;
    private transient C04053_aiP biU = null;

    public C04054_aiQ() {
    }

    public C04054_aiQ(C04053_aiP c04053_aiP) {
        this.biU = c04053_aiP;
    }

    private void e(C04054_aiQ c04054_aiQ) {
        this.biT = c04054_aiQ;
        if (this.biU != null) {
            throw new IllegalStateException("Sub features cant have a category!");
        }
    }

    @Nullable
    public C04053_aiP aDV() {
        return this.biU;
    }

    public List<C02584_YO<?, ?>> D(Runnable runnable) {
        ArrayList arrayList = new ArrayList(this.E(runnable));
        this.biB.forEach(c04054_aiQ -> arrayList.addAll(c04054_aiQ.D(runnable)));
        return arrayList;
    }

    public List<C02584_YO<?, ?>> E(Runnable runnable) {
        C02584_YO<?, ?> c02584_YO = this.B(runnable);
        if (c02584_YO != null) {
            return Collections.singletonList(c02584_YO);
        }
        return Collections.emptyList();
    }

    public C02584_YO<?, ?> B(Runnable runnable) {
        return null;
    }

    protected String aDW() {
        return "sbf-" + this.biO;
    }

    protected String gv(String string) {
        return "sbf-" + this.biO + "-" + string;
    }

    public void init() {
        this.biP.clear();
        this.biQ.clear();
        this.biR.clear();
        this.biS.clear();
        this.biB.clear();
        C04044_aiG.b(this.getClass(), C04045_aiH.class);
        C04044_aiG.b(this.getClass(), C04049_aiL.class);
        C04044_aiG.b(this.getClass(), C04051_aiN.class);
        C04044_aiG.c(this.getClass(), C04051_aiN.class);
        C04044_aiG.d(this.getClass(), C04045_aiH.class);
        C04044_aiG.d(this.getClass(), C04049_aiL.class);
        C04044_aiG.d(this.getClass(), C04056_aiS.class);
        C04044_aiG.d(this.getClass(), C04051_aiN.class);
        C04044_aiG.e(this.getClass(), C04045_aiH.class).forEach(this::a);
        C04044_aiG.e(this.getClass(), C04049_aiL.class).forEach(this::b);
        C04044_aiG.e(this.getClass(), C04051_aiN.class).forEach(this::c);
        C04044_aiG.f(this.getClass(), C04045_aiH.class).forEach(field -> {
            try {
                field.setAccessible(true);
                C04170_aka.N05315_a n05315_a = (C04170_aka.N05315_a)field.get(this);
                C04045_aiH c04045_aiH = field.getAnnotation(C04045_aiH.class);
                C04046_aiI c04046_aiI = this.biP;
                if (c04045_aiH.aDS()) {
                    c04046_aiI = this.biQ;
                }
                c04046_aiI.a(c04045_aiH.aDR(), n05315_a.aIb());
            }
            catch (IllegalAccessException illegalAccessException) {
                throw new RuntimeException(illegalAccessException);
            }
        });
        C04044_aiG.f(this.getClass(), C04051_aiN.class).forEach(this.biR::add);
        C04044_aiG.f(this.getClass(), C04056_aiS.class).forEach(field -> {
            try {
                field.setAccessible(true);
                C04054_aiQ c04054_aiQ = (C04054_aiQ)field.get(this);
                c04054_aiQ.e(this);
                this.biS.add(c04054_aiQ);
                this.biB.add(c04054_aiQ);
            }
            catch (IllegalAccessException illegalAccessException) {
                throw new RuntimeException(illegalAccessException);
            }
        });
        this.biB.forEach(C04054_aiQ::init);
    }

    public boolean isEnabled() {
        if (this.biT != null) {
            return this.biT.isEnabled();
        }
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().isEnabled() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void reset() {
        try {
            Object obj = this.getClass().newInstance();
            for (Field field : this.biR) {
                field.setAccessible(true);
                field.set(this, field.get(obj));
            }
        }
        catch (IllegalAccessException | InstantiationException reflectiveOperationException) {
            throw new RuntimeException(reflectiveOperationException);
        }
        this.biS.forEach(C04052_aiO::reset);
    }

    public void registerKeybinds(C02614_Ys c02614_Ys) {
        for (C04054_aiQ c04054_aiQ : this.biB) {
            c04054_aiQ.registerKeybinds(c02614_Ys);
        }
    }

    public Stream<C04054_aiQ> aDX() {
        return this.biB.stream().flatMap(c04054_aiQ -> Stream.concat(Stream.of(c04054_aiQ), c04054_aiQ.aDX()));
    }

    public <T extends Event> void b(C04045_aiH.N05172_a n05172_a, T t, Class<T> clazz) {
        if (!this.registeredEvents.contains(clazz)) {
            return;
        }
        this.biQ.a(n05172_a, t, clazz);
        if (this.isEnabled()) {
            this.biP.a(n05172_a, t, clazz);
        }
        this.biB.forEach(c04054_aiQ -> c04054_aiQ.b(n05172_a, t, clazz));
    }

    private void w(Class<? extends Event> clazz) {
        this.registeredEvents.add(clazz);
        if (this.biT != null) {
            this.biT.w(clazz);
        } else {
            C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().w(clazz);
        }
    }

    private void a(Method method) {
        try {
            Consumer<? extends Event> consumer = C04050_aiM.a(method, this);
            C04045_aiH c04045_aiH = method.getAnnotation(C04045_aiH.class);
            C04046_aiI c04046_aiI = this.biP;
            if (c04045_aiH.aDS()) {
                c04046_aiI = this.biQ;
            }
            Class<? extends Event> clazz = C04044_aiG.a(method, this.getClass());
            c04046_aiI.a(c04045_aiH.aDR(), clazz, consumer);
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    private void b(Method method) {
        try {
            Runnable runnable = C04050_aiM.b(method, this);
            C04049_aiL c04049_aiL = method.getAnnotation(C04049_aiL.class);
            C04046_aiI c04046_aiI = this.biP;
            if (c04049_aiL.aDS()) {
                c04046_aiI = this.biQ;
            }
            int n = c04049_aiL.aDU();
            int[] nArray = new int[]{(int)(Math.random() * (double)n)};
            c04046_aiI.a(C04045_aiH.N05172_a.MEDIUM, C05223_fT.class, c05223_fT -> {
                nArray[0] = nArray[0] + 1;
                if (nArray[0] >= n) {
                    nArray[0] = 0;
                    runnable.run();
                }
            });
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    private void c(Method method) {
        Runnable runnable = C04050_aiM.b(method, this);
        this.biS.add(runnable::run);
    }

    public static C04083_ait getSkyblockAddons() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
    }
}

