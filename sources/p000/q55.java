package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q55 {

    /* JADX INFO: renamed from: c */
    public static final Object f28377c = new Object();

    /* JADX INFO: renamed from: d */
    public static final HashMap f28378d = new HashMap();

    /* JADX INFO: renamed from: a */
    public final n65 f28379a;

    /* JADX INFO: renamed from: b */
    public m55 f28380b;

    public q55(Context context, qn1 qn1Var, PendingIntent pendingIntent, fl7 fl7Var, fl7 fl7Var2, fl7 fl7Var3, l55 l55Var, Bundle bundle, Bundle bundle2, tx0 tx0Var) {
        synchronized (f28377c) {
            HashMap map = f28378d;
            if (map.containsKey("")) {
                throw new IllegalStateException("Session ID must be unique. ID=");
            }
            map.put("", this);
        }
        this.f28379a = new n65(this, context, qn1Var, pendingIntent, fl7Var, fl7Var2, fl7Var3, l55Var, bundle, bundle2, tx0Var);
    }
}
