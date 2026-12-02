package p000;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ei */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0170ei {

    /* JADX INFO: renamed from: a */
    public final HandlerThread f7702a;

    /* JADX INFO: renamed from: b */
    public final Handler f7703b;

    /* JADX INFO: renamed from: c */
    public final Handler f7704c;

    /* JADX INFO: renamed from: d */
    public final ge3 f7705d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f7706e;

    public C0170ei() {
        HandlerThread handlerThread = new HandlerThread("LaneBadgeFilament");
        handlerThread.start();
        this.f7702a = handlerThread;
        Handler handler = new Handler(handlerThread.getLooper());
        this.f7703b = handler;
        this.f7704c = new Handler(Looper.getMainLooper());
        int i = he3.f12608a;
        this.f7705d = new ge3(handler, "LaneBadgeFilament", false);
    }

    /* JADX INFO: renamed from: a */
    public final void m2904a() {
        if (z14.m12812k(Looper.myLooper(), this.f7702a.getLooper())) {
            return;
        }
        fr2.m3619r("Check failed.");
    }

    /* JADX INFO: renamed from: b */
    public final void m2905b(w73 w73Var) throws Throwable {
        if (z14.m12812k(Looper.myLooper(), this.f7702a.getLooper())) {
            w73Var.mo240b();
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        if (m2906c(new C0053bc(w73Var, atomicReference, countDownLatch, (byte) 2))) {
            countDownLatch.await();
            Throwable th = (Throwable) atomicReference.get();
            if (th != null) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2906c(w73 w73Var) {
        return !this.f7706e && this.f7703b.post(new RunnableC0134di(w73Var, (byte) 0));
    }
}
