package p000;

import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kw8 implements i56 {

    /* JADX INFO: renamed from: a */
    public final View f18656a;

    /* JADX INFO: renamed from: b */
    public final oa1 f18657b;

    /* JADX INFO: renamed from: c */
    public final ExecutorC0060bj f18658c;

    /* JADX INFO: renamed from: d */
    public boolean f18659d;

    /* JADX INFO: renamed from: e */
    public y73 f18660e;

    /* JADX INFO: renamed from: f */
    public y73 f18661f;

    /* JADX INFO: renamed from: g */
    public bw8 f18662g;

    /* JADX INFO: renamed from: h */
    public zr3 f18663h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f18664i;

    /* JADX INFO: renamed from: j */
    public final kf4 f18665j;

    /* JADX INFO: renamed from: k */
    public Rect f18666k;

    /* JADX INFO: renamed from: l */
    public final eu1 f18667l;

    /* JADX INFO: renamed from: m */
    public final kf5 f18668m;

    /* JADX INFO: renamed from: n */
    public RunnableC0001a0 f18669n;

    public kw8(View view, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, ExecutorC0060bj executorC0060bj) {
        oa1 oa1Var = new oa1(view);
        this.f18656a = view;
        this.f18657b = oa1Var;
        this.f18658c = executorC0060bj;
        this.f18660e = new a78((byte) 28);
        this.f18661f = new a78((byte) 29);
        this.f18662g = new bw8(dx8.f6868b, 4, "");
        this.f18663h = zr3.f43805g;
        this.f18664i = new ArrayList();
        this.f18665j = o99.m7840K(hj4.f12911k, new mw7(this, (byte) 16));
        this.f18667l = new eu1(viewTreeObserverOnGlobalLayoutListenerC0429lj, oa1Var);
        this.f18668m = new kf5(0, new jw8[16]);
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: a */
    public final void mo3003a() {
        m6414i(jw8.f16867i);
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: b */
    public final void mo3004b() {
        m6414i(jw8.f16869k);
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: c */
    public final void mo3005c(bw8 bw8Var, wq5 wq5Var, sw8 sw8Var, C0804vn c0804vn, uj7 uj7Var, uj7 uj7Var2) {
        eu1 eu1Var = this.f18667l;
        synchronized (eu1Var.f8388c) {
            eu1Var.f8395j = bw8Var;
            eu1Var.f8397l = wq5Var;
            eu1Var.f8396k = sw8Var;
            eu1Var.f8398m = c0804vn;
            eu1Var.f8399n = uj7Var;
            eu1Var.f8400o = uj7Var2;
            if (eu1Var.f8390e || eu1Var.f8389d) {
                eu1Var.m3167a();
            }
        }
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: d */
    public final void mo3006d() {
        this.f18659d = false;
        this.f18660e = new a78((byte) 26);
        this.f18661f = new a78((byte) 27);
        this.f18666k = null;
        m6414i(jw8.f16868j);
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: e */
    public final void mo3007e(bw8 bw8Var, zr3 zr3Var, iv7 iv7Var, yn1 yn1Var) {
        this.f18659d = true;
        this.f18662g = bw8Var;
        this.f18663h = zr3Var;
        this.f18660e = iv7Var;
        this.f18661f = yn1Var;
        m6414i(jw8.f16867i);
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: f */
    public final void mo3008f(bw8 bw8Var, bw8 bw8Var2) {
        boolean z = (dx8.m2610c(this.f18662g.f3362b, bw8Var2.f3362b) && z14.m12812k(this.f18662g.f3363c, bw8Var2.f3363c)) ? false : true;
        this.f18662g = bw8Var2;
        int size = this.f18664i.size();
        for (int i = 0; i < size; i++) {
            qj7 qj7Var = (qj7) ((WeakReference) this.f18664i.get(i)).get();
            if (qj7Var != null) {
                qj7Var.f28902d = bw8Var2;
            }
        }
        eu1 eu1Var = this.f18667l;
        synchronized (eu1Var.f8388c) {
            eu1Var.f8395j = null;
            eu1Var.f8397l = null;
            eu1Var.f8396k = null;
            eu1Var.f8398m = C0767un.f35897l;
            eu1Var.f8399n = null;
            eu1Var.f8400o = null;
        }
        if (z14.m12812k(bw8Var, bw8Var2)) {
            if (z) {
                oa1 oa1Var = this.f18657b;
                int iM2614g = dx8.m2614g(bw8Var2.f3362b);
                int iM2613f = dx8.m2613f(bw8Var2.f3362b);
                dx8 dx8Var = this.f18662g.f3363c;
                int iM2614g2 = dx8Var != null ? dx8.m2614g(dx8Var.f6870a) : -1;
                dx8 dx8Var2 = this.f18662g.f3363c;
                ((InputMethodManager) ((kf4) oa1Var.f25077k).getValue()).updateSelection((View) oa1Var.f25076j, iM2614g, iM2613f, iM2614g2, dx8Var2 != null ? dx8.m2613f(dx8Var2.f6870a) : -1);
                return;
            }
            return;
        }
        if (bw8Var != null && (!z14.m12812k(bw8Var.f3361a.f32825j, bw8Var2.f3361a.f32825j) || (dx8.m2610c(bw8Var.f3362b, bw8Var2.f3362b) && !z14.m12812k(bw8Var.f3363c, bw8Var2.f3363c)))) {
            oa1 oa1Var2 = this.f18657b;
            ((InputMethodManager) ((kf4) oa1Var2.f25077k).getValue()).restartInput((View) oa1Var2.f25076j);
            return;
        }
        int size2 = this.f18664i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            qj7 qj7Var2 = (qj7) ((WeakReference) this.f18664i.get(i2)).get();
            if (qj7Var2 != null) {
                bw8 bw8Var3 = this.f18662g;
                oa1 oa1Var3 = this.f18657b;
                if (qj7Var2.f28906h) {
                    qj7Var2.f28902d = bw8Var3;
                    if (qj7Var2.f28904f) {
                        ((InputMethodManager) ((kf4) oa1Var3.f25077k).getValue()).updateExtractedText((View) oa1Var3.f25076j, qj7Var2.f28903e, ld0.m6745O(bw8Var3));
                    }
                    dx8 dx8Var3 = bw8Var3.f3363c;
                    long j = bw8Var3.f3362b;
                    int iM2614g3 = dx8Var3 != null ? dx8.m2614g(dx8Var3.f6870a) : -1;
                    dx8 dx8Var4 = bw8Var3.f3363c;
                    ((InputMethodManager) ((kf4) oa1Var3.f25077k).getValue()).updateSelection((View) oa1Var3.f25076j, dx8.m2614g(j), dx8.m2613f(j), iM2614g3, dx8Var4 != null ? dx8.m2613f(dx8Var4.f6870a) : -1);
                }
            }
        }
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: g */
    public final void mo3009g() {
        m6414i(jw8.f16870l);
    }

    @Override // p000.i56
    /* JADX INFO: renamed from: h */
    public final void mo3010h(uj7 uj7Var) {
        Rect rect;
        this.f18666k = new Rect(j15.m5435C(uj7Var.f35799a), j15.m5435C(uj7Var.f35800b), j15.m5435C(uj7Var.f35801c), j15.m5435C(uj7Var.f35802d));
        if (!this.f18664i.isEmpty() || (rect = this.f18666k) == null) {
            return;
        }
        this.f18656a.requestRectangleOnScreen(new Rect(rect));
    }

    /* JADX INFO: renamed from: i */
    public final void m6414i(jw8 jw8Var) {
        this.f18668m.m6248b(jw8Var);
        if (this.f18669n == null) {
            RunnableC0001a0 runnableC0001a0 = new RunnableC0001a0(this, (byte) 23);
            this.f18658c.execute(runnableC0001a0);
            this.f18669n = runnableC0001a0;
        }
    }
}
