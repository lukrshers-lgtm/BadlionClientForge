/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldInsnNode
 *  org.objectweb.asm.tree.FieldNode
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.JumpInsnNode
 *  org.objectweb.asm.tree.LabelNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.TypeInsnNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package net.badlion.clientcommon.redirect;

import java.io.InputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.ProtectionDomain;
import net.badlion.clientcommon.redirect.GLTweaker;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public class C06841_b {
    private static final Logger LOGGER = LogManager.getLogger(C06841_b.class);
    private static C06841_b cpP;
    private static Method cpQ;
    private final ClassLoader cpR;
    public static boolean lF;
    private Method cpS;
    private Method cpT;
    private ClassLoader loader;

    /*
     * WARNING - void declaration
     */
    public static void a(N08396_a n08396_a) {
        Field[] fieldArray;
        if ("true".equals(System.getenv("BLC_4_JAR_MULTICORE"))) {
            lF = true;
            return;
        }
        boolean bl = false;
        if (!bl) {
            return;
        }
        try {
            fieldArray = Class.forName("jdk.internal.loader.BuiltinClassLoader");
            cpQ = Class.class.getDeclaredMethod("getDeclaredFields0", Boolean.TYPE);
            cpQ.setAccessible(true);
        }
        catch (ClassNotFoundException classNotFoundException) {
            LOGGER.info("Can't not find super class for shim class loader");
            return;
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
        lF = true;
        cpP = new C06841_b(ClassLoader.getSystemClassLoader().getParent(), ClassLoader.getSystemClassLoader(), n08396_a);
        try {
            void object3;
            fieldArray = (Field[])cpQ.invoke(Field.class, false);
            AccessibleObject accessibleObject = null;
            Object object = fieldArray;
            int n = ((Field[])object).length;
            boolean bl2 = false;
            while (object3 < n) {
                Field field = object[object3];
                if ("modifiers".equals(field.getName())) {
                    accessibleObject = field;
                    break;
                }
                ++object3;
            }
            accessibleObject.setAccessible(true);
            fieldArray = (Field[])cpQ.invoke(Class.class, false);
            object = null;
            for (Field field : fieldArray) {
                if (!"classLoader".equals(field.getName())) continue;
                object = field;
                break;
            }
            ((AccessibleObject)object).setAccessible(true);
            ((Field)accessibleObject).set(object, ((Field)object).getModifiers() & 0xFFFFFFEF);
            ((Field)object).set(C06841_b.cpP.loader.getClass(), C06841_b.cpP.cpR);
            fieldArray = (Field[])cpQ.invoke(ClassLoader.class, false);
            Object object2 = null;
            for (Field field : fieldArray) {
                if (!"parent".equals(field.getName())) continue;
                object2 = field;
                break;
            }
            Class<?> clazz = Class.forName("jdk.internal.loader.BuiltinClassLoader");
            fieldArray = (Field[])cpQ.invoke(clazz, false);
            AccessibleObject accessibleObject2 = null;
            for (Field field : fieldArray) {
                if (!"parent".equals(field.getName())) continue;
                accessibleObject2 = field;
            }
            accessibleObject2.setAccessible(true);
            ((Field)accessibleObject).set(accessibleObject2, ((Field)accessibleObject2).getModifiers() & 0xFFFFFFEF);
            ((Field)accessibleObject2).set(ClassLoader.getSystemClassLoader(), C06841_b.cpP.loader);
            ((AccessibleObject)object2).setAccessible(true);
            ((Field)accessibleObject).set(object2, ((Field)object2).getModifiers() & 0xFFFFFFEF);
            ((Field)object2).set(ClassLoader.getSystemClassLoader(), C06841_b.cpP.loader);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public C06841_b(ClassLoader classLoader, ClassLoader classLoader2, N08396_a n08396_a) {
        this.cpR = classLoader2;
        try {
            this.cpS = ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE);
            this.cpS.setAccessible(true);
            this.cpT = ClassLoader.class.getDeclaredMethod("defineClass0", ClassLoader.class, Class.class, String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class, Boolean.TYPE, Integer.TYPE, Object.class);
            this.cpT.setAccessible(true);
            Class.forName(GLTweaker.class.getName());
            Class<?> clazz = this.boT();
            Constructor<?> constructor = clazz.getConstructors()[0];
            this.loader = (ClassLoader)constructor.newInstance(classLoader);
            Field field = this.loader.getClass().getDeclaredField("callback");
            field.set(this.loader, n08396_a.a(this));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public Class<?> findClass(String string) {
        if (string.startsWith("net.badlion") || string.startsWith("com.mojang") || string.startsWith("net.minecraft") || string.startsWith("net.optifine")) {
            if (string.equals("net.badlion.client.redirect.RenderThread")) {
                return null;
            }
            String string2 = "/" + string.replace(".", "/") + ".class";
            InputStream inputStream = GLTweaker.class.getResourceAsStream(string2);
            byte[] byArray = GLTweaker.hookClass(null, inputStream);
            if (byArray != null) {
                try {
                    return (Class)this.cpS.invoke(this.cpR, string, byArray, 0, byArray.length);
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }
        }
        return null;
    }

    private Class<?> boT() {
        ClassNode classNode = new ClassNode();
        classNode.version = 52;
        classNode.name = "jdk/internal/loader/ClassBridge";
        classNode.access = 1;
        classNode.superName = "jdk/internal/loader/BuiltinClassLoader";
        classNode.fields.add(new FieldNode(1, "callback", "Ljava/util/function/Function;", "Ljava/util/function/Function<Ljava/lang/String;Ljava/lang/Class<*>;>;", null));
        MethodNode methodNode = new MethodNode(1, "<init>", "(Ljdk/internal/loader/BuiltinClassLoader;)V", null, null);
        methodNode.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        methodNode.instructions.add((AbstractInsnNode)new InsnNode(1));
        methodNode.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        methodNode.instructions.add((AbstractInsnNode)new InsnNode(1));
        methodNode.instructions.add((AbstractInsnNode)new MethodInsnNode(183, "jdk/internal/loader/BuiltinClassLoader", "<init>", "(Ljava/lang/String;Ljdk/internal/loader/BuiltinClassLoader;Ljdk/internal/loader/URLClassPath;)V", false));
        methodNode.instructions.add((AbstractInsnNode)new InsnNode(177));
        methodNode.maxLocals = 2;
        methodNode.maxStack = 4;
        MethodNode methodNode2 = new MethodNode(4, "loadClassOrNull", "(Ljava/lang/String;Z)Ljava/lang/Class;", "(Ljava/lang/String;Z)Ljava/lang/Class<*>;", null);
        methodNode2.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        methodNode2.instructions.add((AbstractInsnNode)new FieldInsnNode(180, classNode.name, "callback", "Ljava/util/function/Function;"));
        methodNode2.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        methodNode2.instructions.add((AbstractInsnNode)new MethodInsnNode(185, "java/util/function/Function", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", true));
        methodNode2.instructions.add((AbstractInsnNode)new TypeInsnNode(192, "java/lang/Class"));
        LabelNode labelNode = new LabelNode();
        methodNode2.instructions.add((AbstractInsnNode)new InsnNode(89));
        methodNode2.instructions.add((AbstractInsnNode)new JumpInsnNode(198, labelNode));
        methodNode2.instructions.add((AbstractInsnNode)new InsnNode(176));
        methodNode2.instructions.add((AbstractInsnNode)labelNode);
        methodNode2.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        methodNode2.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        methodNode2.instructions.add((AbstractInsnNode)new VarInsnNode(21, 2));
        methodNode2.instructions.add((AbstractInsnNode)new MethodInsnNode(183, "jdk/internal/loader/BuiltinClassLoader", "loadClassOrNull", "(Ljava/lang/String;Z)Ljava/lang/Class;", false));
        methodNode2.instructions.add((AbstractInsnNode)new InsnNode(176));
        methodNode2.maxLocals = 3;
        methodNode2.maxStack = 3;
        classNode.methods.add(methodNode);
        classNode.methods.add(methodNode2);
        ClassWriter classWriter = new ClassWriter(0);
        classNode.accept((ClassVisitor)classWriter);
        byte[] byArray = classWriter.toByteArray();
        try {
            return (Class)this.cpT.invoke(null, null, ClassLoader.getSystemClassLoader().getClass(), classNode.name.replace("/", "."), byArray, 0, byArray.length, null, true, 4, null);
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    static {
        lF = false;
    }

    public static interface N08396_a {
        public Object a(C06841_b var1);
    }
}

