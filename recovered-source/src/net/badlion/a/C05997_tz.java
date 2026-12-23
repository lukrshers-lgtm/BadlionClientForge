/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;

final class C05997_tz
implements Predicate<Character> {
    C05997_tz() {
    }

    public boolean apply(Character c) {
        return '0' <= c.charValue() && c.charValue() <= '9' || c.charValue() == ':';
    }
}

