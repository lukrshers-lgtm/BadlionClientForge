/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.badlion.a;

import net.badlion.a.C03336_aMX;
import org.apache.commons.lang3.StringUtils;

public class C03337_aMY
extends Exception {
    public C03337_aMY(C03336_aMX c03336_aMX, String string) {
        super(String.format("Error while preprocessing '%s' in pack '%s', line %s: %s", c03336_aMX.cQe, c03336_aMX.cRQ.getName(), StringUtils.join((Object[])c03336_aMX.cRX, (String)" "), string));
    }

    public C03337_aMY(C03336_aMX c03336_aMX, Throwable throwable, String string) {
        super(String.format("Error while preprocessing '%s' in pack '%s', line %s: %s", c03336_aMX.cQe, c03336_aMX.cRQ.getName(), StringUtils.join((Object[])c03336_aMX.cRX, (String)" "), string), throwable);
    }

    public C03337_aMY(C03336_aMX c03336_aMX, Throwable throwable) {
        super(String.format("Error while preprocessing '%s' in pack '%s', line %s", c03336_aMX.cQe, c03336_aMX.cRQ.getName(), StringUtils.join((Object[])c03336_aMX.cRX, (String)" ")), throwable);
    }
}

