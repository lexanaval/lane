package p000;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: renamed from: qq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0621qq implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0659rq f29211i;

    public ChoreographerFrameCallbackC0621qq(C0659rq c0659rq) {
        this.f29211i = c0659rq;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f29211i.f30991l.removeCallbacks(this);
        this.f29211i.m9379c0();
        C0659rq c0659rq = this.f29211i;
        synchronized (c0659rq.f30992m) {
            if (c0659rq.f30997r) {
                c0659rq.f30997r = false;
                ArrayList arrayList = c0659rq.f30994o;
                c0659rq.f30994o = c0659rq.f30995p;
                c0659rq.f30995p = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29211i.m9379c0();
        C0659rq c0659rq = this.f29211i;
        synchronized (c0659rq.f30992m) {
            if (c0659rq.f30994o.isEmpty()) {
                c0659rq.f30990k.removeFrameCallback(this);
                c0659rq.f30997r = false;
            }
        }
    }
}
