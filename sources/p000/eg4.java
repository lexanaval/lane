package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eg4 {

    /* JADX INFO: renamed from: a */
    public final int f7641a;

    /* JADX INFO: renamed from: b */
    public final dg4[] f7642b;

    /* JADX INFO: renamed from: c */
    public final d65 f7643c;

    /* JADX INFO: renamed from: d */
    public final List f7644d;

    /* JADX INFO: renamed from: e */
    public final int f7645e;

    /* JADX INFO: renamed from: f */
    public final int f7646f;

    /* JADX INFO: renamed from: g */
    public final int f7647g;

    public eg4(int i, dg4[] dg4VarArr, d65 d65Var, List list, int i2) {
        this.f7641a = i;
        this.f7642b = dg4VarArr;
        this.f7643c = d65Var;
        this.f7644d = list;
        this.f7645e = i2;
        int iMax = 0;
        for (dg4 dg4Var : dg4VarArr) {
            iMax = Math.max(iMax, dg4Var.f6120n);
        }
        this.f7646f = iMax;
        int i3 = iMax + this.f7645e;
        this.f7647g = i3 >= 0 ? i3 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final dg4[] m2893a(int i, int i2, int i3) {
        dg4[] dg4VarArr = this.f7642b;
        int length = dg4VarArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            dg4 dg4Var = dg4VarArr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((pd3) this.f7644d.get(i5)).f27136a;
            dg4Var.m2402n(i, ((int[]) this.f7643c.f5581k)[i6], i2, i3, this.f7641a, i6);
            i6 += i8;
            i4++;
            i5 = i7;
        }
        return dg4VarArr;
    }
}
