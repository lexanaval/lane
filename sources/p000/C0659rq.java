package p000;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: renamed from: rq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0659rq extends so1 {

    /* JADX INFO: renamed from: u */
    public static final rp8 f30988u = new rp8(new C0061bk(6));

    /* JADX INFO: renamed from: v */
    public static final C0584pq f30989v = new C0584pq((byte) 0);

    /* JADX INFO: renamed from: k */
    public final Choreographer f30990k;

    /* JADX INFO: renamed from: l */
    public final Handler f30991l;

    /* JADX INFO: renamed from: q */
    public boolean f30996q;

    /* JADX INFO: renamed from: r */
    public boolean f30997r;

    /* JADX INFO: renamed from: t */
    public final C0733tq f30999t;

    /* JADX INFO: renamed from: m */
    public final Object f30992m = new Object();

    /* JADX INFO: renamed from: n */
    public final g00 f30993n = new g00();

    /* JADX INFO: renamed from: o */
    public ArrayList f30994o = new ArrayList();

    /* JADX INFO: renamed from: p */
    public ArrayList f30995p = new ArrayList();

    /* JADX INFO: renamed from: s */
    public final ChoreographerFrameCallbackC0621qq f30998s = new ChoreographerFrameCallbackC0621qq(this);

    public C0659rq(Choreographer choreographer, Handler handler) {
        this.f30990k = choreographer;
        this.f30991l = handler;
        this.f30999t = new C0733tq(choreographer, this);
    }

    @Override // p000.so1
    /* JADX INFO: renamed from: Y */
    public final void mo840Y(qo1 qo1Var, Runnable runnable) {
        synchronized (this.f30992m) {
            this.f30993n.addLast(runnable);
            if (!this.f30996q) {
                this.f30996q = true;
                this.f30991l.post(this.f30998s);
                if (!this.f30997r) {
                    this.f30997r = true;
                    this.f30990k.postFrameCallback(this.f30998s);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m9379c0() {
        Runnable runnable;
        boolean z;
        do {
            synchronized (this.f30992m) {
                runnable = (Runnable) this.f30993n.m3885o();
            }
            while (runnable != null) {
                runnable.run();
                synchronized (this.f30992m) {
                    runnable = (Runnable) this.f30993n.m3885o();
                }
            }
            synchronized (this.f30992m) {
                if (this.f30993n.isEmpty()) {
                    z = false;
                    this.f30996q = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }
}
