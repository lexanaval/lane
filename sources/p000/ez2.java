package p000;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ez2 extends nb5 implements pz2, ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: w */
    public ViewTreeObserver f8609w;

    /* JADX INFO: renamed from: x */
    public final dz2 f8610x;

    /* JADX INFO: renamed from: y */
    public final dz2 f8611y;

    /* JADX WARN: Type inference failed for: r0v0, types: [dz2] */
    /* JADX WARN: Type inference failed for: r0v1, types: [dz2] */
    public ez2() {
        final byte b = 0;
        this.f8610x = new y73(this) { // from class: dz2

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ez2 f6935j;

            {
                this.f6935j = this;
            }

            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                byte b2 = b;
                dc9 dc9Var = dc9.f5870a;
                ez2 ez2Var = this.f6935j;
                k61 k61Var = (k61) obj;
                switch (b2) {
                    case 0:
                        View viewM11802z = x11.m11802z(ez2Var);
                        if (!viewM11802z.isFocused() && !viewM11802z.hasFocus()) {
                            kz2 focusOwner = C0823w5.m11356S(ez2Var).getFocusOwner();
                            View viewM6449D = l14.m6449D(ez2Var);
                            Integer numM4798c = hz2.m4798c(k61Var.f17350a);
                            int[] iArr = new int[2];
                            viewM6449D.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewM11802z.getLocationOnScreen(iArr2);
                            zz2 zz2VarM6469q = l14.m6469q(((mz2) focusOwner).f23029c);
                            Rect rect = null;
                            uj7 uj7VarM6471s = zz2VarM6469q != null ? l14.m6471s(zz2VarM6469q) : null;
                            if (uj7VarM6471s != null) {
                                int i = (int) uj7VarM6471s.f35799a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) uj7VarM6471s.f35800b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) uj7VarM6471s.f35801c) + i2) - i3, (((int) uj7VarM6471s.f35802d) + i5) - i6);
                            }
                            if (!hz2.m4797b(viewM11802z, numM4798c, rect)) {
                                k61Var.f17351b = true;
                            }
                        }
                        break;
                    default:
                        x11.m11802z(ez2Var);
                        break;
                }
                return dc9Var;
            }
        };
        final byte b2 = 1;
        this.f8611y = new y73(this) { // from class: dz2

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ez2 f6935j;

            {
                this.f6935j = this;
            }

            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                byte b3 = b2;
                dc9 dc9Var = dc9.f5870a;
                ez2 ez2Var = this.f6935j;
                k61 k61Var = (k61) obj;
                switch (b3) {
                    case 0:
                        View viewM11802z = x11.m11802z(ez2Var);
                        if (!viewM11802z.isFocused() && !viewM11802z.hasFocus()) {
                            kz2 focusOwner = C0823w5.m11356S(ez2Var).getFocusOwner();
                            View viewM6449D = l14.m6449D(ez2Var);
                            Integer numM4798c = hz2.m4798c(k61Var.f17350a);
                            int[] iArr = new int[2];
                            viewM6449D.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewM11802z.getLocationOnScreen(iArr2);
                            zz2 zz2VarM6469q = l14.m6469q(((mz2) focusOwner).f23029c);
                            Rect rect = null;
                            uj7 uj7VarM6471s = zz2VarM6469q != null ? l14.m6471s(zz2VarM6469q) : null;
                            if (uj7VarM6471s != null) {
                                int i = (int) uj7VarM6471s.f35799a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) uj7VarM6471s.f35800b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) uj7VarM6471s.f35801c) + i2) - i3, (((int) uj7VarM6471s.f35802d) + i5) - i6);
                            }
                            if (!hz2.m4797b(viewM11802z, numM4798c, rect)) {
                                k61Var.f17351b = true;
                            }
                        }
                        break;
                    default:
                        x11.m11802z(ez2Var);
                        break;
                }
                return dc9Var;
            }
        };
    }

    @Override // p000.pz2
    /* JADX INFO: renamed from: M */
    public final void mo736M(nz2 nz2Var) {
        nz2Var.mo4386c(false);
        nz2Var.mo7777b(this.f8610x);
        nz2Var.mo7779e(this.f8611y);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        ViewTreeObserver viewTreeObserver = l14.m6449D(this).getViewTreeObserver();
        this.f8609w = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        ViewTreeObserver viewTreeObserver = this.f8609w;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.f8609w = null;
        l14.m6449D(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    /* JADX INFO: renamed from: n1 */
    public final zz2 m3213n1() {
        boolean z;
        if (!this.f23501i.f23514v) {
            sy3.m9965b("visitLocalDescendants called on an unattached node");
        }
        nb5 nb5Var = this.f23501i;
        if ((nb5Var.f23504l & 1024) != 0) {
            boolean z2 = false;
            while (true) {
                nb5Var = nb5Var.f23506n;
                if (nb5Var == null) {
                    break;
                }
                if ((nb5Var.f23503k & 1024) != 0) {
                    nb5 nb5VarM11348K = nb5Var;
                    kf5 kf5Var = null;
                    while (nb5VarM11348K != null) {
                        if (nb5VarM11348K instanceof zz2) {
                            zz2 zz2Var = (zz2) nb5VarM11348K;
                            if (z2) {
                                return zz2Var;
                            }
                            z = false;
                            z2 = true;
                        } else {
                            z = true;
                        }
                        if (z && (nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                            int i = 0;
                            for (nb5 nb5Var2 = ((k32) nb5VarM11348K).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                                if ((nb5Var2.f23503k & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nb5VarM11348K = nb5Var2;
                                    } else {
                                        if (kf5Var == null) {
                                            kf5Var = new kf5(0, new nb5[16]);
                                        }
                                        if (nb5VarM11348K != null) {
                                            kf5Var.m6248b(nb5VarM11348K);
                                            nb5VarM11348K = null;
                                        }
                                        kf5Var.m6248b(nb5Var2);
                                    }
                                }
                            }
                            if (i != 1) {
                            }
                        }
                        nb5VarM11348K = C0823w5.m11348K(kf5Var);
                    }
                }
            }
        }
        fr2.m3619r("Could not find focus target of embedded view wrapper");
        return null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z;
        if (C0823w5.m11355R(this).f33853v != null) {
            View viewM11802z = x11.m11802z(this);
            kz2 focusOwner = C0823w5.m11356S(this).getFocusOwner();
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S = C0823w5.m11356S(this);
            boolean z2 = true;
            if (view != null && !view.equals(viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S)) {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent == null) {
                        z = false;
                        break;
                    } else {
                        if (parent == viewM11802z.getParent()) {
                            z = true;
                            break;
                        }
                        parent = parent.getParent();
                    }
                }
            } else {
                z = false;
                break;
            }
            if (view2 != null && !view2.equals(viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S)) {
                ViewParent parent2 = view2.getParent();
                while (true) {
                    if (parent2 == null) {
                        z2 = false;
                        break;
                    } else if (parent2 == viewM11802z.getParent()) {
                        break;
                    } else {
                        parent2 = parent2.getParent();
                    }
                }
            } else {
                z2 = false;
                break;
            }
            if (z && z2) {
                return;
            }
            if (z2) {
                zz2 zz2VarM3213n1 = m3213n1();
                if (zz2VarM3213n1.m13184s1().m10835a()) {
                    return;
                }
                C0823w5.m11347J(zz2VarM3213n1);
                return;
            }
            if (z && m3213n1().m13184s1().m10836b()) {
                ((mz2) focusOwner).m7372c(8, false, false);
            }
        }
    }
}
