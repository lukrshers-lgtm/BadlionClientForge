/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.FieldVisitor
 *  org.objectweb.asm.MethodVisitor
 */
package net.badlion.clientcommon.type.transformer;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03196_aJq;
import net.badlion.clientcommon.type.transformer.C06879_c;
import net.badlion.clientcommon.type.transformer.C06880_d;
import net.badlion.clientcommon.type.transformer.C06881_e;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;

public class C06877_a
extends ClassVisitor {
    private Map<C06881_e, Class<? extends MethodVisitor>> cBN = new HashMap<C06881_e, Class<? extends MethodVisitor>>();
    private Map<C06879_c, Integer> cBO = new HashMap<C06879_c, Integer>();
    private Map<C06881_e, Integer> cBP = new HashMap<C06881_e, Integer>();
    private List<C06880_d> innerClasses = new ArrayList<C06880_d>();
    private List<C06881_e> cBQ = new ArrayList<C06881_e>();
    private List<C06879_c> cBR = new ArrayList<C06879_c>();
    private final Class cBS;
    private boolean cBT = false;

    public C06877_a(int n, ClassWriter classWriter, Class clazz) {
        this(n, classWriter, false, clazz);
    }

    public C06877_a(int n, ClassWriter classWriter, boolean bl, Class clazz) {
        super(n, (ClassVisitor)classWriter);
        this.cBT = bl;
        this.cBS = clazz;
    }

    public void a(String string, String string2, String string3, int n) {
        this.innerClasses.add(new C06880_d(string, string2, string3, n));
    }

    public void a(String string, String string2, Class<? extends MethodVisitor> clazz) {
        this.a(new C06881_e(string, string2), clazz);
    }

    public void a(C06881_e c06881_e, Class<? extends MethodVisitor> clazz) {
        this.cBN.put(c06881_e, clazz);
    }

    public void d(String string, String string2, int n) {
        this.a(new C06881_e(string, string2), n);
    }

    public void a(C06881_e c06881_e, int n) {
        this.cBP.put(c06881_e, n);
    }

    public void e(String string, String string2, int n) {
        this.a(new C06879_c(string, string2), n);
    }

    public void a(C06879_c c06879_c, int n) {
        this.cBO.put(c06879_c, n);
    }

    public void visitSource(String string, String string2) {
        super.visitSource(string, string2);
        for (C06880_d c06880_d : this.innerClasses) {
            this.visitInnerClass(c06880_d.getName(), c06880_d.bzM(), c06880_d.bzN(), c06880_d.getAccess());
        }
    }

    public FieldVisitor visitField(int n, String string, String string2, String string3, Object object) {
        C06879_c c06879_c = new C06879_c(string, string2);
        if (this.cBO.containsKey(c06879_c)) {
            this.cBR.add(c06879_c);
            n = this.cBO.get(c06879_c);
        }
        return super.visitField(n, string, string2, string3, object);
    }

    public MethodVisitor visitMethod(int n, String string, String string2, String string3, String[] stringArray) {
        C06881_e c06881_e = new C06881_e(string, string2);
        if (this.cBP.containsKey(c06881_e)) {
            this.cBQ.add(c06881_e);
            n = this.cBP.get(c06881_e);
        }
        MethodVisitor methodVisitor = super.visitMethod(n, string, string2, string3, stringArray);
        if (this.cBN.containsKey(c06881_e)) {
            this.cBQ.add(c06881_e);
            Class<? extends MethodVisitor> clazz = this.cBN.get(c06881_e);
            try {
                Constructor<? extends MethodVisitor> constructor = clazz.getConstructor(Integer.TYPE, MethodVisitor.class);
                constructor.setAccessible(true);
                MethodVisitor methodVisitor2 = constructor.newInstance(this.api, methodVisitor);
                if (methodVisitor2 instanceof C03196_aJq) {
                    ((C03196_aJq)methodVisitor2).a(c06881_e, n, this.cBS);
                }
                return methodVisitor2;
            }
            catch (Exception exception) {
                System.out.println("Error visiting method: " + string + " desc: " + string2 + " err: " + exception.getClass().getSimpleName() + " -> " + exception.getMessage());
            }
        }
        return methodVisitor;
    }

    public ClassWriter bzI() {
        return (ClassWriter)this.cv;
    }

    public boolean bzJ() {
        return this.cBT;
    }

    public Map<C06881_e, Class<? extends MethodVisitor>> bzK() {
        return this.cBN;
    }

    public Class bzL() {
        return this.cBS;
    }

    public void visitEnd() {
        super.visitEnd();
        for (C06879_c object : this.cBO.keySet()) {
            if (this.cBR.contains(object)) continue;
            System.out.println("ERROR: " + this.cBS.getName() + " Failed to visit field: " + object.getName() + " type: " + object.getType());
        }
        for (C06881_e c06881_e : this.cBP.keySet()) {
            if (this.cBQ.contains(c06881_e)) continue;
            System.out.println("ERROR: " + this.cBS.getName() + " Failed to visit method: " + c06881_e.getName() + " type: " + c06881_e.getSignature());
        }
        for (C06881_e c06881_e : this.cBN.keySet()) {
            if (this.cBQ.contains(c06881_e)) continue;
            System.out.println("ERROR: " + this.cBS.getName() + " Failed to visit method: " + c06881_e.getName() + " type: " + c06881_e.getSignature());
        }
    }
}

