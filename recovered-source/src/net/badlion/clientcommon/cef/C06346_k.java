/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.browser.CefBrowser
 *  org.cef.browser.CefFrame
 *  org.cef.callback.CefSchemeHandlerFactory
 *  org.cef.handler.CefResourceHandler
 *  org.cef.network.CefRequest
 */
package net.badlion.clientcommon.cef;

import java.io.InputStream;
import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.cef.C06345_j;
import net.badlion.clientcommon.cef.C06347_l;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.callback.CefSchemeHandlerFactory;
import org.cef.handler.CefResourceHandler;
import org.cef.network.CefRequest;

public class C06346_k
implements CefSchemeHandlerFactory {
    private static final Logger LOGGER = LogManager.getLogger(C06346_k.class);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @C02746_aBQ
    public CefResourceHandler create(CefBrowser cefBrowser, CefFrame cefFrame, String string, CefRequest cefRequest) {
        if (!cefRequest.getURL().startsWith("http://blcinternal/")) return null;
        String string2 = cefRequest.getURL().substring("http://blcinternal/".length());
        LOGGER.info("Requesting {}", (Object)string2);
        C06347_l c06347_l = C06347_l.getMimeType(string2);
        if (c06347_l == null) {
            LOGGER.info("could not resolve mimetype {}", (Object)string2);
            return null;
        }
        try (InputStream inputStream = C07072_x.getResourceAsStream("assets/webviews/" + string2);){
            if (inputStream == null) {
                LOGGER.error("Failed to find {}", (Object)("assets/webviews/" + string2));
                CefResourceHandler cefResourceHandler = null;
                return cefResourceHandler;
            }
            byte[] byArray = IOUtils.toByteArray((InputStream)inputStream);
            C06345_j c06345_j = new C06345_j(byArray, c06347_l);
            return c06345_j;
        }
        catch (Throwable throwable7) {
            LOGGER.error("Error loading a local resource", throwable7);
        }
        return null;
    }
}

