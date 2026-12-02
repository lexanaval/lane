package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zf4 {

    /* JADX INFO: renamed from: a */
    public final d65 f43292a;

    /* JADX INFO: renamed from: b */
    public final int f43293b;

    /* JADX INFO: renamed from: c */
    public final int f43294c;

    /* JADX INFO: renamed from: d */
    public final yf4 f43295d;

    /* JADX INFO: renamed from: e */
    public final ig4 f43296e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ d65 f43297f;

    public zf4(d65 d65Var, int i, int i2, yf4 yf4Var, ig4 ig4Var) {
        this.f43297f = d65Var;
        this.f43292a = d65Var;
        this.f43293b = i;
        this.f43294c = i2;
        this.f43295d = yf4Var;
        this.f43296e = ig4Var;
    }

    /* JADX INFO: renamed from: a */
    public final long m12932a(int i, int i2) {
        int i3;
        d65 d65Var = this.f43292a;
        int[] iArr = (int[]) d65Var.f5580j;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = (int[]) d65Var.f5581k;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 < 0) {
            uy3.m10832a("width must be >= 0");
        }
        return ol1.m8078h(i3, i3, 0, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: b */
    public final eg4 m12933b(int i) {
        tf1 tf1VarM5065c = this.f43296e.m5065c(i);
        int i2 = tf1VarM5065c.f33880j;
        List list = (List) tf1VarM5065c.f33881k;
        int size = list.size();
        int i3 = 0;
        int i4 = (size == 0 || i2 + size == this.f43293b) ? 0 : this.f43294c;
        dg4[] dg4VarArr = new dg4[size];
        int i5 = 0;
        while (i3 < size) {
            int i6 = (int) ((pd3) list.get(i3)).f27136a;
            int i7 = i4;
            dg4 dg4VarM12634G1 = this.f43295d.m12634G1(m12932a(i5, i6), i2 + i3, i5, i6, i7);
            i5 += i6;
            dg4VarArr[i3] = dg4VarM12634G1;
            i3++;
            i4 = i7;
        }
        return new eg4(i, dg4VarArr, this.f43297f, list, i4);
    }
}
