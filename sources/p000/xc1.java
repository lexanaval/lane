package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xc1 implements s15, yt7 {

    /* JADX INFO: renamed from: a */
    public final b00 f40087a;

    /* JADX INFO: renamed from: b */
    public final kx0 f40088b;

    public xc1(b00 b00Var, kx0 kx0Var) {
        this.f40087a = b00Var;
        this.f40088b = kx0Var;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: a */
    public final int mo1675a(t14 t14Var, List list, int i) {
        int iMo849H0 = t14Var.mo849H0(this.f40087a.mo734a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iMo849H0, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            o15 o15Var = (o15) list.get(i2);
            float fM12283r = xo4.m12283r(xo4.m12281p(o15Var));
            if (fM12283r == 0.0f) {
                int iMin2 = Math.min(o15Var.mo27a(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, o15Var.mo29q(iMin2));
            } else if (fM12283r > 0.0f) {
                f += fM12283r;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            o15 o15Var2 = (o15) list.get(i3);
            float fM12283r2 = xo4.m12283r(xo4.m12281p(o15Var2));
            if (fM12283r2 > 0.0f) {
                iMax = Math.max(iMax, o15Var2.mo29q(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM12283r2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p000.yt7
    /* JADX INFO: renamed from: b */
    public final void mo2146b(int i, int[] iArr, int[] iArr2, u15 u15Var) {
        this.f40087a.mo735o(u15Var, i, iArr, iArr2);
    }

    @Override // p000.yt7
    /* JADX INFO: renamed from: c */
    public final long mo2147c(int i, int i2, int i3, boolean z) {
        return !z ? ol1.m8071a(0, i3, i, i2) : e65.m2770A(0, i3, i, i2);
    }

    @Override // p000.yt7
    /* JADX INFO: renamed from: d */
    public final t15 mo2148d(l36[] l36VarArr, u15 u15Var, int i, int[] iArr, int i2, int i3, int[] iArr2, int i4, int i5, int i6) {
        return u15Var.mo7507T(i3, i2, xn2.f40641i, new rz0(l36VarArr, this, i3, i, u15Var, iArr));
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        return cp4.m2002I(this, nl1.m7604i(j), nl1.m7605j(j), nl1.m7602g(j), nl1.m7603h(j), u15Var.mo849H0(this.f40087a.mo734a()), u15Var, list, new l36[list.size()], 0, list.size(), null, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc1)) {
            return false;
        }
        xc1 xc1Var = (xc1) obj;
        return z14.m12812k(this.f40087a, xc1Var.f40087a) && this.f40088b.equals(xc1Var.f40088b);
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: f */
    public final int mo1676f(t14 t14Var, List list, int i) {
        int iMo849H0 = t14Var.mo849H0(this.f40087a.mo734a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iMo849H0, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            o15 o15Var = (o15) list.get(i2);
            float fM12283r = xo4.m12283r(xo4.m12281p(o15Var));
            if (fM12283r == 0.0f) {
                int iMin2 = Math.min(o15Var.mo27a(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, o15Var.mo28l(iMin2));
            } else if (fM12283r > 0.0f) {
                f += fM12283r;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            o15 o15Var2 = (o15) list.get(i3);
            float fM12283r2 = xo4.m12283r(xo4.m12281p(o15Var2));
            if (fM12283r2 > 0.0f) {
                iMax = Math.max(iMax, o15Var2.mo28l(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM12283r2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: g */
    public final int mo1677g(t14 t14Var, List list, int i) {
        int iMo849H0 = t14Var.mo849H0(this.f40087a.mo734a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            o15 o15Var = (o15) list.get(i3);
            float fM12283r = xo4.m12283r(xo4.m12281p(o15Var));
            int iMo27a = o15Var.mo27a(i);
            if (fM12283r == 0.0f) {
                i2 += iMo27a;
            } else if (fM12283r > 0.0f) {
                f += fM12283r;
                iMax = Math.max(iMax, Math.round(iMo27a / fM12283r));
            }
        }
        return ((list.size() - 1) * iMo849H0) + Math.round(iMax * f) + i2;
    }

    @Override // p000.yt7
    /* JADX INFO: renamed from: h */
    public final int mo2149h(l36 l36Var) {
        return l36Var.f19043i;
    }

    public final int hashCode() {
        return Float.hashCode(this.f40088b.f18681a) + (this.f40087a.hashCode() * 31);
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: i */
    public final int mo1678i(t14 t14Var, List list, int i) {
        int iMo849H0 = t14Var.mo849H0(this.f40087a.mo734a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            o15 o15Var = (o15) list.get(i3);
            float fM12283r = xo4.m12283r(xo4.m12281p(o15Var));
            int iMo26S = o15Var.mo26S(i);
            if (fM12283r == 0.0f) {
                i2 += iMo26S;
            } else if (fM12283r > 0.0f) {
                f += fM12283r;
                iMax = Math.max(iMax, Math.round(iMo26S / fM12283r));
            }
        }
        return ((list.size() - 1) * iMo849H0) + Math.round(iMax * f) + i2;
    }

    @Override // p000.yt7
    /* JADX INFO: renamed from: j */
    public final int mo2150j(l36 l36Var) {
        return l36Var.f19044j;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f40087a + ", horizontalAlignment=" + this.f40088b + ")";
    }
}
