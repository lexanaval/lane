package p000;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nj4 {

    /* JADX INFO: renamed from: a */
    public final C0138dm f23911a;

    /* JADX INFO: renamed from: b */
    public final dz3 f23912b;

    /* JADX INFO: renamed from: d */
    public boolean f23914d;

    /* JADX INFO: renamed from: e */
    public boolean f23915e;

    /* JADX INFO: renamed from: f */
    public boolean f23916f;

    /* JADX INFO: renamed from: g */
    public boolean f23917g;

    /* JADX INFO: renamed from: h */
    public boolean f23918h;

    /* JADX INFO: renamed from: i */
    public boolean f23919i;

    /* JADX INFO: renamed from: j */
    public bw8 f23920j;

    /* JADX INFO: renamed from: k */
    public sw8 f23921k;

    /* JADX INFO: renamed from: l */
    public wq5 f23922l;

    /* JADX INFO: renamed from: m */
    public uj7 f23923m;

    /* JADX INFO: renamed from: n */
    public uj7 f23924n;

    /* JADX INFO: renamed from: c */
    public final Object f23913c = new Object();

    /* JADX INFO: renamed from: o */
    public final CursorAnchorInfo.Builder f23925o = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: p */
    public final float[] f23926p = l15.m6480a();

    /* JADX INFO: renamed from: q */
    public final Matrix f23927q = new Matrix();

    public nj4(C0138dm c0138dm, dz3 dz3Var) {
        this.f23911a = c0138dm;
        this.f23912b = dz3Var;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01a7  */
    /* JADX INFO: renamed from: a */
    public final void m7590a() {
        int iM2614g;
        int iM2613f;
        dz3 dz3Var = this.f23912b;
        InputMethodManager inputMethodManagerM2703p = dz3Var.m2703p();
        View view = (View) dz3Var.f6937j;
        if (!inputMethodManagerM2703p.isActive(view) || this.f23920j == null || this.f23922l == null || this.f23921k == null || this.f23923m == null || this.f23924n == null) {
            return;
        }
        float[] fArr = this.f23926p;
        l15.m6483d(fArr);
        be4 be4Var = (be4) this.f23911a.f6352p.f19940z.getValue();
        if (be4Var != null) {
            if (!be4Var.mo639g()) {
                be4Var = null;
            }
            if (be4Var != null) {
                be4Var.mo640i(fArr);
            }
        }
        uj7 uj7Var = this.f23924n;
        uj7Var.getClass();
        float f = -uj7Var.f35799a;
        uj7 uj7Var2 = this.f23924n;
        uj7Var2.getClass();
        l15.m6487h(fArr, f, -uj7Var2.f35800b);
        Matrix matrix = this.f23927q;
        a25.m72z(matrix, fArr);
        bw8 bw8Var = this.f23920j;
        bw8Var.getClass();
        long j = bw8Var.f3362b;
        wq5 wq5Var = this.f23922l;
        wq5Var.getClass();
        sw8 sw8Var = this.f23921k;
        sw8Var.getClass();
        uj7 uj7Var3 = this.f23923m;
        uj7Var3.getClass();
        uj7 uj7Var4 = this.f23924n;
        uj7Var4.getClass();
        boolean z = this.f23916f;
        boolean z2 = this.f23917g;
        boolean z3 = this.f23918h;
        boolean z4 = this.f23919i;
        CursorAnchorInfo.Builder builder = this.f23925o;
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
            boolean zM6295r = kg3.m6295r(uj7Var3, fM7751j, uj7VarM9950c.f35800b);
            boolean zM6295r2 = kg3.m6295r(uj7Var3, fM7751j, uj7VarM9950c.f35802d);
            boolean z5 = sw8Var.m9948a(iMo10783l) == co7Var;
            int i = (zM6295r || zM6295r2) ? 1 : 0;
            if (!zM6295r || !zM6295r2) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            float f2 = uj7VarM9950c.f35800b;
            float f3 = uj7VarM9950c.f35802d;
            builder.setInsertionMarkerLocation(fM7751j, f2, f3, f3, i);
        }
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
                builder.setComposingText(iM2614g, bw8Var.f3361a.f32825j.subSequence(iM2614g, iM2613f));
                int iMo10783l2 = wq5Var.mo10783l(iM2614g);
                int iMo10783l3 = wq5Var.mo10783l(iM2613f);
                float[] fArr2 = new float[(iMo10783l3 - iMo10783l2) << 2];
                sw8Var.f32983b.m3453a(qr4.m8900c(iMo10783l2, iMo10783l3), fArr2);
                while (iM2614g < iM2613f) {
                    int iMo10783l4 = wq5Var.mo10783l(iM2614g);
                    int i2 = (iMo10783l4 - iMo10783l2) << 2;
                    float f4 = fArr2[i2];
                    float f5 = fArr2[i2 + 1];
                    int i3 = iM2614g;
                    float f6 = fArr2[i2 + 2];
                    float f7 = fArr2[i2 + 3];
                    int i4 = iMo10783l2;
                    int i5 = (uj7Var3.f35799a < f6 ? 1 : 0) & (f4 < uj7Var3.f35801c ? 1 : 0) & (uj7Var3.f35800b < f7 ? 1 : 0) & (f5 < uj7Var3.f35802d ? 1 : 0);
                    if (!kg3.m6295r(uj7Var3, f4, f5) || !kg3.m6295r(uj7Var3, f6, f7)) {
                        i5 |= 2;
                    }
                    if (sw8Var.m9948a(iMo10783l4) == co7Var) {
                        i5 |= 4;
                    }
                    builder.addCharacterBounds(i3, f4, f5, f6, f7, i5);
                    iM2614g = i3 + 1;
                    iMo10783l2 = i4;
                }
            }
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33 && z3) {
            AbstractC0820w2.m11252l(builder, uj7Var4);
        }
        if (i6 >= 34 && z4) {
            e65.m2787k(builder, sw8Var, uj7Var3);
        }
        dz3Var.m2703p().updateCursorAnchorInfo(view, builder.build());
        this.f23915e = false;
    }
}
