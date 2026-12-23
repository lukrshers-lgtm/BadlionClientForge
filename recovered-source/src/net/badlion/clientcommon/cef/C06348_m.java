/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.cef;

public enum C06348_m {
    READY("ready"),
    MUTATE("mutate"),
    MOD_MENU_INTEROP("modMenuInterop"),
    CLOSE_MENU("closeMenu"),
    INVOKE_PROFILER("invokeProfiler"),
    REPORT_WEB_CLIENT_EXCEPTION("reportWebClientException"),
    SEND_NOTIFICATION("sendNotification");

    private final String name;

    private C06348_m(String string2) {
        this.name = string2;
    }

    public String getName() {
        return this.name;
    }
}

