package p000;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fu1 {

    /* JADX INFO: renamed from: a */
    public final p79 f10005a;

    /* JADX INFO: renamed from: b */
    public final uw8 f10006b;

    /* JADX INFO: renamed from: c */
    public final dz3 f10007c;

    /* JADX INFO: renamed from: d */
    public final zo1 f10008d;

    /* JADX INFO: renamed from: e */
    public xf8 f10009e;

    /* JADX INFO: renamed from: f */
    public boolean f10010f;

    /* JADX INFO: renamed from: g */
    public boolean f10011g;

    /* JADX INFO: renamed from: h */
    public boolean f10012h;

    /* JADX INFO: renamed from: i */
    public boolean f10013i;

    /* JADX INFO: renamed from: j */
    public final CursorAnchorInfo.Builder f10014j = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: k */
    public final float[] f10015k = l15.m6480a();

    /* JADX INFO: renamed from: l */
    public final Matrix f10016l = new Matrix();

    public fu1(p79 p79Var, uw8 uw8Var, dz3 dz3Var, zo1 zo1Var) {
        this.f10005a = p79Var;
        this.f10006b = uw8Var;
        this.f10007c = dz3Var;
        this.f10008d = zo1Var;
    }

    /* JADX INFO: renamed from: a */
    public final CursorAnchorInfo m3666a() {
        be4 be4Var;
        be4 be4VarM10813b;
        sw8 sw8VarM10814c;
        int iM2614g;
        int iM2613f;
        uw8 uw8Var = this.f10006b;
        be4 be4VarM10816e = uw8Var.m10816e();
        if (be4VarM10816e != null) {
            if (!be4VarM10816e.mo639g()) {
                be4VarM10816e = null;
            }
            if (be4VarM10816e != null && (be4Var = (be4) uw8Var.f36232d.getValue()) != null) {
                if (!be4Var.mo639g()) {
                    be4Var = null;
                }
                if (be4Var != null && (be4VarM10813b = uw8Var.m10813b()) != null) {
                    if (!be4VarM10813b.mo639g()) {
                        be4VarM10813b = null;
                    }
                    if (be4VarM10813b != null && (sw8VarM10814c = uw8Var.m10814c()) != null) {
                        vs8 vs8VarM8327d = this.f10005a.m8327d();
                        float[] fArr = this.f10015k;
                        l15.m6483d(fArr);
                        be4VarM10816e.mo640i(fArr);
                        Matrix matrix = this.f10016l;
                        a25.m72z(matrix, fArr);
                        uj7 uj7VarM10739m = qr4.m8895K(be4Var).m10739m(be4VarM10816e.mo632J(be4Var, 0L));
                        uj7 uj7VarM10739m2 = qr4.m8895K(be4VarM10813b).m10739m(be4VarM10816e.mo632J(be4VarM10813b, 0L));
                        long j = vs8VarM8327d.f37528l;
                        dx8 dx8Var = vs8VarM8327d.f37529m;
                        boolean z = this.f10010f;
                        boolean z2 = this.f10011g;
                        boolean z3 = this.f10012h;
                        boolean z4 = this.f10013i;
                        CursorAnchorInfo.Builder builder = this.f10014j;
                        builder.reset();
                        builder.setMatrix(matrix);
                        int iM2614g2 = dx8.m2614g(j);
                        builder.setSelectionRange(iM2614g2, dx8.m2613f(j));
                        co7 co7Var = co7.f4707j;
                        if (z && iM2614g2 >= 0) {
                            uj7 uj7VarM9950c = sw8VarM10814c.m9950c(iM2614g2);
                            float fM7751j = nv4.m7751j(uj7VarM9950c.f35799a, 0.0f, (int) (sw8VarM10814c.f32984c >> 32));
                            boolean zM6295r = kg3.m6295r(uj7VarM10739m, fM7751j, uj7VarM9950c.f35800b);
                            boolean zM6295r2 = kg3.m6295r(uj7VarM10739m, fM7751j, uj7VarM9950c.f35802d);
                            boolean z5 = sw8VarM10814c.m9948a(iM2614g2) == co7Var;
                            int i = (zM6295r || zM6295r2) ? 1 : 0;
                            if (!zM6295r || !zM6295r2) {
                                i |= 2;
                            }
                            if (z5) {
                                i |= 4;
                            }
                            int i2 = i;
                            float f = uj7VarM9950c.f35800b;
                            float f2 = uj7VarM9950c.f35802d;
                            builder.setInsertionMarkerLocation(fM7751j, f, f2, f2, i2);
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
                                builder.setComposingText(iM2614g, vs8VarM8327d.f37527k.subSequence(iM2614g, iM2613f));
                                float[] fArr2 = new float[(iM2613f - iM2614g) << 2];
                                sw8VarM10814c.f32983b.m3453a(qr4.m8900c(iM2614g, iM2613f), fArr2);
                                int i3 = iM2614g;
                                while (i3 < iM2613f) {
                                    int i4 = (i3 - iM2614g) << 2;
                                    float f3 = fArr2[i4];
                                    float f4 = fArr2[i4 + 1];
                                    float f5 = fArr2[i4 + 2];
                                    float f6 = fArr2[i4 + 3];
                                    int i5 = iM2614g;
                                    int i6 = (uj7VarM10739m.f35799a < f5 ? 1 : 0) & (f3 < uj7VarM10739m.f35801c ? 1 : 0) & (uj7VarM10739m.f35800b < f6 ? 1 : 0) & (f4 < uj7VarM10739m.f35802d ? 1 : 0);
                                    if (!kg3.m6295r(uj7VarM10739m, f3, f4) || !kg3.m6295r(uj7VarM10739m, f5, f6)) {
                                        i6 |= 2;
                                    }
                                    if (sw8VarM10814c.m9948a(i3) == co7Var) {
                                        i6 |= 4;
                                    }
                                    builder.addCharacterBounds(i3, f3, f4, f5, f6, i6);
                                    i3++;
                                    iM2614g = i5;
                                }
                            }
                        }
                        int i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 33 && z3) {
                            AbstractC0820w2.m11252l(builder, uj7VarM10739m2);
                        }
                        if (i7 >= 34 && z4) {
                            e65.m2787k(builder, sw8VarM10814c, uj7VarM10739m);
                        }
                        return builder.build();
                    }
                }
            }
        }
        return null;
    }
}
