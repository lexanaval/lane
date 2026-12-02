package p000;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class op8 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final long f26046i;

    /* JADX INFO: renamed from: j */
    public final PowerManager.WakeLock f26047j;

    /* JADX INFO: renamed from: k */
    public final FirebaseMessaging f26048k;

    public op8(FirebaseMessaging firebaseMessaging, long j) {
        new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new cg5("firebase-iid-executor"));
        this.f26048k = firebaseMessaging;
        this.f26046i = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) firebaseMessaging.f4844b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f26047j = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8108a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f26048k.f4844b.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8109b() throws IOException {
        try {
            if (this.f26048k.m1961a() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e) {
            String message = e.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock = this.f26047j;
        s58 s58VarM9589L = s58.m9589L();
        FirebaseMessaging firebaseMessaging = this.f26048k;
        if (s58VarM9589L.m9606O(firebaseMessaging.f4844b)) {
            wakeLock.acquire();
        }
        try {
            try {
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f4853k = true;
                }
                if (!firebaseMessaging.f4851i.m3371e()) {
                    synchronized (firebaseMessaging) {
                        try {
                            firebaseMessaging.f4853k = false;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (!s58.m9589L().m9606O(firebaseMessaging.f4844b)) {
                        return;
                    }
                } else if (!s58.m9589L().m9605N(firebaseMessaging.f4844b) || m8108a()) {
                    if (m8109b()) {
                        synchronized (firebaseMessaging) {
                            try {
                                firebaseMessaging.f4853k = false;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } else {
                        firebaseMessaging.m1966h(this.f26046i);
                    }
                    if (!s58.m9589L().m9606O(firebaseMessaging.f4844b)) {
                        return;
                    }
                } else {
                    np8 np8Var = new np8();
                    np8Var.f24201c = this;
                    np8Var.m7680a();
                    if (!s58.m9589L().m9606O(firebaseMessaging.f4844b)) {
                        return;
                    }
                }
                wakeLock.release();
            } catch (IOException e) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e.getMessage() + ". Won't retry the operation.");
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f4853k = false;
                    if (s58.m9589L().m9606O(firebaseMessaging.f4844b)) {
                        wakeLock.release();
                    }
                }
            }
        } catch (Throwable th3) {
            if (s58.m9589L().m9606O(firebaseMessaging.f4844b)) {
                wakeLock.release();
            }
            throw th3;
        }
    }
}
