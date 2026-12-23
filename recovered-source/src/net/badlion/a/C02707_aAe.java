/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C02707_aAe {
    private long time;
    private final String className;
    private final String methodName;
    private final int lineNumber;
    private final Map<String, C02707_aAe> childMapping = new HashMap<String, C02707_aAe>();

    public C02707_aAe() {
        this.className = "";
        this.methodName = "root";
        this.lineNumber = 0;
    }

    public C02707_aAe(StackTraceElement stackTraceElement) {
        this.className = stackTraceElement.getClassName();
        this.methodName = stackTraceElement.getMethodName();
        this.lineNumber = stackTraceElement.getLineNumber();
    }

    public void a(StackTraceElement[] stackTraceElementArray, long l) {
        this.a(stackTraceElementArray, stackTraceElementArray.length - 1, l);
    }

    private void a(StackTraceElement[] stackTraceElementArray, int n, long l) {
        this.time += l;
        if (n == 0) {
            return;
        }
        StackTraceElement stackTraceElement = stackTraceElementArray[n];
        C02707_aAe c02707_aAe = this.a(stackTraceElement);
        c02707_aAe.a(stackTraceElementArray, --n, l);
    }

    private C02707_aAe a(StackTraceElement stackTraceElement) {
        String string = C02707_aAe.b(stackTraceElement);
        C02707_aAe c02707_aAe = this.childMapping.get(string);
        if (c02707_aAe == null) {
            c02707_aAe = new C02707_aAe(stackTraceElement);
            this.childMapping.put(string, c02707_aAe);
        }
        return c02707_aAe;
    }

    public long getTime() {
        return this.time;
    }

    public String getClassName() {
        return this.className;
    }

    public String getMethodName() {
        return this.methodName;
    }

    public int getLineNumber() {
        return this.lineNumber;
    }

    private static String b(StackTraceElement stackTraceElement) {
        return stackTraceElement.getClassName() + "#" + stackTraceElement.getMethodName() + ":" + stackTraceElement.getLineNumber();
    }
}

