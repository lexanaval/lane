package p000;

import android.content.Context;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x09 {

    /* JADX INFO: renamed from: a */
    public final Context f39526a;

    /* JADX INFO: renamed from: b */
    public final fa5 f39527b;

    /* JADX INFO: renamed from: c */
    public final j05 f39528c;

    /* JADX INFO: renamed from: e */
    public final ScheduledThreadPoolExecutor f39530e;

    /* JADX INFO: renamed from: g */
    public final v09 f39532g;

    /* JADX INFO: renamed from: d */
    public final n00 f39529d = new n00(0);

    /* JADX INFO: renamed from: f */
    public boolean f39531f = false;

    public x09(fa5 fa5Var, v09 v09Var, j05 j05Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f39527b = fa5Var;
        this.f39532g = v09Var;
        this.f39528c = j05Var;
        this.f39526a = context;
        this.f39530e = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final void m11753a(u09 u09Var, IOException iOException) {
        synchronized (this.f39529d) {
            String str = u09Var.f34955c;
            if (this.f39529d.containsKey(str)) {
                ArrayDeque arrayDeque = (ArrayDeque) this.f39529d.get(str);
                vq8 vq8Var = (vq8) arrayDeque.poll();
                if (vq8Var != null) {
                    if (iOException == null) {
                        vq8Var.m11094b(null);
                    } else {
                        vq8Var.m11093a(iOException);
                    }
                }
                if (arrayDeque.isEmpty()) {
                    this.f39529d.remove(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11754b(u09 u09Var) throws IOException {
        j05 j05Var = this.f39528c;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) j05Var.f15464l;
        uv2 uv2Var = (uv2) j05Var.f15462j;
        try {
            String str = u09Var.f34954b;
            String str2 = u09Var.f34953a;
            int iHashCode = str.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && str.equals("U")) {
                    tv2 tv2Var = (tv2) uv2Var;
                    String str3 = ((qf0) j05.m5393c(tv2Var.m10415d())).f28696a;
                    firebaseMessaging.m1961a();
                    j05Var.m5417x(str2, str3, (String) j05.m5393c(tv2Var.m10414c()), "unsubscribe");
                    if (!Log.isLoggable("FirebaseMessaging", 3)) {
                        return true;
                    }
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + str2 + " succeeded.");
                    return true;
                }
            } else if (str.equals("S")) {
                tv2 tv2Var2 = (tv2) uv2Var;
                String str4 = ((qf0) j05.m5393c(tv2Var2.m10415d())).f28696a;
                firebaseMessaging.m1961a();
                j05Var.m5417x(str2, str4, (String) j05.m5393c(tv2Var2.m10414c()), "subscribe");
                if (!Log.isLoggable("FirebaseMessaging", 3)) {
                    return true;
                }
                Log.d("FirebaseMessaging", "Subscribe to topic: " + str2 + " succeeded.");
                return true;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Unknown topic operation" + u09Var + ".");
            return true;
        } catch (IOException e) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e.getMessage()) && !"TOO_MANY_REQUESTS".equals(e.getMessage())) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m11755c(boolean z) {
        this.f39531f = z;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11756d() {
        while (true) {
            synchronized (this) {
                u09 u09VarM10864a = this.f39532g.m10864a();
                if (u09VarM10864a == null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "topic sync succeeded");
                    }
                    return true;
                }
                try {
                    if (!m11754b(u09VarM10864a)) {
                        return false;
                    }
                    this.f39532g.m10865b(u09VarM10864a);
                    m11753a(u09VarM10864a, null);
                } catch (IOException e) {
                    Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Won't retry Topic operation.");
                    this.f39532g.m10865b(u09VarM10864a);
                    m11753a(u09VarM10864a, e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11757e(long j) {
        this.f39530e.schedule(new z09(this, this.f39526a, this.f39527b, Math.min(Math.max(30L, j << 1), 28800L)), j, TimeUnit.SECONDS);
        m11755c(true);
    }
}
