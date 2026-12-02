package p000;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eu1 {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f8386a;

    /* JADX INFO: renamed from: b */
    public final oa1 f8387b;

    /* JADX INFO: renamed from: d */
    public boolean f8389d;

    /* JADX INFO: renamed from: e */
    public boolean f8390e;

    /* JADX INFO: renamed from: f */
    public boolean f8391f;

    /* JADX INFO: renamed from: g */
    public boolean f8392g;

    /* JADX INFO: renamed from: h */
    public boolean f8393h;

    /* JADX INFO: renamed from: i */
    public boolean f8394i;

    /* JADX INFO: renamed from: j */
    public bw8 f8395j;

    /* JADX INFO: renamed from: k */
    public sw8 f8396k;

    /* JADX INFO: renamed from: l */
    public wq5 f8397l;

    /* JADX INFO: renamed from: n */
    public uj7 f8399n;

    /* JADX INFO: renamed from: o */
    public uj7 f8400o;

    /* JADX INFO: renamed from: c */
    public final Object f8388c = new Object();

    /* JADX INFO: renamed from: m */
    public y73 f8398m = C0767un.f35898m;

    /* JADX INFO: renamed from: p */
    public final CursorAnchorInfo.Builder f8401p = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: q */
    public final float[] f8402q = l15.m6480a();

    /* JADX INFO: renamed from: r */
    public final Matrix f8403r = new Matrix();

    public eu1(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, oa1 oa1Var) {
        this.f8386a = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f8387b = oa1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m3167a() {
        int iM2614g;
        int iM2613f;
        oa1 oa1Var = this.f8387b;
        kf4 kf4Var = (kf4) oa1Var.f25077k;
        InputMethodManager inputMethodManager = (InputMethodManager) kf4Var.getValue();
        View view = (View) oa1Var.f25076j;
        if (inputMethodManager.isActive(view)) {
            y73 y73Var = this.f8398m;
            float[] fArr = this.f8402q;
            y73Var.mo37c(new l15(fArr));
            this.f8386a.m6856t(fArr);
            Matrix matrix = this.f8403r;
            a25.m72z(matrix, fArr);
            bw8 bw8Var = this.f8395j;
            bw8Var.getClass();
            long j = bw8Var.f3362b;
            wq5 wq5Var = this.f8397l;
            wq5Var.getClass();
            sw8 sw8Var = this.f8396k;
            sw8Var.getClass();
            fd5 fd5Var = sw8Var.f32983b;
            uj7 uj7Var = this.f8399n;
            uj7Var.getClass();
            float f = uj7Var.f35802d;
            float f2 = uj7Var.f35800b;
            uj7 uj7Var2 = this.f8400o;
            uj7Var2.getClass();
            boolean z = this.f8391f;
            boolean z2 = this.f8392g;
            boolean z3 = this.f8393h;
            boolean z4 = this.f8394i;
            CursorAnchorInfo.Builder builder = this.f8401p;
            builder.reset();
            builder.setMatrix(matrix);
            dx8 dx8Var = bw8Var.f3363c;
            int iM2614g2 = dx8.m2614g(j);
            builder.setSelectionRange(iM2614g2, dx8.m2613f(j));
            co7 co7Var = co7.f4707j;
            if (z && iM2614g2 >= 0) {
                int iMo10783l = wq5Var.mo10783l(iM2614g2);
                uj7 uj7VarM9950c = sw8Var.m9950c(iMo10783l);
                float fM7751j = nv4.m7751j(uj7VarM9950c.f35799a, 0.0f, (int) (sw8Var.f32984c >> 32));
                boolean zM13036o = zl5.m13036o(uj7Var, fM7751j, uj7VarM9950c.f35800b);
                boolean zM13036o2 = zl5.m13036o(uj7Var, fM7751j, uj7VarM9950c.f35802d);
                boolean z5 = sw8Var.m9948a(iMo10783l) == co7Var;
                int i = (zM13036o || zM13036o2) ? 1 : 0;
                if (!zM13036o || !zM13036o2) {
                    i |= 2;
                }
                if (z5) {
                    i |= 4;
                }
                float f3 = uj7VarM9950c.f35800b;
                float f4 = uj7VarM9950c.f35802d;
                builder.setInsertionMarkerLocation(fM7751j, f3, f4, f4, i);
            }
            CursorAnchorInfo.Builder builder2 = builder;
            if (z2) {
                if (dx8Var != null) {
                    long j2 = dx8Var.f6870a;
                    iM2614g = dx8.m2614g(j2);
                    iM2613f = dx8.m2613f(j2);
                } else {
                    iM2614g = -1;
                    iM2613f = -1;
                }
                if (iM2614g >= 0 && iM2614g < iM2613f) {
                    builder2.setComposingText(iM2614g, bw8Var.f3361a.f32825j.subSequence(iM2614g, iM2613f));
                    int iMo10783l2 = wq5Var.mo10783l(iM2614g);
                    int iMo10783l3 = wq5Var.mo10783l(iM2613f);
                    float[] fArr2 = new float[(iMo10783l3 - iMo10783l2) << 2];
                    fd5Var.m3453a(qr4.m8900c(iMo10783l2, iMo10783l3), fArr2);
                    while (iM2614g < iM2613f) {
                        int iMo10783l4 = wq5Var.mo10783l(iM2614g);
                        int i2 = (iMo10783l4 - iMo10783l2) << 2;
                        float f5 = fArr2[i2];
                        CursorAnchorInfo.Builder builder3 = builder2;
                        float f6 = fArr2[i2 + 1];
                        int i3 = iM2613f;
                        float f7 = fArr2[i2 + 2];
                        float f8 = fArr2[i2 + 3];
                        int i4 = iMo10783l2;
                        int i5 = (uj7Var.f35799a < f7 ? 1 : 0) & (f5 < uj7Var.f35801c ? 1 : 0) & (f2 < f8 ? 1 : 0) & (f6 < f ? 1 : 0);
                        if (!zl5.m13036o(uj7Var, f5, f6) || !zl5.m13036o(uj7Var, f7, f8)) {
                            i5 |= 2;
                        }
                        if (sw8Var.m9948a(iMo10783l4) == co7Var) {
                            i5 |= 4;
                        }
                        int i6 = iM2614g;
                        builder3.addCharacterBounds(i6, f5, f6, f7, f8, i5);
                        builder2 = builder3;
                        iM2614g = i6 + 1;
                        iM2613f = i3;
                        iMo10783l2 = i4;
                    }
                }
            }
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 33 && z3) {
                AbstractC0820w2.m11251k(builder2, uj7Var2);
            }
            if (i7 >= 34 && z4 && !uj7Var.m10736j()) {
                int i8 = fd5Var.f9236f - 1;
                if (i8 < 0) {
                    i8 = 0;
                }
                int iM7752k = nv4.m7752k(fd5Var.m3457e(f2), 0, i8);
                int iM7752k2 = nv4.m7752k(fd5Var.m3457e(f), 0, i8);
                if (iM7752k <= iM7752k2) {
                    while (true) {
                        builder2.addVisibleLineBounds(sw8Var.m9954g(iM7752k), fd5Var.m3458f(iM7752k), sw8Var.m9955h(iM7752k), fd5Var.m3454b(iM7752k));
                        if (iM7752k == iM7752k2) {
                            break;
                        } else {
                            iM7752k++;
                        }
                    }
                }
            }
            ((InputMethodManager) kf4Var.getValue()).updateCursorAnchorInfo(view, builder2.build());
            this.f8390e = false;
        }
    }
}
