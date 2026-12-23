/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04119_ajc;
import net.badlion.a.C04124_ajh;
import net.badlion.a.C04125_aji;
import net.badlion.a.C04126_ajj;
import net.badlion.a.C04127_ajk;
import net.badlion.a.C04128_ajl;
import net.badlion.a.C04129_ajm;
import net.badlion.a.C04130_ajn;
import net.badlion.a.C04131_ajo;
import net.badlion.a.C04132_ajp;
import net.badlion.a.C04133_ajq;
import net.badlion.a.C04134_ajr;
import net.badlion.a.C04135_ajs;
import net.badlion.a.C04136_ajt;
import net.badlion.a.C04137_aju;
import net.badlion.a.C04138_ajv;
import net.badlion.a.C04139_ajw;
import net.badlion.a.C04140_ajx;
import net.badlion.a.C04141_ajy;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;

public class C04123_ajg
extends C04119_ajc {
    private final Map<String, C04124_ajh> bjb = new HashMap<String, C04124_ajh>();
    private final C04130_ajn bjc = new C04130_ajn();

    public C04123_ajg() {
        super("route", new String[0]);
        this.bjb.put("help", this.bjc);
        this.bjb.put("save", new C04135_ajs());
        this.bjb.put("start", new C04140_ajx());
        this.bjb.put("clone", new C04127_ajk());
        this.bjb.put("cancel", new C04126_ajj());
        this.bjb.put("reset", new C04134_ajr());
        this.bjb.put("info", new C04131_ajo());
        this.bjb.put("show", new C04139_ajw());
        this.bjb.put("delete", new C04128_ajl());
        this.bjb.put("select", new C04138_ajv());
        this.bjb.put("deselect", new C04129_ajm());
        this.bjb.put("section", new C04136_ajt());
        this.bjb.put("list", new C04132_ajp());
        this.bjb.put("meta", new C04133_ajq());
        this.bjb.put("sectionmeta", new C04137_aju());
        this.bjb.put("whitelist", new C04141_ajy());
        this.bjb.put("blacklist", new C04125_aji());
    }

    @Override
    public String abM() {
        return "/" + this.getCommandName() + " [" + String.join((CharSequence)"/", this.bjb.keySet()) + "]";
    }

    @Override
    public void i(String[] stringArray) {
        String string = stringArray.length == 0 ? "help" : stringArray[0].toLowerCase(Locale.ROOT);
        C04124_ajh c04124_ajh = this.bjb.getOrDefault(string, this.bjc);
        c04124_ajh.k(stringArray);
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        String string = stringArray.length > 0 ? stringArray[stringArray.length - 1].toLowerCase(Locale.ROOT) : "";
        Stream<Object> stream = Stream.empty();
        if (stringArray.length == 1) {
            stream = this.bjb.keySet().stream();
        }
        if (stringArray.length >= 2) {
            String string3 = stringArray[0].toLowerCase(Locale.ROOT);
            C04124_ajh c04124_ajh = this.bjb.getOrDefault(string3, this.bjc);
            stream = c04124_ajh.p(stringArray);
        }
        return stream.filter(string2 -> string2.toLowerCase(Locale.ROOT).startsWith(string)).collect(Collectors.toList());
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return C04617_asx.isOnSkyblock() && C04617_asx.isInDungeon() && c04083_ait.secretRoutesEnabled.isTrue();
    }
}

