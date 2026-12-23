/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04047_aiJ;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04173_akd;
import net.badlion.a.C05159_eI;
import net.badlion.a.C05165_eO;
import net.badlion.clientcommon.event.Event;

public class C04046_aiI {
    private final Map<C04045_aiH.N05172_a, N05175_b> biJ = new EnumMap<C04045_aiH.N05172_a, N05175_b>(C04045_aiH.N05172_a.class);
    private final Consumer<Class<? extends Event>> biK;

    public C04046_aiI(Consumer<Class<? extends Event>> consumer) {
        this.biK = consumer;
        for (C04045_aiH.N05172_a n05172_a : C04045_aiH.N05172_a.values()) {
            this.biJ.put(n05172_a, new N05175_b(null));
        }
    }

    public <T extends Event> void a(C04045_aiH.N05172_a n05172_a, Class<T> clazz, Consumer<T> consumer) {
        this.biK.accept(clazz);
        this.biJ.get((Object)n05172_a).a(clazz, consumer);
    }

    public <T extends Event> void a(C04045_aiH.N05172_a n05172_a, T t, Class<T> clazz) {
        this.biJ.get((Object)n05172_a).a(t, clazz);
    }

    public void clear() {
        this.biJ.values().forEach(N05175_b::clear);
    }

    public void a(C04045_aiH.N05172_a n05172_a, C04170_aka c04170_aka) {
        this.biK.accept(C05159_eI.class);
        this.biK.accept(C05165_eO.class);
        this.biJ.get((Object)n05172_a).a(c04170_aka);
    }

    private static class N05174_a<T extends Event> {
        private final List<Consumer<T>> biL = new ArrayList<Consumer<T>>();

        private N05174_a() {
        }

        public void e(Consumer<T> consumer) {
            this.biL.add(consumer);
        }

        public void a(T t) {
            for (Consumer<T> consumer : this.biL) {
                consumer.accept(t);
            }
        }

        /* synthetic */ N05174_a(C04047_aiJ c04047_aiJ) {
            this();
        }
    }

    private static class N05175_b {
        private final Map<Class<? extends Event>, N05174_a<? extends Event>> biJ = new HashMap<Class<? extends Event>, N05174_a<? extends Event>>();
        private final List<C04170_aka> biM = new ArrayList<C04170_aka>();

        private N05175_b() {
        }

        public <T extends Event> void a(Class<T> clazz, Consumer<T> consumer) {
            this.A(clazz).e(consumer);
        }

        public <T extends Event> void a(T t, Class<T> clazz) {
            N05174_a<T> n05174_a = this.z(clazz);
            if (n05174_a != null) {
                n05174_a.a(t);
            }
        }

        private <T extends Event> N05174_a<T> z(Class<T> clazz) {
            return this.biJ.get(clazz);
        }

        private <T extends Event> N05174_a<T> A(Class<T> clazz2) {
            return this.biJ.computeIfAbsent(clazz2, clazz -> new N05174_a(null));
        }

        public void clear() {
            this.biJ.clear();
            this.biM.clear();
        }

        public void a(C04170_aka c04170_aka) {
            if (this.biM.isEmpty()) {
                this.a(C05165_eO.class, this::d);
                this.a(C05159_eI.class, this::a);
            }
            this.biM.add(c04170_aka);
        }

        private void d(C05165_eO c05165_eO) {
            C02555_Xm c02555_Xm = C04173_akd.a(c05165_eO.kE(), 0, this.biM);
            if (c02555_Xm == null) {
                c05165_eO.setCancelled(true);
                return;
            }
            c05165_eO.b(c02555_Xm);
        }

        private void a(C05159_eI c05159_eI) {
            C02555_Xm c02555_Xm = C04173_akd.a(c05159_eI.kt(), 2, this.biM);
            if (c02555_Xm == null) {
                c05159_eI.setCancelled(true);
                return;
            }
            c05159_eI.a(c02555_Xm);
        }

        /* synthetic */ N05175_b(C04047_aiJ c04047_aiJ) {
            this();
        }
    }
}

