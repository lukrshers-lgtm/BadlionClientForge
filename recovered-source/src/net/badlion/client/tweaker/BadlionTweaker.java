/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.ITweaker
 *  net.minecraft.launchwrapper.Launch
 *  net.minecraft.launchwrapper.LaunchClassLoader
 */
package net.badlion.client.tweaker;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C02746_aBQ;
import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.launchwrapper.LaunchClassLoader;

@C02746_aBQ
public class BadlionTweaker
implements ITweaker {
    private List<String> args;

    public BadlionTweaker() {
        try {
            Field field = LaunchClassLoader.class.getDeclaredField("classLoaderExceptions");
            field.setAccessible(true);
            Set set = (Set)field.get(Launch.classLoader);
            set.remove("org.lwjgl.");
            field.setAccessible(false);
        }
        catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
        }
    }

    public void acceptOptions(List<String> list, File file, File file2, String string) {
        int n;
        this.debug("Badlion Tweak Loader: Options");
        if (list.contains("--badlionToken")) {
            n = list.indexOf("--badlionToken");
            try {
                net.badlion.clientcommon.main.Launch.TOKEN = list.get(n + 1);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (list.contains("--badlionuuid")) {
            n = list.indexOf("--badlionuuid");
            try {
                net.badlion.clientcommon.main.Launch.BADLION_UUID = UUID.fromString(list.get(n + 1));
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (list.contains("--badlionusername")) {
            n = list.indexOf("--badlionusername");
            try {
                net.badlion.clientcommon.main.Launch.BADLION_USERNAME = list.get(n + 1);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (list.contains("--badlionPath")) {
            n = list.indexOf("--badlionPath");
            try {
                net.badlion.clientcommon.main.Launch.BADLION_PATH = list.get(n + 1);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (list.contains("--badlionPort")) {
            n = list.indexOf("--badlionPort");
            try {
                net.badlion.clientcommon.main.Launch.BADLION_PORT = Integer.parseInt(list.get(n + 1));
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        try {
            Method method = ClassLoader.class.getDeclaredMethod("findLoadedClass", String.class);
            method.setAccessible(true);
            ClassLoader classLoader = ClassLoader.getSystemClassLoader();
            Object object = method.invoke(classLoader, "optifine.OptiFineTweaker");
            System.out.println("Optifine loaded: " + (object != null));
            if (object != null) {
                Class<?> clazz;
                try {
                    clazz = Class.forName("Config");
                }
                catch (Exception exception) {
                    clazz = Class.forName("net.optifine.Config");
                }
                Field field = clazz.getField("OF_RELEASE");
                String string2 = (String)field.get(clazz);
                System.out.println("OF VERSION: " + string2);
                net.badlion.clientcommon.main.Launch.OPTIFINE_VERSION = string2;
            }
            System.out.println("OF LOADED: " + net.badlion.clientcommon.main.Launch.OPTIFINE_LOADED);
            net.badlion.clientcommon.main.Launch.OPTIFINE_LOADED = object != null;
            net.badlion.clientcommon.main.Launch.OPTIFINE_LOADED = object != null;
        }
        catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
        }
        if (!net.badlion.clientcommon.main.Launch.OPTIFINE_LOADED) {
            this.args = new ArrayList<String>(list);
            this.args.add("--gameDir");
            this.args.add(file.getAbsolutePath());
            this.args.add("--assetsDir");
            this.args.add(file2.getAbsolutePath());
            this.args.add("--version");
            this.args.add(string);
        } else {
            this.args = new ArrayList<String>();
        }
    }

    public void injectIntoClassLoader(LaunchClassLoader launchClassLoader) {
        this.debug("Badlion Tweak Loader: Injecting into class loader");
        launchClassLoader.registerTransformer("net.badlion.client.tweaker.BadlionTransformer");
    }

    public String getLaunchTarget() {
        this.debug("Badlion Tweak Loader: Launch target");
        return "net.minecraft.client.main.Main";
    }

    public String[] getLaunchArguments() {
        this.debug("Badlion Tweak Loader: Launch Args");
        return this.args.toArray(new String[0]);
    }

    private void debug(String string) {
        System.out.println(string);
    }
}

