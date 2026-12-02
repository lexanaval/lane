package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mx8 {

    /* JADX INFO: renamed from: a */
    public final boolean f22964a;

    /* JADX INFO: renamed from: b */
    public final k04 f22965b;

    /* JADX INFO: renamed from: c */
    public int f22966c;

    /* JADX INFO: renamed from: d */
    public int f22967d;

    public mx8(mx8 mx8Var, boolean z) {
        k04 k04Var;
        k04 k04Var2;
        this.f22964a = z;
        if (mx8Var == null || (k04Var2 = mx8Var.f22965b) == null) {
            k04Var = new k04(null);
        } else {
            k04Var2.m5915b();
            k04Var = new k04(k04Var2);
        }
        this.f22965b = k04Var;
        if (mx8Var != null) {
            this.f22966c = mx8Var.f22966c;
            this.f22967d = mx8Var.f22967d;
        } else {
            this.f22966c = 0;
            this.f22967d = 1000;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d3  */
    /* JADX INFO: renamed from: a */
    public final void m7359a(int i) {
        int iM11367b0;
        int i2;
        if (i == 0) {
            return;
        }
        int i3 = this.f22967d;
        int i4 = i3 + i;
        k04 k04Var = this.f22965b;
        be5 be5VarM5928o = k04Var.m5928o();
        int i5 = k04Var.f17109e;
        int i6 = k04Var.f17108d;
        if (i6 != i5 && k04Var.m5922i(i6) >= i3 && k04Var.m5923j(k04Var.f17108d) <= i4) {
            int iM5924k = k04Var.f17108d;
            loop0: while (true) {
                char c = 0;
                while (true) {
                    if (iM5924k == i5) {
                        break loop0;
                    }
                    if (c == 0) {
                        if (k04Var.m5921h(iM5924k) != i5 && k04Var.m5922i(k04Var.m5921h(iM5924k)) >= i3) {
                            iM5924k = k04Var.m5921h(iM5924k);
                            break;
                        }
                        c = 1;
                    } else if (c == 1) {
                        if (k04Var.m5926m(iM5924k) <= i4 && k04Var.m5920g(iM5924k) >= i3) {
                            be5VarM5928o.m1122a(iM5924k);
                        }
                        if (k04Var.m5925l(iM5924k) != i5 && k04Var.m5922i(k04Var.m5925l(iM5924k)) >= i3 && k04Var.m5923j(k04Var.m5925l(iM5924k)) <= i4) {
                            iM5924k = k04Var.m5925l(iM5924k);
                            break;
                        }
                        c = 2;
                    } else if (c == 2) {
                        if (k04Var.m5924k(iM5924k) != i5) {
                            c = iM5924k == k04Var.m5921h(k04Var.m5924k(iM5924k)) ? (char) 1 : (char) 2;
                        }
                        iM5924k = k04Var.m5924k(iM5924k);
                    }
                }
            }
        }
        int i7 = be5VarM5928o.f2555b;
        int i8 = i3;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            int iM1124c = be5VarM5928o.m1124c(i9);
            long jM5927n = k04Var.m5927n(iM1124c);
            int iM11367b1 = C0823w5.m11367b0(jM5927n);
            int i11 = this.f22967d;
            if (iM11367b1 == i11) {
                iM11367b0 = i4;
            } else {
                int iM11367b2 = C0823w5.m11367b0(jM5927n);
                if (i11 > iM11367b2 || iM11367b2 > i4) {
                    iM11367b0 = C0823w5.m11367b0(jM5927n);
                } else if (C0823w5.m11363Z(jM5927n)) {
                    iM11367b0 = this.f22966c;
                } else {
                    iM11367b0 = i4;
                }
            }
            int i12 = i9;
            int i13 = (int) (jM5927n & 2147483647L);
            int i14 = this.f22967d;
            if (i13 == i14) {
                i13 = i4;
            } else if (i14 <= i13 && i13 <= i4) {
                if (C0823w5.m11365a0(jM5927n)) {
                    i13 = i4;
                } else {
                    i13 = this.f22966c;
                }
            }
            long jM11340C = (iM11367b0 >= i13 || (iM11367b0 == this.f22966c && i13 == i4)) ? C0823w5.m11340C(iM11367b0, iM11367b0, false, false) : C0823w5.m11340C(iM11367b0, i13, C0823w5.m11363Z(jM5927n), C0823w5.m11365a0(jM5927n));
            int iM5926m = k04Var.m5926m(iM1124c);
            k04Var.f17106b.m4054f(iM1124c + 2, jM11340C);
            k04Var.m5938y(iM1124c);
            int iM11367b3 = C0823w5.m11367b0(jM11340C);
            if (iM11367b3 >= ((int) (jM11340C & 2147483647L))) {
                k04Var.m5917d(iM1124c);
                k04Var.m5918e(iM1124c);
            } else {
                if (iM11367b3 < i8 || iM11367b3 > i4 || (iM11367b3 != iM5926m && iM5926m < i3)) {
                    k04Var.m5917d(iM1124c);
                    i2 = i12;
                    be5VarM5928o.m1127f(i10, be5VarM5928o.m1124c(i2));
                    i10++;
                } else {
                    i8 = iM11367b3;
                }
                i9 = i2 + 1;
            }
            i2 = i12;
            i9 = i2 + 1;
        }
        for (int i15 = 0; i15 < i10; i15++) {
            int iM1124c2 = be5VarM5928o.m1124c(i15);
            k04Var.m5932s(iM1124c2, 0);
            k04Var.m5934u(iM1124c2, k04Var.m5927n(iM1124c2));
            k04Var.m5933t(iM1124c2, i5);
            k04Var.m5936w(iM1124c2, i5);
            k04Var.m5914a(iM1124c2);
        }
        be5VarM5928o.f2555b = 0;
        k04Var.m5916c();
        this.f22967d += i;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d6  */
    /* JADX INFO: renamed from: b */
    public final void m7360b(int i) {
        int iM11367b0;
        int i2;
        if (i == 0) {
            return;
        }
        int i3 = this.f22966c;
        int i4 = i3 - i;
        k04 k04Var = this.f22965b;
        be5 be5VarM5928o = k04Var.m5928o();
        int i5 = k04Var.f17109e;
        int i6 = k04Var.f17108d;
        if (i6 != i5 && k04Var.m5922i(i6) >= i4 && k04Var.m5923j(k04Var.f17108d) <= i3) {
            int iM5924k = k04Var.f17108d;
            loop0: while (true) {
                char c = 0;
                while (true) {
                    if (iM5924k == i5) {
                        break loop0;
                    }
                    if (c == 0) {
                        if (k04Var.m5921h(iM5924k) != i5 && k04Var.m5922i(k04Var.m5921h(iM5924k)) >= i4) {
                            iM5924k = k04Var.m5921h(iM5924k);
                            break;
                        }
                        c = 1;
                    } else if (c == 1) {
                        if (k04Var.m5926m(iM5924k) <= i3 && k04Var.m5920g(iM5924k) >= i4) {
                            be5VarM5928o.m1122a(iM5924k);
                        }
                        if (k04Var.m5925l(iM5924k) != i5 && k04Var.m5922i(k04Var.m5925l(iM5924k)) >= i4 && k04Var.m5923j(k04Var.m5925l(iM5924k)) <= i3) {
                            iM5924k = k04Var.m5925l(iM5924k);
                            break;
                        }
                        c = 2;
                    } else if (c == 2) {
                        if (k04Var.m5924k(iM5924k) != i5) {
                            c = iM5924k == k04Var.m5921h(k04Var.m5924k(iM5924k)) ? (char) 1 : (char) 2;
                        }
                        iM5924k = k04Var.m5924k(iM5924k);
                    }
                }
            }
        }
        int i7 = be5VarM5928o.f2555b;
        int i8 = i4;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            int iM1124c = be5VarM5928o.m1124c(i9);
            long jM5927n = k04Var.m5927n(iM1124c);
            int iM11367b1 = C0823w5.m11367b0(jM5927n);
            int i11 = this.f22966c;
            if (iM11367b1 == i11) {
                iM11367b0 = i4;
            } else {
                int iM11367b2 = C0823w5.m11367b0(jM5927n);
                if (i4 > iM11367b2 || iM11367b2 >= i11) {
                    iM11367b0 = C0823w5.m11367b0(jM5927n);
                } else if (C0823w5.m11363Z(jM5927n)) {
                    iM11367b0 = i4;
                } else {
                    iM11367b0 = this.f22967d;
                }
            }
            int i12 = i9;
            int i13 = (int) (jM5927n & 2147483647L);
            int i14 = this.f22966c;
            if (i13 == i14) {
                i13 = i4;
            } else if (i4 <= i13 && i13 < i14) {
                if (C0823w5.m11365a0(jM5927n)) {
                    i13 = this.f22967d;
                } else {
                    i13 = i4;
                }
            }
            long jM11340C = (iM11367b0 >= i13 || (iM11367b0 == i4 && i13 == this.f22967d)) ? C0823w5.m11340C(iM11367b0, iM11367b0, false, false) : C0823w5.m11340C(iM11367b0, i13, C0823w5.m11363Z(jM5927n), C0823w5.m11365a0(jM5927n));
            int iM5926m = k04Var.m5926m(iM1124c);
            k04Var.f17106b.m4054f(iM1124c + 2, jM11340C);
            k04Var.m5938y(iM1124c);
            int iM11367b3 = C0823w5.m11367b0(jM11340C);
            if (iM11367b3 >= ((int) (jM11340C & 2147483647L))) {
                k04Var.m5917d(iM1124c);
                k04Var.m5918e(iM1124c);
            } else {
                if (iM11367b3 < i8 || iM11367b3 > i3 || (iM11367b3 != iM5926m && iM5926m < i4)) {
                    k04Var.m5917d(iM1124c);
                    i2 = i12;
                    be5VarM5928o.m1127f(i10, be5VarM5928o.m1124c(i2));
                    i10++;
                } else {
                    i8 = iM11367b3;
                }
                i9 = i2 + 1;
            }
            i2 = i12;
            i9 = i2 + 1;
        }
        for (int i15 = 0; i15 < i10; i15++) {
            int iM1124c2 = be5VarM5928o.m1124c(i15);
            k04Var.m5932s(iM1124c2, 0);
            k04Var.m5934u(iM1124c2, k04Var.m5927n(iM1124c2));
            k04Var.m5933t(iM1124c2, i5);
            k04Var.m5936w(iM1124c2, i5);
            k04Var.m5914a(iM1124c2);
        }
        be5VarM5928o.f2555b = 0;
        k04Var.m5916c();
        this.f22966c -= i;
    }

    /* JADX INFO: renamed from: c */
    public final int m7361c() {
        return this.f22967d - this.f22966c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mx8)) {
            return false;
        }
        mx8 mx8Var = (mx8) obj;
        if (this.f22966c == mx8Var.f22966c && this.f22967d == mx8Var.f22967d) {
            return z14.m12812k(this.f22965b, mx8Var.f22965b);
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f22965b.hashCode() * 31) + this.f22966c) * 31) + this.f22967d;
    }

    public /* synthetic */ mx8(mx8 mx8Var, int i) {
        this((i & 1) != 0 ? null : mx8Var, true);
    }
}
