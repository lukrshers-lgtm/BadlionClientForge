/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C04835_axC;
import net.badlion.a.C04837_axE;
import net.badlion.a.C04884_axz;
import net.badlion.a.C05125_db;

class C04834_axB
implements Runnable {
    final /* synthetic */ C04835_axC cmF;
    final /* synthetic */ String cmG;
    final /* synthetic */ C04884_axz cmE;

    C04834_axB(C04884_axz c04884_axz, C04835_axC c04835_axC, String string) {
        this.cmE = c04884_axz;
        this.cmF = c04835_axC;
        this.cmG = string;
    }

    @Override
    public void run() {
        try {
            String string = C05125_db.getInstance().getWrapper().spotifyRequest(C05125_db.iR.toJson((Object)this.cmF));
            C04837_axE c04837_axE = (C04837_axE)C05125_db.iR.fromJson(string, C04837_axE.class);
            C04884_axz.eR().info("RES " + c04837_axE.success + " ERR " + c04837_axE.error);
            if (!c04837_axE.success) {
                switch (c04837_axE.error) {
                    case "UNKNOWN_ERROR": 
                    case "SPOTIFY_ERROR": 
                    case "failed": {
                        C04884_axz.a(this.cmE, C01883_LC.b("Unable to {0} due to unknown error.", this.cmG));
                        break;
                    }
                    case "NO_ACTIVE_DEVICES": {
                        C04884_axz.a(this.cmE, C01883_LC.b("Unable to {0} because Spotify was unable to find any active devices.", this.cmG));
                        break;
                    }
                    case "NOT_PREMIUM": {
                        C04884_axz.a(this.cmE, C01883_LC.b("You must be a Spotify Premium to {0}.", this.cmG));
                        break;
                    }
                    case "RATE_LIMIT": {
                        C04884_axz.a(this.cmE, C01883_LC.b("Your {0} was denied due to Spotify rate limits. Please try again shortly.", this.cmG));
                        break;
                    }
                    case "rate_limited": {
                        C04884_axz.a(this.cmE, C01883_LC.b("Please do not spam the requests.", new Object[0]));
                    }
                }
            }
        }
        catch (Exception exception) {
            C04884_axz.eR().info("[Music] Error changing " + this.cmF.type + " state.");
            C04884_axz.eR().catching((Throwable)exception);
        }
    }
}

