package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n80 implements Runnable {

    /* JADX INFO: renamed from: n */
    public static Handler f23420n;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ sz9 f23425m;

    /* JADX INFO: renamed from: j */
    public volatile int f23422j = 1;

    /* JADX INFO: renamed from: k */
    public final AtomicBoolean f23423k = new AtomicBoolean();

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f23424l = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    public final kb5 f23421i = new kb5(this, new jb5(this));

    public n80(sz9 sz9Var) {
        this.f23425m = sz9Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m7446a(Object obj) {
        Handler handler;
        synchronized (n80.class) {
            handler = f23420n;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f23420n = handler;
            }
        }
        handler.post(new a93(this, obj, false, (byte) 6));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23425m.m9968a();
    }
}
