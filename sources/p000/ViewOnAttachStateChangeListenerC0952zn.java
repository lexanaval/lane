package p000;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: zn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0952zn implements sv6, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: p */
    public static long f43604p;

    /* JADX INFO: renamed from: i */
    public final View f43605i;

    /* JADX INFO: renamed from: k */
    public boolean f43607k;

    /* JADX INFO: renamed from: n */
    public boolean f43610n;

    /* JADX INFO: renamed from: o */
    public long f43611o;

    /* JADX INFO: renamed from: j */
    public final PriorityQueue f43606j = new PriorityQueue(11, new C0878xn((byte) 0));

    /* JADX INFO: renamed from: l */
    public final Choreographer f43608l = Choreographer.getInstance();

    /* JADX INFO: renamed from: m */
    public final C0915yn f43609m = new C0915yn();

    /* JADX WARN: Code duplicated, block: B:9:0x003f  */
    public ViewOnAttachStateChangeListenerC0952zn(View view) {
        float refreshRate;
        this.f43605i = view;
        if (f43604p == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            f43604p = (long) (1.0E9f / refreshRate);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.f43610n = true;
        }
    }

    @Override // p000.sv6
    /* JADX INFO: renamed from: a */
    public final void mo9939a(rv6 rv6Var) {
        this.f43606j.add(new x37(1, rv6Var));
        if (this.f43607k) {
            return;
        }
        this.f43607k = true;
        this.f43605i.post(this);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13063b() {
        C0915yn c0915yn = this.f43609m;
        long jM12685a = c0915yn.m12685a();
        dz0.m2653h0(jM12685a, "compose:lazy:prefetch:available_time_nanos");
        boolean z = true;
        if (jM12685a > 0) {
            PriorityQueue priorityQueue = this.f43606j;
            Object objPeek = priorityQueue.peek();
            objPeek.getClass();
            if (!((x37) objPeek).f39686b.m9431c(c0915yn)) {
                priorityQueue.poll();
                z = false;
            }
            c0915yn.f42085a = false;
        }
        return z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.f43610n) {
            this.f43611o = j;
            this.f43605i.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f43610n = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f43610n = false;
        this.f43605i.removeCallbacks(this);
        this.f43608l.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.f43606j;
        if (!priorityQueue.isEmpty() && this.f43607k && this.f43610n) {
            View view = this.f43605i;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z = System.nanoTime() > (f43604p << 1) + nanos;
                C0915yn c0915yn = this.f43609m;
                c0915yn.f42085a = z;
                c0915yn.f42086b = Math.max(this.f43611o, nanos) + f43604p;
                boolean zM13063b = false;
                while (!priorityQueue.isEmpty() && !zM13063b) {
                    if (c0915yn.f42085a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            zM13063b = m13063b();
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } else {
                        zM13063b = m13063b();
                    }
                }
                if (zM13063b) {
                    this.f43608l.postFrameCallback(this);
                } else {
                    this.f43607k = false;
                }
                dz0.m2653h0(0L, "compose:lazy:prefetch:available_time_nanos");
                return;
            }
        }
        this.f43607k = false;
    }
}
