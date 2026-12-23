/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.C06353_a;
import org.joml.Vector4f;

@C02746_aBQ
public class Emote {
    @C02746_aBQ
    private String classImpl;
    @C02746_aBQ
    public String id;
    @C02746_aBQ
    public String title;
    @C02746_aBQ
    public int looping = 1;
    @C02746_aBQ
    public boolean supportsRunning = false;
    @C02746_aBQ
    public String nextId;
    public static Random rand = new Random();
    public transient C06353_a icon;
    public transient List<String> armatures;

    public Emote() {
        if (C05125_db.getInstance() != null) {
            this.icon = C06353_a.qr;
        }
        this.armatures = new ArrayList<String>();
    }

    public Emote(String string, String string2) {
        this.title = string;
        this.id = string2;
    }

    public String getId() {
        return this.id;
    }

    public String getNextId() {
        return this.nextId;
    }

    public void setClassImpl(String string) {
        this.classImpl = string;
    }

    public Emote looping(int n) {
        this.looping = n;
        return this;
    }

    public Emote armatures(String ... stringArray) {
        this.armatures.addAll(Arrays.asList(stringArray));
        return this;
    }

    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
    }

    public void startAnimation(C05158_eH c05158_eH) {
        for (String string : this.armatures) {
            c05158_eH.cE().qb.get((Object)string).enabled = true;
        }
    }

    public void stopAnimation(C05158_eH c05158_eH) {
        for (String string : this.armatures) {
            c05158_eH.cE().qb.get((Object)string).enabled = false;
        }
    }

    public Emote getDynamicEmote() {
        return this;
    }

    public Emote getDynamicEmote(String string) {
        return this;
    }

    public Emote set(String string) {
        return this;
    }

    public String getKey() {
        return this.id;
    }

    public String getActionName() {
        return "emote_" + this.id;
    }

    public void spawnParticle(C05158_eH c05158_eH, C03456_aOl c03456_aOl, double d2, double d3, double d4, float f2) {
        double d5 = rand.nextDouble() * (double)f2 * 2.0 - (double)f2;
        double d6 = rand.nextDouble() * (double)f2 * 2.0 - (double)f2;
        double d7 = rand.nextDouble() * (double)f2 * 2.0 - (double)f2;
        c05158_eH.a(c03456_aOl, d2, d3, d4, d5, d6, d7);
    }

    public Vector4f direction(C05158_eH c05158_eH, C05152_eB c05152_eB, float f2) {
        return this.direction(c05158_eH, c05152_eB, 0.0f, 0.1f, 0.0f, f2);
    }

    public Vector4f direction(C05158_eH c05158_eH, C05152_eB c05152_eB, float f2, float f3, float f4, float f5) {
        Vector4f vector4f = c05158_eH.a(c05152_eB, 0.0f, 0.0f, 0.0f, f5);
        float f6 = vector4f.x;
        float f7 = vector4f.y;
        float f8 = vector4f.z;
        vector4f = c05158_eH.a(c05152_eB, f2, f3, f4, f5);
        vector4f.set(vector4f.x - f6, vector4f.y - f7, vector4f.z - f8, vector4f.w);
        return vector4f;
    }

    public Vector4f position(C05158_eH c05158_eH, C05151_eA c05151_eA, String string, float f2, float f3, float f4, float f5) {
        return c05158_eH.a(c05151_eA.pF.get(string), f2, f3, f4, f5);
    }

    public float rand(float f2) {
        return rand.nextFloat() * f2 - f2 / 2.0f;
    }

    protected C02749_aBT version() {
        return C05125_db.getInstance().fr();
    }

    protected int tick(int n) {
        return (int)((float)n / 30.0f * 20.0f);
    }

    public void setInfinite() {
        this.looping = Integer.MAX_VALUE;
    }

    public boolean isInfinite() {
        return this.looping == Integer.MAX_VALUE || this.looping == -1;
    }

    public void resetLoops() {
        this.looping = C05125_db.getInstance().fk().b(this);
    }

    public String getTitle() {
        return this.title;
    }

    public int getRepetitions() {
        return this.looping != -1 ? this.looping : Integer.MAX_VALUE;
    }
}

