/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import net.badlion.a.C04044_aiG;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Internals;

public final class C04050_aiM {
    private static final MethodHandles.Lookup biN;

    public static Consumer<? extends Event> a(Method method, Object object) {
        try {
            Class<? extends Event> clazz = C04044_aiG.a(method, object.getClass());
            MethodHandles.Lookup lookup = biN.in(method.getDeclaringClass());
            MethodHandle methodHandle = lookup.unreflect(method);
            CallSite callSite = LambdaMetafactory.metafactory(lookup, "accept", MethodType.methodType(Consumer.class, object.getClass()), MethodType.methodType(Void.TYPE, Object.class), methodHandle, MethodType.methodType(Void.TYPE, clazz));
            Consumer consumer = callSite.getTarget().invoke(object);
            return consumer;
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    public static Runnable b(Method method, Object object) {
        try {
            MethodHandles.Lookup lookup = biN.in(method.getDeclaringClass());
            MethodHandle methodHandle = lookup.unreflect(method);
            CallSite callSite = LambdaMetafactory.metafactory(lookup, "run", MethodType.methodType(Runnable.class, object.getClass()), MethodType.methodType(Void.TYPE), methodHandle, MethodType.methodType(Void.TYPE));
            return callSite.getTarget().invoke(object);
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    static {
        MethodHandles.Lookup lookup;
        try {
            Field field = MethodHandles.Lookup.class.getDeclaredField("IMPL_LOOKUP");
            long l = Internals.UNSAFE.staticFieldOffset(field);
            lookup = (MethodHandles.Lookup)Internals.UNSAFE.getObject(MethodHandles.Lookup.class, l);
        }
        catch (Throwable throwable) {
            lookup = null;
        }
        biN = lookup;
    }
}

