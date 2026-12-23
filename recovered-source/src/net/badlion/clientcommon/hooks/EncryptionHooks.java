/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import java.nio.ByteBuffer;
import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.redirect.GLTweaker;

@C02746_aBQ
public class EncryptionHooks {
    @C02746_aBQ
    public static byte[] hookDecryptedLoadClass(String string, ByteBuffer byteBuffer) {
        if (string != null && !string.equals("net/badlion/client/redirect/RenderThread")) {
            return GLTweaker.hookClass(byteBuffer, null);
        }
        byte[] byArray = new byte[byteBuffer.limit()];
        byteBuffer.get(byArray);
        return byArray;
    }
}

