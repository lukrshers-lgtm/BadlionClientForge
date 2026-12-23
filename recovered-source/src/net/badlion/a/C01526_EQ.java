/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;

class C01526_EQ
implements Predicate<Character> {
    C01526_EQ() {
    }

    public boolean apply(Character c) {
        return '0' <= c.charValue() && c.charValue() <= '9' || c.charValue() == '.' || c.charValue() == '-';
    }
}

