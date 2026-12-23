/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.cef;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.badlion.a.C02745_aBP;
import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.cef.C06348_m;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.METHOD})
@C02746_aBQ
@C02745_aBP
public @interface JSCallback {
    public C06348_m value();
}

