/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.METHOD, ElementType.FIELD})
public @interface C04045_aiH {
    public N05172_a aDR() default N05172_a.MEDIUM;

    public boolean aDS() default false;

    public static enum N05172_a {
        HIGH,
        MEDIUM,
        LOW;

        public static N05172_a[] VALUES;

        static {
            VALUES = N05172_a.values();
        }
    }
}

