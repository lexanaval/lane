package p000;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gg1 implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* JADX INFO: renamed from: i */
    public final long f11038i = SystemClock.uptimeMillis() + 10000;

    /* JADX INFO: renamed from: j */
    public Runnable f11039j;

    /* JADX INFO: renamed from: k */
    public boolean f11040k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ kg1 f11041l;

    public gg1(kg1 kg1Var) {
        this.f11041l = kg1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4089a(View view) {
        if (this.f11040k) {
            return;
        }
        this.f11040k = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.f11039j = runnable;
        View decorView = this.f11041l.getWindow().getDecorView();
        decorView.getClass();
        if (!this.f11040k) {
            decorView.postOnAnimation(new RunnableC0001a0(this, (byte) 9));
        } else if (z14.m12812k(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.f11039j;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f11038i) {
                this.f11040k = false;
                this.f11041l.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f11039j = null;
        v73 v73Var = (v73) this.f11041l.f17807o.getValue();
        synchronized (v73Var.f36698a) {
            z = v73Var.f36699b;
        }
        if (z) {
            this.f11040k = false;
            this.f11041l.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11041l.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
