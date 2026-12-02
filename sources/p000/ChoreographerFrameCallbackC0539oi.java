package p000;

import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Choreographer;
import android.view.Display;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewParent;
import com.google.android.filament.Camera;
import com.google.android.filament.Renderer;
import com.google.android.filament.SwapChain;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: oi */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0539oi implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: A */
    public volatile boolean f25403A;

    /* JADX INFO: renamed from: B */
    public boolean f25404B;

    /* JADX INFO: renamed from: C */
    public boolean f25405C;

    /* JADX INFO: renamed from: D */
    public boolean f25406D;

    /* JADX INFO: renamed from: E */
    public boolean f25407E;

    /* JADX INFO: renamed from: F */
    public boolean f25408F;

    /* JADX INFO: renamed from: G */
    public volatile boolean f25409G;

    /* JADX INFO: renamed from: H */
    public long f25410H;

    /* JADX INFO: renamed from: I */
    public int f25411I;

    /* JADX INFO: renamed from: J */
    public float f25412J;

    /* JADX INFO: renamed from: K */
    public float f25413K;

    /* JADX INFO: renamed from: L */
    public int f25414L;

    /* JADX INFO: renamed from: M */
    public int f25415M;

    /* JADX INFO: renamed from: N */
    public boolean f25416N;

    /* JADX INFO: renamed from: O */
    public float f25417O;

    /* JADX INFO: renamed from: P */
    public boolean f25418P;

    /* JADX INFO: renamed from: Q */
    public volatile float f25419Q;

    /* JADX INFO: renamed from: R */
    public final C0502ni f25420R;

    /* JADX INFO: renamed from: i */
    public final nu0 f25421i;

    /* JADX INFO: renamed from: j */
    public final C0471mo f25422j;

    /* JADX INFO: renamed from: k */
    public final C0126da f25423k;

    /* JADX INFO: renamed from: l */
    public final zq0 f25424l;

    /* JADX INFO: renamed from: m */
    public final ls0 f25425m;

    /* JADX INFO: renamed from: n */
    public final C0170ei f25426n;

    /* JADX INFO: renamed from: o */
    public final Choreographer f25427o = Choreographer.getInstance();

    /* JADX INFO: renamed from: p */
    public final ob9 f25428p;

    /* JADX INFO: renamed from: q */
    public final C0576pi f25429q;

    /* JADX INFO: renamed from: r */
    public final DisplayManager f25430r;

    /* JADX INFO: renamed from: s */
    public final ou0 f25431s;

    /* JADX INFO: renamed from: t */
    public final float[] f25432t;

    /* JADX INFO: renamed from: u */
    public final float[] f25433u;

    /* JADX INFO: renamed from: v */
    public final dc1 f25434v;

    /* JADX INFO: renamed from: w */
    public SwapChain f25435w;

    /* JADX INFO: renamed from: x */
    public Display f25436x;

    /* JADX INFO: renamed from: y */
    public C0613qi f25437y;

    /* JADX INFO: renamed from: z */
    public volatile boolean f25438z;

    public ChoreographerFrameCallbackC0539oi(nu0 nu0Var, C0471mo c0471mo, boolean z, C0126da c0126da, zq0 zq0Var) {
        this.f25421i = nu0Var;
        this.f25422j = c0471mo;
        this.f25423k = c0126da;
        this.f25424l = zq0Var;
        this.f25425m = c0471mo.f22521b;
        this.f25426n = c0471mo.f22522c;
        ob9 ob9Var = new ob9();
        byte b = 0;
        ob9Var.f25167g = false;
        this.f25428p = ob9Var;
        int i = 0;
        Class<ChoreographerFrameCallbackC0539oi> cls = ChoreographerFrameCallbackC0539oi.class;
        this.f25429q = new C0576pi(new C0308i8(2, ob9Var, ob9.class, "setDesiredSize", "setDesiredSize(II)V", 0, (byte) 3), new C0557p(1, this, cls, "replaceNativeSurface", "replaceNativeSurface(Landroid/view/Surface;)V", i, (byte) 6));
        Object systemService = nu0Var.getContext().getSystemService("display");
        systemService.getClass();
        this.f25430r = (DisplayManager) systemService;
        this.f25431s = new ou0();
        this.f25432t = new float[16];
        this.f25433u = new float[16];
        C0673s3 c0673s3 = new C0673s3(0, this, cls, "applyPresentationTransform", "applyPresentationTransform()V", i, (byte) 10);
        List list = c0471mo.f22534o;
        C0928z c0928z = new C0928z(c0471mo, (byte) 5);
        byte b2 = 1;
        C0287ho c0287ho = new C0287ho(c0471mo, b2);
        dc1 dc1Var = new dc1();
        dc1Var.f5823i = c0928z;
        dc1Var.f5824j = c0673s3;
        dc1Var.f5825k = c0287ho;
        yi0 yi0VarM12799M = z14.m12799M(list);
        dc1Var.f5826l = yi0VarM12799M;
        dc1Var.f5827m = new zi0(yi0VarM12799M != null);
        this.f25434v = dc1Var;
        this.f25411I = -1;
        this.f25417O = 1.0f;
        this.f25419Q = 1.0f;
        this.f25420R = new C0502ni(this);
        nu0Var.f24372j = new C0244gi(this, b);
        nu0Var.f24373k = new C0244gi(this, b2);
        if (z) {
            try {
                nu0Var.setOnTouchListener(new View.OnTouchListener() { // from class: hi
                    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
                    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        Object next;
                        final ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = this.f12827i;
                        motionEvent.getClass();
                        if (choreographerFrameCallbackC0539oi.f25403A || !choreographerFrameCallbackC0539oi.f25438z || choreographerFrameCallbackC0539oi.f25419Q <= 0.0f) {
                            return false;
                        }
                        int actionMasked = motionEvent.getActionMasked();
                        if (actionMasked == 0) {
                            choreographerFrameCallbackC0539oi.f25411I = motionEvent.getPointerId(0);
                            choreographerFrameCallbackC0539oi.f25412J = motionEvent.getX();
                            choreographerFrameCallbackC0539oi.f25413K = motionEvent.getY();
                            choreographerFrameCallbackC0539oi.m8016b();
                            ViewParent parent = choreographerFrameCallbackC0539oi.f25421i.getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        } else if (actionMasked == 1) {
                            choreographerFrameCallbackC0539oi.m8018d();
                            if (motionEvent.getActionMasked() == 1) {
                                choreographerFrameCallbackC0539oi.f25421i.performClick();
                                return true;
                            }
                        } else {
                            if (actionMasked == 2) {
                                int iFindPointerIndex = motionEvent.findPointerIndex(choreographerFrameCallbackC0539oi.f25411I);
                                if (iFindPointerIndex < 0) {
                                    choreographerFrameCallbackC0539oi.m8018d();
                                    return true;
                                }
                                float x = motionEvent.getX(iFindPointerIndex);
                                float y = motionEvent.getY(iFindPointerIndex);
                                final double d = x - choreographerFrameCallbackC0539oi.f25412J;
                                final double d2 = y - choreographerFrameCallbackC0539oi.f25413K;
                                final double width = choreographerFrameCallbackC0539oi.f25421i.getWidth();
                                final double height = choreographerFrameCallbackC0539oi.f25421i.getHeight();
                                choreographerFrameCallbackC0539oi.m8022h(new w73() { // from class: ii
                                    @Override // p000.w73
                                    /* JADX INFO: renamed from: b */
                                    public final Object mo240b() {
                                        choreographerFrameCallbackC0539oi.f25431s.m8148d(d, d2, width, height);
                                        return dc9.f5870a;
                                    }
                                });
                                choreographerFrameCallbackC0539oi.f25412J = x;
                                choreographerFrameCallbackC0539oi.f25413K = y;
                                choreographerFrameCallbackC0539oi.m8023i();
                                return true;
                            }
                            byte b3 = 3;
                            if (actionMasked == 3) {
                                choreographerFrameCallbackC0539oi.m8018d();
                                if (motionEvent.getActionMasked() == 1) {
                                    choreographerFrameCallbackC0539oi.f25421i.performClick();
                                    return true;
                                }
                            } else if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == choreographerFrameCallbackC0539oi.f25411I) {
                                Iterator it = nv4.m7740D(0, motionEvent.getPointerCount()).iterator();
                                do {
                                    if (!((r04) it).f29677k) {
                                        next = null;
                                        break;
                                    }
                                    next = ((l04) it).next();
                                } while (((Number) next).intValue() == motionEvent.getActionIndex());
                                Integer num = (Integer) next;
                                if (num == null) {
                                    choreographerFrameCallbackC0539oi.m8018d();
                                    return true;
                                }
                                choreographerFrameCallbackC0539oi.f25411I = motionEvent.getPointerId(num.intValue());
                                choreographerFrameCallbackC0539oi.f25412J = motionEvent.getX(num.intValue());
                                choreographerFrameCallbackC0539oi.f25413K = motionEvent.getY(num.intValue());
                                choreographerFrameCallbackC0539oi.m8022h(new C0244gi(choreographerFrameCallbackC0539oi, b3));
                                return true;
                            }
                        }
                        return true;
                    }
                });
            } catch (Throwable th) {
                m8017c();
                throw th;
            }
        }
        ob9Var.f25164d = this;
        Object obj = ob9Var.f25163c;
        if (obj == null) {
            ob9Var.f25163c = nu0Var;
            nu0Var.setOpaque(ob9Var.f25167g);
            ob9Var.f25166f = new nb9(ob9Var, nu0Var);
        } else if (obj != nu0Var) {
            nb9 nb9Var = ob9Var.f25166f;
            if (nb9Var != null) {
                nb9Var.f23520i.setSurfaceTextureListener(null);
                ob9Var.f25166f = null;
            }
            ob9Var.m7981a();
            ob9Var.f25163c = nu0Var;
            nu0Var.setOpaque(ob9Var.f25167g);
            ob9Var.f25166f = new nb9(ob9Var, nu0Var);
        }
        m8019e(nu0Var.getWidth(), nu0Var.getHeight());
    }

    /* JADX INFO: renamed from: a */
    public final void m8015a() {
        if (this.f25409G) {
            this.f25421i.setAlpha(this.f25419Q * (this.f25416N ? 1.0f : this.f25417O));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8016b() {
        if (this.f25403A || !this.f25438z || this.f25419Q <= 0.0f) {
            return;
        }
        this.f25416N = true;
        m8015a();
        m8022h(new C0244gi(this, (byte) 8));
        m8023i();
    }

    /* JADX INFO: renamed from: c */
    public final void m8017c() {
        if (this.f25403A) {
            return;
        }
        this.f25403A = true;
        this.f25427o.removeFrameCallback(this);
        this.f25405C = false;
        m8032r(false);
        ViewParent parent = this.f25421i.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        nu0 nu0Var = this.f25421i;
        nu0Var.f24373k = null;
        nu0Var.setOnTouchListener(null);
        this.f25421i.f24372j = null;
        ob9 ob9Var = this.f25428p;
        nb9 nb9Var = ob9Var.f25166f;
        if (nb9Var != null) {
            nb9Var.f23520i.setSurfaceTextureListener(null);
        }
        ob9Var.m7981a();
        ob9Var.f25163c = null;
        ob9Var.f25166f = null;
        this.f25428p.f25164d = null;
        this.f25426n.m2906c(new C0244gi(this, (byte) 7));
    }

    /* JADX INFO: renamed from: d */
    public final void m8018d() {
        this.f25411I = -1;
        ViewParent parent = this.f25421i.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        m8022h(new C0244gi(this, (byte) 5));
        m8023i();
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(final long j) {
        this.f25405C = false;
        if (this.f25403A || !this.f25438z || ((this.f25419Q <= 0.0f && this.f25409G) || !this.f25404B || !this.f25428p.f25165e)) {
            m8032r(false);
            return;
        }
        if (this.f25407E) {
            return;
        }
        C0576pi c0576pi = this.f25429q;
        if (c0576pi.m8431a()) {
            C0651ri c0651ri = c0576pi.f27305d.f28841a;
            if (z14.m12812k(c0576pi.f27307f, c0651ri)) {
                c0576pi.f27304c = c0651ri;
                c0576pi.f27307f = null;
                c0576pi.f27302a.mo5o(Integer.valueOf(c0651ri.f30514a), Integer.valueOf(c0651ri.f30515b));
                c0576pi.m8432b();
            } else {
                c0576pi.f27307f = c0651ri;
            }
        } else {
            c0576pi.f27307f = null;
        }
        long j2 = this.f25410H;
        double d = 0.0d;
        if (j2 != 0) {
            double d2 = (j - j2) / 1.0E9d;
            if (d2 >= 0.0d) {
                d = d2;
            }
        }
        final double d3 = d;
        this.f25410H = j;
        this.f25408F = false;
        this.f25407E = true;
        if (this.f25426n.m2906c(new w73() { // from class: mi
            /* JADX WARN: Code duplicated, block: B:46:0x00a8  */
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                boolean z;
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = this.f22253i;
                double d4 = d3;
                long j3 = j;
                xj7 xj7Var = new xj7();
                xj7 xj7Var2 = new xj7();
                xj7 xj7Var3 = new xj7();
                if (!choreographerFrameCallbackC0539oi.f25403A && choreographerFrameCallbackC0539oi.f25438z && ((choreographerFrameCallbackC0539oi.f25419Q > 0.0f || !choreographerFrameCallbackC0539oi.f25409G) && choreographerFrameCallbackC0539oi.f25435w != null)) {
                    try {
                        choreographerFrameCallbackC0539oi.m8030p();
                        if (choreographerFrameCallbackC0539oi.f25419Q > 0.0f) {
                            choreographerFrameCallbackC0539oi.f25431s.m8146a(d4);
                        }
                        choreographerFrameCallbackC0539oi.f25434v.m2300C(d4);
                        Renderer renderer = choreographerFrameCallbackC0539oi.f25422j.f22524e;
                        if (renderer == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        SwapChain swapChain = choreographerFrameCallbackC0539oi.f25435w;
                        if (swapChain == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        boolean zM1877a = renderer.m1877a(swapChain, j3);
                        xj7Var.f40405i = zM1877a;
                        if (zM1877a) {
                            try {
                                com.google.android.filament.View view = choreographerFrameCallbackC0539oi.f25422j.f22526g;
                                if (view == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                renderer.m1880d(view);
                                renderer.m1878b();
                            } catch (Throwable th) {
                                renderer.m1878b();
                                throw th;
                            }
                        }
                        ou0 ou0Var = choreographerFrameCallbackC0539oi.f25431s;
                        if (!ou0Var.f26255c ? !(ou0Var.f26271s || ou0Var.f26256d) : !(Math.abs(ou0Var.f26257e - ou0Var.f26253a) > 1.0E-4d || Math.abs(ou0Var.f26258f - ou0Var.f26254b) > 1.0E-4d)) {
                            z = true;
                        } else if (((zi0) choreographerFrameCallbackC0539oi.f25434v.f5827m).f43404c) {
                            z = true;
                        } else {
                            z = false;
                        }
                        xj7Var2.f40405i = z;
                    } catch (Exception unused) {
                        xj7Var3.f40405i = true;
                    }
                }
                choreographerFrameCallbackC0539oi.f25426n.f7704c.post(new RunnableC0134di(new C0533oc((Object) choreographerFrameCallbackC0539oi, (Object) xj7Var, (Object) xj7Var2, (Object) xj7Var3, (byte) 1), (byte) 1));
                return dc9.f5870a;
            }
        })) {
            return;
        }
        this.f25407E = false;
        m8028n(false);
        this.f25423k.mo240b();
    }

    /* JADX INFO: renamed from: e */
    public final void m8019e(int i, int i2) {
        if (this.f25403A) {
            return;
        }
        C0576pi c0576pi = this.f25429q;
        c0576pi.getClass();
        C0651ri c0651ri = new C0651ri(i, i2);
        if (!c0651ri.m9284a() || c0651ri.equals(c0576pi.f27305d.f28841a)) {
            return;
        }
        c0576pi.f27305d = C0613qi.m8718a(c0576pi.f27305d, c0651ri, 0.0d, 2);
        c0576pi.f27307f = null;
        if (!c0576pi.f27304c.m9284a()) {
            c0576pi.f27304c = c0651ri;
            c0576pi.f27307f = null;
            c0576pi.f27302a.mo5o(Integer.valueOf(i), Integer.valueOf(i2));
            c0576pi.m8432b();
        }
        m8023i();
    }

    /* JADX INFO: renamed from: f */
    public final void m8020f(Surface surface) {
        surface.getClass();
        if (this.f25403A) {
            return;
        }
        this.f25404B = true;
        m8019e(this.f25421i.getWidth(), this.f25421i.getHeight());
        C0576pi c0576pi = this.f25429q;
        c0576pi.getClass();
        c0576pi.f27308g = surface;
        c0576pi.m8432b();
        m8023i();
    }

    /* JADX INFO: renamed from: g */
    public final void m8021g(int i, int i2) {
        if (this.f25403A) {
            return;
        }
        if (!this.f25429q.f27304c.m9284a()) {
            m8019e(i, i2);
        }
        C0651ri c0651ri = this.f25429q.f27304c;
        if (c0651ri.m9284a()) {
            int i3 = this.f25414L;
            int i4 = c0651ri.f30514a;
            if (i3 == i4 && this.f25415M == c0651ri.f30515b) {
                return;
            }
            this.f25414L = i4;
            this.f25415M = c0651ri.f30515b;
            this.f25426n.m2905b(new C0058bh(this, c0651ri, (byte) 2));
            m8023i();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m8022h(w73 w73Var) {
        this.f25426n.m2906c(new C0058bh(this, w73Var, (byte) 1));
    }

    /* JADX INFO: renamed from: i */
    public final void m8023i() {
        this.f25408F = true;
        m8024j();
    }

    /* JADX INFO: renamed from: j */
    public final void m8024j() {
        if (this.f25403A || !this.f25438z) {
            return;
        }
        if ((this.f25419Q > 0.0f || !this.f25409G) && this.f25404B && !this.f25405C && !this.f25407E) {
            m8032r(true);
            this.f25405C = true;
            this.f25427o.postFrameCallback(this);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m8025k(float f) {
        double dM7751j;
        if (this.f25403A) {
            return;
        }
        C0576pi c0576pi = this.f25429q;
        if (Math.abs(f) <= Float.MAX_VALUE) {
            c0576pi.getClass();
            dM7751j = nv4.m7751j(f, 0.0f, 1.0f);
        } else {
            dM7751j = 0.0d;
        }
        if (c0576pi.f27305d.f28842b != dM7751j) {
            c0576pi.f27305d = C0613qi.m8718a(c0576pi.f27305d, null, dM7751j, 1);
            c0576pi.f27307f = null;
            m8023i();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m8026l(boolean z) {
        if (this.f25403A) {
            return;
        }
        C0576pi c0576pi = this.f25429q;
        if (c0576pi.f27306e != z) {
            c0576pi.f27306e = z;
            c0576pi.f27307f = null;
            m8023i();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m8027m(float f) {
        if (this.f25403A) {
            return;
        }
        float fM7751j = Math.abs(f) <= Float.MAX_VALUE ? nv4.m7751j(f, 0.0f, 1.0f) : 1.0f;
        if (this.f25419Q == fM7751j) {
            return;
        }
        this.f25419Q = fM7751j;
        m8015a();
        this.f25410H = 0L;
        m8022h(new C0244gi(this, (byte) 6));
        if (fM7751j > 0.0f || !this.f25409G) {
            m8023i();
            return;
        }
        this.f25427o.removeFrameCallback(this);
        this.f25405C = false;
        m8032r(false);
    }

    /* JADX INFO: renamed from: n */
    public final void m8028n(boolean z) {
        if (this.f25403A || this.f25438z == z) {
            return;
        }
        this.f25438z = z;
        this.f25410H = 0L;
        m8022h(new C0428li(this, z, (byte) 0));
        if (z) {
            m8023i();
            return;
        }
        m8018d();
        this.f25427o.removeFrameCallback(this);
        this.f25405C = false;
        m8032r(false);
    }

    /* JADX INFO: renamed from: o */
    public final void m8029o(float f) {
        if (this.f25403A || this.f25416N) {
            return;
        }
        float fM7751j = Math.abs(f) <= Float.MAX_VALUE ? nv4.m7751j(f, 0.0f, 1.0f) : 1.0f;
        if (this.f25417O != fM7751j) {
            this.f25417O = fM7751j;
            m8015a();
            m8022h(new C0353ji(this, fM7751j, (byte) 0));
            m8023i();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m8030p() {
        C0613qi c0613qi = this.f25429q.f27305d;
        if (c0613qi.equals(this.f25437y)) {
            return;
        }
        C0651ri c0651ri = c0613qi.f28841a;
        int i = c0651ri.f30514a;
        int i2 = c0651ri.f30515b;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        double d = c0613qi.f28842b;
        C0471mo c0471mo = this.f25422j;
        Camera camera = c0471mo.f22527h;
        if (camera == null) {
            fr2.m3619r("Required value was null.");
            return;
        }
        double d2 = ((double) i) / ((double) i2);
        if (d > 0.0d) {
            double d3 = c0471mo.f22531l;
            double d4 = this.f25425m.f20310g.f38856b;
            if (Math.abs(d3) > Double.MAX_VALUE || d3 <= 0.0d) {
                fr2.m3618q("Failed requirement.");
                return;
            }
            if (Math.abs(d4) > Double.MAX_VALUE || 1.0d > d4 || d4 > 150.0d) {
                fr2.m3618q("Failed requirement.");
                return;
            }
            if (Math.abs(d2) > Double.MAX_VALUE || d2 <= 0.0d) {
                fr2.m3618q("Failed requirement.");
                return;
            }
            double dTan = Math.tan((d4 * 3.141592653589793d) / 360.0d);
            double dMin = Math.min(dTan, dTan * d2) * 0.9d;
            double dSqrt = Math.sqrt((1.0d / (dMin * dMin)) + 1.0d) * d3;
            double dMax = Math.max(0.001d, (dSqrt - d3) * 0.5d);
            double dMax2 = Math.max(2000.0d, (d3 * 2.0d) + dSqrt);
            List list = this.f25425m.f20310g.f38858d;
            double dDoubleValue = ((((double) this.f25422j.f22530k[0]) - ((Number) list.get(0)).doubleValue()) * d) + ((Number) list.get(0)).doubleValue();
            double dDoubleValue2 = ((((double) this.f25422j.f22530k[1]) - ((Number) list.get(1)).doubleValue()) * d) + ((Number) list.get(1)).doubleValue();
            double dDoubleValue3 = ((((double) this.f25422j.f22530k[2]) - ((Number) list.get(2)).doubleValue()) * d) + ((Number) list.get(2)).doubleValue();
            double d5 = this.f25425m.f20310g.f38857c;
            camera.m1832b(dDoubleValue, dDoubleValue2, ((dSqrt - d5) * d) + d5 + dDoubleValue3, dDoubleValue, dDoubleValue2, dDoubleValue3);
            camera.m1834d(this.f25425m.f20310g.f38856b, d2, ((dMax - 0.01d) * d) + 0.01d, ((dMax2 - 2000.0d) * d) + 2000.0d);
        } else {
            List list2 = this.f25425m.f20310g.f38858d;
            camera.m1832b(((Number) list2.get(0)).doubleValue(), ((Number) list2.get(1)).doubleValue(), ((Number) list2.get(2)).doubleValue() + this.f25425m.f20310g.f38857c, ((Number) list2.get(0)).doubleValue(), ((Number) list2.get(1)).doubleValue(), ((Number) list2.get(2)).doubleValue());
            camera.m1834d(this.f25425m.f20310g.f38856b, d2, 0.01d, 2000.0d);
        }
        this.f25437y = c0613qi;
    }

    /* JADX INFO: renamed from: q */
    public final void m8031q(Display display) {
        Renderer renderer = this.f25422j.f22524e;
        if (renderer == null) {
            fr2.m3619r("Required value was null.");
            return;
        }
        lm7 lm7Var = renderer.f4720b;
        if (lm7Var == null) {
            lm7Var = new lm7();
            lm7Var.f20064a = 60.0f;
            renderer.f4720b = lm7Var;
        }
        lm7Var.f20064a = display.getRefreshRate();
        renderer.m1882f(lm7Var);
    }

    /* JADX INFO: renamed from: r */
    public final void m8032r(boolean z) {
        if (Build.VERSION.SDK_INT < 35 || this.f25406D == z) {
            return;
        }
        this.f25406D = z;
        this.f25421i.setRequestedFrameRate(z ? -4.0f : Float.NaN);
    }
}
