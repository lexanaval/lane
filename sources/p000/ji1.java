package p000;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ji1 implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a */
    public final h38 f16258a;

    /* JADX INFO: renamed from: b */
    public final t04 f16259b;

    /* JADX INFO: renamed from: c */
    public final wx7 f16260c;

    /* JADX INFO: renamed from: d */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f16261d;

    /* JADX INFO: renamed from: e */
    public final q41 f16262e;

    /* JADX INFO: renamed from: f */
    public final jk3 f16263f;

    public ji1(h38 h38Var, t04 t04Var, q41 q41Var, wx7 wx7Var, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        this.f16258a = h38Var;
        this.f16259b = t04Var;
        this.f16260c = wx7Var;
        this.f16261d = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f16262e = new q41(q41Var.f28327j.mo88J(c92.f3927j));
        this.f16263f = new jk3(t04Var.m9990b(), new ii1(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m5706a(ScrollCaptureSession scrollCaptureSession, t04 t04Var, pn1 pn1Var) {
        hi1 hi1Var;
        int i;
        int i2;
        ScrollCaptureSession scrollCaptureSessionM11551i;
        int i3;
        t04 t04Var2;
        int i4;
        int iM7752k;
        int iM7752k2;
        int i5;
        int i6;
        Canvas canvasLockHardwareCanvas;
        if (pn1Var instanceof hi1) {
            hi1Var = (hi1) pn1Var;
            int i7 = hi1Var.f12839r;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                hi1Var.f12839r = i7 - Integer.MIN_VALUE;
            } else {
                hi1Var = new hi1(this, pn1Var);
            }
        } else {
            hi1Var = new hi1(this, pn1Var);
        }
        Object obj = hi1Var.f12837p;
        int i8 = hi1Var.f12839r;
        jk3 jk3Var = this.f16263f;
        ap1 ap1Var = ap1.f1423i;
        if (i8 == 0) {
            yy4.m12769w(obj);
            i = t04Var.f33181b;
            i2 = t04Var.f33183d;
            hi1Var.f12833l = scrollCaptureSession;
            hi1Var.f12834m = t04Var;
            hi1Var.f12835n = i;
            hi1Var.f12836o = i2;
            hi1Var.f12839r = 1;
            if (i > i2) {
                jk3Var.getClass();
                throw new IllegalArgumentException(("Expected min=" + i + " ≤ max=" + i2).toString());
            }
            int i9 = i2 - i;
            int i10 = jk3Var.f16346a;
            if (i9 > i10) {
                fr2.m3611j(tc5.m10167j(i9, i10, "Expected range (", ") to be ≤ viewportSize="));
                return null;
            }
            Object objM5722b = jk3Var.m5722b((((i9 / 2) + i) - (i10 / 2)) - jk3Var.f16347b, hi1Var);
            Object obj2 = dc9.f5870a;
            if (objM5722b != ap1Var) {
                objM5722b = obj2;
            }
            if (objM5722b == ap1Var) {
                obj2 = objM5722b;
            }
            if (obj2 != ap1Var) {
            }
            return ap1Var;
        }
        if (i8 == 1) {
            int i11 = hi1Var.f12836o;
            int i12 = hi1Var.f12835n;
            t04 t04Var3 = hi1Var.f12834m;
            ScrollCaptureSession scrollCaptureSessionM11551i2 = AbstractC0837wj.m11551i(hi1Var.f12833l);
            yy4.m12769w(obj);
            i = i12;
            t04Var = t04Var3;
            i2 = i11;
            scrollCaptureSession = scrollCaptureSessionM11551i2;
        } else {
            if (i8 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = hi1Var.f12836o;
            i4 = hi1Var.f12835n;
            t04Var2 = hi1Var.f12834m;
            scrollCaptureSessionM11551i = AbstractC0837wj.m11551i(hi1Var.f12833l);
            yy4.m12769w(obj);
        }
        iM7752k = nv4.m7752k(i4 - j15.m5435C(jk3Var.f16347b), 0, jk3Var.f16346a);
        iM7752k2 = nv4.m7752k(i3 - j15.m5435C(jk3Var.f16347b), 0, jk3Var.f16346a);
        i5 = t04Var2.f33180a;
        i6 = t04Var2.f33182c;
        if (iM7752k == iM7752k2) {
            return t04.f33179e;
        }
        canvasLockHardwareCanvas = scrollCaptureSessionM11551i.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iM7752k);
            t04 t04Var4 = this.f16259b;
            canvasLockHardwareCanvas.translate(-t04Var4.f33180a, -t04Var4.f33181b);
            this.f16261d.getRootView().draw(canvasLockHardwareCanvas);
            int iM5435C = j15.m5435C(jk3Var.f16347b);
            return new t04(i5, iM7752k + iM5435C, i6, iM7752k2 + iM5435C);
        } finally {
            scrollCaptureSessionM11551i.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        md1 md1Var = new md1((byte) 21);
        hi1Var.f12833l = scrollCaptureSession;
        hi1Var.f12834m = t04Var;
        hi1Var.f12835n = i;
        hi1Var.f12836o = i2;
        hi1Var.f12839r = 2;
        qo1 qo1Var = hi1Var.f27540j;
        qo1Var.getClass();
        if (rq4.m9396n(qo1Var).m10356a(hi1Var, md1Var) != ap1Var) {
            scrollCaptureSessionM11551i = scrollCaptureSession;
            i3 = i2;
            t04Var2 = t04Var;
            i4 = i;
            iM7752k = nv4.m7752k(i4 - j15.m5435C(jk3Var.f16347b), 0, jk3Var.f16346a);
            iM7752k2 = nv4.m7752k(i3 - j15.m5435C(jk3Var.f16347b), 0, jk3Var.f16346a);
            i5 = t04Var2.f33180a;
            i6 = t04Var2.f33182c;
            if (iM7752k == iM7752k2) {
                return t04.f33179e;
            }
            canvasLockHardwareCanvas = scrollCaptureSessionM11551i.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iM7752k);
            t04 t04Var5 = this.f16259b;
            canvasLockHardwareCanvas.translate(-t04Var5.f33180a, -t04Var5.f33181b);
            this.f16261d.getRootView().draw(canvasLockHardwareCanvas);
            int iM5435C2 = j15.m5435C(jk3Var.f16347b);
            return new t04(i5, iM7752k + iM5435C2, i6, iM7752k2 + iM5435C2);
        }
        return ap1Var;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        e65.m2776G(this.f16262e, om5.f25906j, null, new C0520o(this, runnable, null, (byte) 27), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        xf8 xf8VarM2776G = e65.m2776G(this.f16262e, null, null, new gi1(this, scrollCaptureSession, rect, consumer, null), 3);
        xf8VarM2776G.mo878S(new s11(cancellationSignal, (byte) 4));
        cancellationSignal.setOnCancelListener(new ki1(xf8VarM2776G, (byte) 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(v15.m10878J(this.f16259b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f16263f.f16347b = 0.0f;
        this.f16260c.f39431a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
