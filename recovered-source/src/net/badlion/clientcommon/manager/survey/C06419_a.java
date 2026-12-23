/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package net.badlion.clientcommon.manager.survey;

import java.util.List;
import net.badlion.a.C02744_aBO;
import org.checkerframework.checker.nullness.qual.Nullable;

@C02744_aBO
public class C06419_a {
    public String id;
    public String title;
    public String description;
    public List<String> selectionOptions;
    public int selectionCount;
    public N07846_a selectionType;
    public long timeFrom;
    public long timeTo;
    public @Nullable String featureFlagId;

    public static enum N07846_a {
        RADIO,
        CHECKBOX;

    }
}

