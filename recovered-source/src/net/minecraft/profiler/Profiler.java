/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.profiler;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Profiler {
    private static final Logger logger = LogManager.getLogger();
    private final List<String> sectionList = Lists.newArrayList();
    private final List<Long> timestampList = Lists.newArrayList();
    public boolean profilingEnabled;
    private String profilingSection = "";
    private final Map<String, Long> profilingMap = Maps.newHashMap();

    public void clearProfiling() {
        this.profilingMap.clear();
        this.profilingSection = "";
        this.sectionList.clear();
    }

    public void startSection(String string) {
        if (!C05125_db.minecraft.isMainThread()) {
            return;
        }
        if (this.profilingEnabled) {
            if (this.profilingSection.length() > 0) {
                this.profilingSection = this.profilingSection + ".";
            }
            this.profilingSection = this.profilingSection + string;
            this.sectionList.add(this.profilingSection);
            this.timestampList.add(System.nanoTime());
        }
    }

    public void endSection() {
        if (!C05125_db.minecraft.isMainThread()) {
            return;
        }
        if (this.profilingEnabled) {
            long l = System.nanoTime();
            long l2 = this.timestampList.remove(this.timestampList.size() - 1);
            this.sectionList.remove(this.sectionList.size() - 1);
            long l3 = l - l2;
            if (this.profilingMap.containsKey(this.profilingSection)) {
                this.profilingMap.put(this.profilingSection, this.profilingMap.get(this.profilingSection) + l3);
            } else {
                this.profilingMap.put(this.profilingSection, l3);
            }
            if (l3 > 100000000L) {
                logger.warn("Something's taking too long! '" + this.profilingSection + "' took aprox " + (double)l3 / 1000000.0 + " ms");
            }
            this.profilingSection = !this.sectionList.isEmpty() ? this.sectionList.get(this.sectionList.size() - 1) : "";
        }
    }

    public List<Result> getProfilingData(String string) {
        if (!this.profilingEnabled) {
            return null;
        }
        long l = this.profilingMap.containsKey("root") ? this.profilingMap.get("root") : 0L;
        long l2 = this.profilingMap.containsKey(string) ? this.profilingMap.get(string) : -1L;
        ArrayList arrayList = Lists.newArrayList();
        if (string.length() > 0) {
            string = string + ".";
        }
        long l3 = 0L;
        for (String object : this.profilingMap.keySet()) {
            if (object.length() <= string.length() || !object.startsWith(string) || object.indexOf(".", string.length() + 1) >= 0) continue;
            l3 += this.profilingMap.get(object).longValue();
        }
        float f2 = l3;
        if (l3 < l2) {
            l3 = l2;
        }
        if (l < l3) {
            l = l3;
        }
        for (String string2 : this.profilingMap.keySet()) {
            if (string2.length() <= string.length() || !string2.startsWith(string) || string2.indexOf(".", string.length() + 1) >= 0) continue;
            long l4 = this.profilingMap.get(string2);
            double d2 = (double)l4 * 100.0 / (double)l3;
            double d3 = (double)l4 * 100.0 / (double)l;
            String string3 = string2.substring(string.length());
            arrayList.add(new Result(string3, d2, d3));
        }
        for (String string2 : this.profilingMap.keySet()) {
            this.profilingMap.put(string2, this.profilingMap.get(string2) * 999L / 1000L);
        }
        if ((float)l3 > f2) {
            arrayList.add(new Result("unspecified", (double)((float)l3 - f2) * 100.0 / (double)l3, (double)((float)l3 - f2) * 100.0 / (double)l));
        }
        Collections.sort(arrayList);
        arrayList.add(0, new Result(string, 100.0, (double)l3 * 100.0 / (double)l));
        return arrayList;
    }

    public void endStartSection(String string) {
        this.endSection();
        this.startSection(string);
    }

    public String getNameOfLastSection() {
        return this.sectionList.size() == 0 ? "[UNKNOWN]" : this.sectionList.get(this.sectionList.size() - 1);
    }

    public static final class Result
    implements Comparable<Result> {
        public double field_76332_a;
        public double field_76330_b;
        public String field_76331_c;

        public Result(String string, double d2, double d3) {
            this.field_76331_c = string;
            this.field_76332_a = d2;
            this.field_76330_b = d3;
        }

        @Override
        public int compareTo(Result result) {
            return result.field_76332_a < this.field_76332_a ? -1 : (result.field_76332_a > this.field_76332_a ? 1 : result.field_76331_c.compareTo(this.field_76331_c));
        }

        public int getColor() {
            return (this.field_76331_c.hashCode() & 0xAAAAAA) + 0x444444;
        }

        @Override
        public /* synthetic */ int compareTo(Object object) {
            return this.compareTo((Result)object);
        }
    }
}

