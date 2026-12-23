/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C04963_azY;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04961_azW
implements C04963_azY {
    private static final Logger LOGGER = LogManager.getLogger(C04961_azW.class);
    public static final String cpA = "Tried to access empty options ({})";

    @Override
    public void load() {
        LOGGER.warn("Tried to load empty options");
    }

    @Override
    public void save() {
        LOGGER.warn("Tried to save empty options");
    }

    @Override
    public String ac(String string, String string2) {
        LOGGER.warn(cpA, (Object)string);
        return string2;
    }

    @Override
    public Integer C(String string, int n) {
        LOGGER.warn(cpA, (Object)string);
        return n;
    }

    @Override
    public Double c(String string, double d2) {
        LOGGER.warn(cpA, (Object)string);
        return d2;
    }

    @Override
    public Float f(String string, float f2) {
        LOGGER.warn(cpA, (Object)string);
        return Float.valueOf(f2);
    }

    @Override
    public Boolean q(String string, boolean bl) {
        LOGGER.warn(cpA, (Object)string);
        return bl;
    }

    @Override
    public void k(String string, Object object) {
        LOGGER.warn(cpA, (Object)string);
    }

    @Override
    public void clear() {
        LOGGER.warn("Tried to clear empty options");
    }

    @Override
    public boolean ln(String string) {
        LOGGER.warn(cpA, (Object)string);
        return false;
    }

    @Override
    public int boI() {
        LOGGER.warn(cpA, (Object)"optionCount()");
        return 0;
    }
}

