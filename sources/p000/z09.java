package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z09 implements Runnable {

    /* JADX INFO: renamed from: n */
    public static final Object f42584n = new Object();

    /* JADX INFO: renamed from: o */
    public static Boolean f42585o;

    /* JADX INFO: renamed from: p */
    public static Boolean f42586p;

    /* JADX INFO: renamed from: i */
    public final Context f42587i;

    /* JADX INFO: renamed from: j */
    public final fa5 f42588j;

    /* JADX INFO: renamed from: k */
    public final PowerManager.WakeLock f42589k;

    /* JADX INFO: renamed from: l */
    public final x09 f42590l;

    /* JADX INFO: renamed from: m */
    public final long f42591m;

    public z09(x09 x09Var, Context context, fa5 fa5Var, long j) {
        this.f42590l = x09Var;
        this.f42587i = context;
        this.f42591m = j;
        this.f42588j = fa5Var;
        this.f42589k = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12780a(Context context) {
        boolean zBooleanValue;
        synchronized (f42584n) {
            Boolean bool = f42586p;
            Boolean boolValueOf = Boolean.valueOf(bool == null ? m12781b(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
            f42586p = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12781b(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = context.checkCallingOrSelfPermission(str) == 0;
        if (!z && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m12782c(Context context) {
        boolean zBooleanValue;
        synchronized (f42584n) {
            Boolean bool = f42585o;
            Boolean boolValueOf = Boolean.valueOf(bool == null ? m12781b(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
            f42585o = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m12783d() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f42587i.getSystemService("connectivity");
        activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public final void run() {
        x09 x09Var = this.f42590l;
        Context context = this.f42587i;
        boolean zM12782c = m12782c(context);
        PowerManager.WakeLock wakeLock = this.f42589k;
        if (zM12782c) {
            wakeLock.acquire(180000L);
        }
        try {
            try {
                try {
                    x09Var.m11755c(true);
                    if (!this.f42588j.m3371e()) {
                        x09Var.m11755c(false);
                        if (!m12782c(context)) {
                            return;
                        }
                    } else {
                        if (!m12780a(context) || m12783d()) {
                            if (x09Var.m11756d()) {
                                x09Var.m11755c(false);
                            } else {
                                x09Var.m11757e(this.f42591m);
                            }
                            if (m12782c(context)) {
                                wakeLock.release();
                                return;
                            }
                            return;
                        }
                        new y09(this, this).m12382a();
                        if (!m12782c(context)) {
                            return;
                        }
                    }
                    try {
                        wakeLock.release();
                    } catch (RuntimeException unused) {
                        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                    }
                } catch (Throwable th) {
                    if (m12782c(context)) {
                        try {
                            wakeLock.release();
                        } catch (RuntimeException unused2) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                    throw th;
                }
            } catch (IOException e) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e.getMessage());
                x09Var.m11755c(false);
                if (m12782c(context)) {
                    wakeLock.release();
                }
            }
        } catch (RuntimeException unused3) {
            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        }
    }
}
