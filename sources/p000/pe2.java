package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pe2 implements qu6 {

    /* JADX INFO: renamed from: i */
    public final long f27172i;

    /* JADX INFO: renamed from: j */
    public final e42 f27173j;

    /* JADX INFO: renamed from: k */
    public final int f27174k;

    /* JADX INFO: renamed from: l */
    public final int f27175l;

    /* JADX INFO: renamed from: m */
    public final C0347jc f27176m;

    /* JADX INFO: renamed from: n */
    public final C0093cg f27177n;

    /* JADX INFO: renamed from: o */
    public final C0093cg f27178o;

    /* JADX INFO: renamed from: p */
    public final am9 f27179p;

    /* JADX INFO: renamed from: q */
    public final am9 f27180q;

    /* JADX INFO: renamed from: r */
    public final C0132dg f27181r;

    /* JADX INFO: renamed from: s */
    public final C0132dg f27182s;

    /* JADX INFO: renamed from: t */
    public final C0132dg f27183t;

    /* JADX INFO: renamed from: u */
    public final bm9 f27184u;

    /* JADX INFO: renamed from: v */
    public final bm9 f27185v;

    public pe2(long j, e42 e42Var, C0347jc c0347jc) {
        float f = e95.f7360a;
        int iMo849H0 = e42Var.mo849H0(48.0f);
        this.f27172i = j;
        this.f27173j = e42Var;
        this.f27174k = iMo849H0;
        this.f27175l = 0;
        this.f27176m = c0347jc;
        int iMo849H1 = e42Var.mo849H0(ib2.m4924a(j));
        kx0 kx0Var = fv7.f10117v;
        this.f27177n = new C0093cg(kx0Var, kx0Var, iMo849H1);
        kx0 kx0Var2 = fv7.f10119x;
        this.f27178o = new C0093cg(kx0Var2, kx0Var2, iMo849H1);
        this.f27179p = new am9(ld0.f19568c, 0);
        this.f27180q = new am9(ld0.f19569d, 0);
        int iMo849H2 = e42Var.mo849H0(ib2.m4925b(j));
        lx0 lx0Var = fv7.f10114s;
        lx0 lx0Var2 = fv7.f10116u;
        this.f27181r = new C0132dg(lx0Var, lx0Var2, iMo849H2);
        this.f27182s = new C0132dg(lx0Var2, lx0Var, iMo849H2);
        this.f27183t = new C0132dg(fv7.f10115t, lx0Var, iMo849H2);
        this.f27184u = new bm9(lx0Var, iMo849H0);
        this.f27185v = new bm9(lx0Var2, iMo849H0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pe2) {
            pe2 pe2Var = (pe2) obj;
            return this.f27172i == pe2Var.f27172i && z14.m12812k(this.f27173j, pe2Var.f27173j) && this.f27174k == pe2Var.f27174k && this.f27175l == pe2Var.f27175l && this.f27176m == pe2Var.f27176m;
        }
        return false;
    }

    public final int hashCode() {
        return this.f27176m.hashCode() + tc5.m10160c(this.f27175l, tc5.m10160c(this.f27174k, (this.f27173j.hashCode() + (Long.hashCode(this.f27172i) * 31)) * 31, 31), 31);
    }

    @Override // p000.qu6
    /* JADX INFO: renamed from: k */
    public final long mo2344k(t04 t04Var, long j, ce4 ce4Var, long j2) {
        t04 t04Var2;
        long j3;
        char c;
        int iMo419a;
        int i;
        int i2;
        int i3;
        char c2 = ' ';
        int i4 = (int) (j >> 32);
        boolean z = true;
        List listM13005E = zl5.m13005E(this.f27177n, this.f27178o, ((int) (t04Var.m9989a() >> 32)) < i4 / 2 ? this.f27179p : this.f27180q);
        int size = listM13005E.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                t04Var2 = t04Var;
                j3 = j;
                c = c2;
                iMo419a = 0;
                break;
            }
            n95 n95Var = (n95) listM13005E.get(i5);
            int i6 = (int) (j2 >> c2);
            int i7 = size;
            c = c2;
            j3 = j;
            int i8 = i5;
            t04Var2 = t04Var;
            iMo419a = n95Var.mo419a(t04Var2, j3, i6, ce4Var);
            if (i8 == listM13005E.size() - 1 || (iMo419a >= (i3 = this.f27175l) && i6 + iMo419a <= i4 - i3)) {
                break;
            }
            i5 = i8 + 1;
            size = i7;
            c2 = c;
        }
        int i9 = (int) (j3 & 4294967295L);
        List listM13005E2 = zl5.m13005E(this.f27181r, this.f27182s, this.f27183t, ((int) (t04Var2.m9989a() & 4294967295L)) < i9 / 2 ? this.f27184u : this.f27185v);
        int size2 = listM13005E2.size();
        int i10 = 0;
        while (i10 < size2) {
            boolean z2 = z;
            int i11 = (int) (j2 & 4294967295L);
            int iMo1222a = ((o95) listM13005E2.get(i10)).mo1222a(t04Var2, j3, i11);
            if (i10 == listM13005E2.size() - 1 || (iMo1222a >= (i2 = this.f27174k) && i11 + iMo1222a <= i9 - i2)) {
                i = iMo1222a;
                long j4 = (((long) iMo419a) << c) | (((long) i) & 4294967295L);
                this.f27176m.mo5o(t04Var2, hz0.m4762T(j4, j2));
                return j4;
            }
            i10++;
            z = z2;
        }
        i = 0;
        long j5 = (((long) iMo419a) << c) | (((long) i) & 4294967295L);
        this.f27176m.mo5o(t04Var2, hz0.m4762T(j5, j2));
        return j5;
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) ib2.m4926c(this.f27172i)) + ", density=" + this.f27173j + ", verticalMargin=" + this.f27174k + ", horizontalMargin=" + this.f27175l + ", onPositionCalculated=" + this.f27176m + ')';
    }
}
