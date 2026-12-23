/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.StandardOpenOption;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C04963_azY;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04962_azX
implements C04963_azY {
    private static final Logger LOGGER = LogManager.getLogger(C04962_azX.class);
    private final Map<String, Object> cpB = new ConcurrentHashMap<String, Object>();
    private final File file;
    private final boolean cpC;
    private final String cpD;
    private boolean cpE = false;

    public C04962_azX(File file, boolean bl, String string) {
        this.file = file;
        this.cpC = bl;
        this.cpD = string;
    }

    public C04962_azX(File file, boolean bl) {
        this(file, bl, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public synchronized void load() {
        if (!this.file.exists()) {
            LOGGER.warn("Tried to load options from {}, but file does not exist!", (Object)this.file.getName());
            return;
        }
        this.cpB.clear();
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Files.newInputStream(this.file.toPath(), new OpenOption[0]), StandardCharsets.UTF_8));){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                if ((string = string.trim()).startsWith("#")) continue;
                try {
                    String[] stringArray;
                    String string2 = this.cpD;
                    if (string2 == null) {
                        String string3 = string2 = string.contains(":") ? ":" : "=";
                    }
                    if ((stringArray = string.split(string2)).length != 2) continue;
                    this.cpB.put(stringArray[0], stringArray[1]);
                }
                catch (Exception exception) {
                    LOGGER.info("Skipping bad option: {}", (Object)string, (Object)exception);
                }
            }
            return;
        }
        catch (IOException iOException) {
            LOGGER.error("Could not read options from file!", (Throwable)iOException);
        }
    }

    @Override
    public synchronized void save() {
        try {
            if (this.file.createNewFile()) {
                LOGGER.info("Created new options file: {} ", (Object)this.file.getName());
            }
        }
        catch (IOException iOException) {
            LOGGER.error("Could not create options file {}", (Object)this.file.getName(), (Object)iOException);
            return;
        }
        try (PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(Files.newOutputStream(this.file.toPath(), StandardOpenOption.TRUNCATE_EXISTING), StandardCharsets.UTF_8));){
            String string;
            if (this.cpC) {
                printWriter.println("#" + new Date().toString());
            }
            if ((string = this.cpD) == null) {
                string = ":";
            }
            for (Map.Entry<String, Object> entry : this.cpB.entrySet()) {
                printWriter.println(entry.getKey() + string + String.valueOf(entry.getValue()));
            }
        }
        catch (IOException iOException) {
            LOGGER.error("Could not save options to file!", (Throwable)iOException);
        }
    }

    @Override
    public String ac(String string, String string2) {
        Object object = this.cpB.get(string);
        if (object == null) {
            this.l(string, string2);
            return string2;
        }
        return String.valueOf(object);
    }

    @Override
    public Integer C(String string, int n) {
        Object object = this.cpB.get(string);
        if (object == null) {
            this.l(string, n);
            return n;
        }
        if (!(object instanceof Number)) {
            try {
                object = Integer.parseInt((String)object);
                this.cpB.put(string, object);
                return (Integer)object;
            }
            catch (Exception exception) {
                return n;
            }
        }
        return ((Number)object).intValue();
    }

    @Override
    public Double c(String string, double d2) {
        Object object = this.cpB.get(string);
        if (object == null) {
            this.l(string, d2);
            return d2;
        }
        if (!(object instanceof Number)) {
            try {
                object = Double.parseDouble((String)object);
                this.cpB.put(string, object);
                return (Double)object;
            }
            catch (Exception exception) {
                return d2;
            }
        }
        return ((Number)object).doubleValue();
    }

    @Override
    public Float f(String string, float f2) {
        Object object = this.cpB.get(string);
        if (object == null) {
            this.l(string, Float.valueOf(f2));
            return Float.valueOf(f2);
        }
        if (!(object instanceof Number)) {
            try {
                object = Float.valueOf(Float.parseFloat((String)object));
                this.cpB.put(string, object);
                return (Float)object;
            }
            catch (Exception exception) {
                return Float.valueOf(f2);
            }
        }
        return Float.valueOf(((Number)object).floatValue());
    }

    @Override
    public Boolean q(String string, boolean bl) {
        Object object = this.cpB.get(string);
        if (object == null) {
            this.l(string, bl);
            return bl;
        }
        if (!(object instanceof Boolean)) {
            try {
                object = Boolean.parseBoolean((String)object);
                this.cpB.put(string, object);
                return (Boolean)object;
            }
            catch (Exception exception) {
                return bl;
            }
        }
        return (Boolean)object;
    }

    @Override
    public void k(String string, Object object) {
        this.cpB.put(string, object);
    }

    @Override
    public void clear() {
        this.cpB.clear();
    }

    @Override
    public boolean ln(String string) {
        return this.cpB.containsKey(string);
    }

    @Override
    public int boI() {
        return this.cpB.size();
    }

    private void l(String string, Object object) {
        if (!this.cpE) {
            return;
        }
        if (this.cpB.put(string, object) == null) {
            this.save();
        }
    }

    public Map<String, String> boJ() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (Map.Entry<String, Object> entry : this.cpB.entrySet()) {
            hashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return hashMap;
    }

    public C04962_azX gY(boolean bl) {
        this.cpE = bl;
        return this;
    }
}

