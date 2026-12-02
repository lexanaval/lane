package p000;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t51 implements k78 {

    /* JADX INFO: renamed from: a */
    public final C0951zm f33386a;

    /* JADX INFO: renamed from: b */
    public long f33387b;

    /* JADX INFO: renamed from: c */
    public hv5 f33388c;

    public t51(String str) {
        str.getClass();
        ep3 ep3Var = new ep3((byte) 21);
        ep3Var.m3105S(str);
        this.f33386a = ep3.m3082a0(ep3Var);
        this.f33387b = 9205357640488583168L;
    }

    @Override // p000.k78
    /* JADX INFO: renamed from: a */
    public final cr4 mo6028a(long j, ce4 ce4Var, e42 e42Var) {
        ce4Var.getClass();
        e42Var.getClass();
        hv5 hv5Var = this.f33388c;
        if (hv5Var != null) {
            if (!ib8.m4952a(j, this.f33387b)) {
                hv5Var = null;
            }
            if (hv5Var != null) {
                return hv5Var;
            }
        }
        C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
        C0951zm.m13049a(c0951zmM1818a, this.f33386a);
        float[] fArrM6480a = l15.m6480a();
        l15.m6485f(fArrM6480a, Float.intBitsToFloat((int) (j >> 32)) / 100.0f, Float.intBitsToFloat((int) (4294967295L & j)) / 100.0f);
        Matrix matrix = c0951zmM1818a.f43579d;
        if (matrix == null) {
            matrix = new Matrix();
            c0951zmM1818a.f43579d = matrix;
        }
        a25.m72z(matrix, fArrM6480a);
        Path path = c0951zmM1818a.f43576a;
        Matrix matrix2 = c0951zmM1818a.f43579d;
        matrix2.getClass();
        path.transform(matrix2);
        hv5 hv5Var2 = new hv5(c0951zmM1818a);
        this.f33387b = j;
        this.f33388c = hv5Var2;
        return hv5Var2;
    }
}
