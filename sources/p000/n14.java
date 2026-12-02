package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n14 extends dc3 {

    /* JADX INFO: renamed from: l */
    public static final ep3 f23108l = new ep3("IdentityCredentials.API", new l14((byte) 0), new C0958zt((byte) 0));

    /* JADX INFO: renamed from: m */
    public static final ep3 f23109m = new ep3("ClientNotification.API", new l14((byte) 3), new C0958zt((byte) 0));

    /* JADX INFO: renamed from: n */
    public static final ep3 f23110n = new ep3("ClientTelemetry.API", new l14((byte) 4), new C0958zt((byte) 0));

    /* JADX INFO: renamed from: o */
    public static final ep3 f23111o = new ep3("CloudMessaging.API", new l14((byte) 8), new C0958zt((byte) 0));

    /* JADX INFO: renamed from: p */
    public static byte f23112p = 1;

    /* JADX INFO: renamed from: c */
    public final synchronized int m7399c() {
        byte b;
        b = f23112p;
        if (b == 1) {
            Context context = this.f5832a;
            ec3 ec3Var = ec3.f7504d;
            int iM3384b = ec3Var.m3384b(context, 12451000);
            if (iM3384b == 0) {
                b = 4;
                f23112p = (byte) 4;
            } else if (ec3Var.mo2876a(iM3384b, context, null) != null || ye2.m12607a(context) == 0) {
                b = 2;
                f23112p = (byte) 2;
            } else {
                b = 3;
                f23112p = (byte) 3;
            }
        }
        return b;
    }
}
