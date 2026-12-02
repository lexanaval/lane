package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k04 {

    /* JADX INFO: renamed from: a */
    public final pe5 f17105a;

    /* JADX INFO: renamed from: b */
    public final ge5 f17106b;

    /* JADX INFO: renamed from: c */
    public int f17107c;

    /* JADX INFO: renamed from: d */
    public int f17108d;

    /* JADX INFO: renamed from: e */
    public final int f17109e;

    /* JADX INFO: renamed from: f */
    public boolean f17110f;

    /* JADX INFO: renamed from: g */
    public be5 f17111g;

    public k04(k04 k04Var) {
        if (k04Var != null) {
            pe5 pe5Var = new pe5(k04Var.f17105a.f27194b);
            pe5Var.m8394b(k04Var.f17105a);
            this.f17105a = pe5Var;
            ge5 ge5Var = new ge5(k04Var.f17106b.f10967b);
            ge5Var.m4050b(ge5Var.f10967b, k04Var.f17106b);
            this.f17106b = ge5Var;
            this.f17109e = k04Var.f17109e;
            this.f17108d = k04Var.f17108d;
            this.f17107c = k04Var.f17107c;
            this.f17110f = k04Var.f17110f;
            return;
        }
        pe5 pe5Var2 = new pe5();
        this.f17105a = pe5Var2;
        ge5 ge5Var2 = new ge5();
        this.f17106b = ge5Var2;
        long jM11340C = C0823w5.m11340C(Integer.MAX_VALUE, Integer.MIN_VALUE, false, false);
        int i = ge5Var2.f10967b;
        ge5Var2.m4049a(C0823w5.m11340C(0, 0, false, false));
        ge5Var2.m4049a(0L);
        ge5Var2.m4049a(jM11340C);
        ge5Var2.m4049a(jM11340C);
        pe5Var2.m8393a(null);
        this.f17109e = i;
        this.f17108d = i;
        this.f17107c = 0;
        this.f17110f = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m5914a(int i) {
        int iM5921h = this.f17108d;
        int i2 = this.f17109e;
        int i3 = i2;
        while (iM5921h != i2) {
            i3 = iM5921h;
            iM5921h = m5926m(i) <= m5926m(iM5921h) ? m5921h(iM5921h) : m5925l(iM5921h);
        }
        m5935v(i, i3);
        if (i3 == i2) {
            this.f17108d = i;
        } else if (m5926m(i) <= m5926m(i3)) {
            m5933t(i3, i);
        } else {
            m5936w(i3, i);
        }
        m5938y(i3);
        while (i != this.f17108d && m5919f(m5924k(i)) == 0) {
            int iM5924k = m5924k(m5924k(i));
            if (m5924k(i) == m5921h(iM5924k)) {
                int iM5925l = m5925l(iM5924k);
                if (m5919f(iM5925l) == 0) {
                    m5932s(iM5925l, 1);
                    m5932s(m5924k(i), 1);
                    m5932s(iM5924k, 0);
                    i = iM5924k;
                } else {
                    if (i == m5925l(m5924k(i))) {
                        i = m5924k(i);
                        m5930q(i);
                    }
                    m5932s(m5924k(i), 1);
                    m5932s(iM5924k, 0);
                    m5931r(iM5924k);
                }
            } else {
                int iM5921h2 = m5921h(iM5924k);
                if (m5919f(iM5921h2) == 0) {
                    m5932s(iM5921h2, 1);
                    m5932s(m5924k(i), 1);
                    m5932s(iM5924k, 0);
                    i = iM5924k;
                } else {
                    if (i == m5921h(m5924k(i))) {
                        i = m5924k(i);
                        m5931r(i);
                    }
                    m5932s(m5924k(i), 1);
                    m5932s(iM5924k, 0);
                    m5930q(iM5924k);
                }
            }
        }
        m5932s(this.f17108d, 1);
    }

    /* JADX INFO: renamed from: b */
    public final void m5915b() {
        ge5 ge5Var;
        if (this.f17107c == 0) {
            return;
        }
        be5 be5VarM5928o = m5928o();
        be5VarM5928o.m1123b(m5929p());
        int iM5929p = m5929p();
        int i = 0;
        int i2 = 0;
        while (true) {
            ge5Var = this.f17106b;
            if (i >= iM5929p) {
                break;
            }
            if (C0823w5.m11365a0(ge5Var.m4052d(i << 2))) {
                i2++;
            }
            be5VarM5928o.m1122a((i - i2) << 2);
            i++;
        }
        this.f17108d = be5VarM5928o.m1124c(this.f17108d / 4);
        int i3 = 4;
        int i4 = 4;
        while (true) {
            int i5 = ge5Var.f10967b;
            pe5 pe5Var = this.f17105a;
            if (i3 >= i5) {
                ge5Var.m4053e(i4, i5);
                int i6 = pe5Var.f27194b;
                pe5Var.m8405m(i6 - this.f17107c, i6);
                this.f17107c = 0;
                be5VarM5928o.f2555b = 0;
                return;
            }
            long jM4052d = ge5Var.m4052d(i3);
            if (C0823w5.m11365a0(jM4052d)) {
                i3 += 4;
            } else {
                long j = 2147483647L & jM4052d;
                if (i4 != i3) {
                    ge5Var.m4054f(i4, (jM4052d & (-2147483648L)) | ((long) be5VarM5928o.m1124c(((int) j) / 4)));
                    long jM4052d2 = ge5Var.m4052d(i3 + 1);
                    ge5Var.m4054f(i4 + 1, (((long) be5VarM5928o.m1124c(((int) (jM4052d2 >> 32)) / 4)) << 32) | (((long) be5VarM5928o.m1124c(((int) (jM4052d2 & 4294967295L)) / 4)) & 4294967295L));
                    ge5Var.m4054f(i4 + 2, ge5Var.m4052d(i3 + 2));
                    ge5Var.m4054f(i4 + 3, ge5Var.m4052d(i3 + 3));
                    pe5Var.m8407o(i4 / 4, pe5Var.m8399g(i3 / 4));
                } else {
                    ge5Var.m4054f(i4, (jM4052d & (-2147483648L)) | ((long) be5VarM5928o.m1124c(((int) j) / 4)));
                    long jM4052d3 = ge5Var.m4052d(i3 + 1);
                    ge5Var.m4054f(i4 + 1, (((long) be5VarM5928o.m1124c(((int) (jM4052d3 >> 32)) / 4)) << 32) | (((long) be5VarM5928o.m1124c(((int) (jM4052d3 & 4294967295L)) / 4)) & 4294967295L));
                }
                i3 += 4;
                i4 += 4;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5916c() {
        if (m5929p() <= 64 || this.f17107c < m5929p() / 2) {
            return;
        }
        m5915b();
    }

    /* JADX INFO: renamed from: d */
    public final void m5917d(int i) {
        int iM5924k;
        int iM5921h;
        int iM5924k2;
        int iM5919f = m5919f(i);
        int iM5921h2 = m5921h(i);
        int i2 = this.f17109e;
        if (iM5921h2 == i2) {
            iM5921h = m5925l(i);
            iM5924k = m5924k(i);
            m5937x(i, m5925l(i));
            m5938y(iM5924k);
            m5938y(i2);
        } else if (m5925l(i) == i2) {
            iM5921h = m5921h(i);
            iM5924k = m5924k(i);
            m5937x(i, m5921h(i));
            m5938y(iM5924k);
            m5938y(i2);
        } else {
            int iM5925l = m5925l(i);
            while (m5921h(iM5925l) != i2) {
                iM5925l = m5921h(iM5925l);
            }
            int iM5919f2 = m5919f(iM5925l);
            int iM5925l2 = m5925l(iM5925l);
            if (m5924k(iM5925l) == i) {
                iM5924k = iM5925l;
            } else {
                iM5924k = m5924k(iM5925l);
                m5937x(iM5925l, m5925l(iM5925l));
                m5936w(iM5925l, m5925l(i));
                m5935v(m5925l(iM5925l), iM5925l);
            }
            m5933t(iM5925l, m5921h(i));
            m5935v(m5921h(iM5925l), iM5925l);
            m5932s(iM5925l, m5919f(i));
            m5934u(iM5925l, this.f17106b.m4052d(i + 3));
            m5937x(i, iM5925l);
            m5938y(iM5924k);
            m5938y(iM5925l);
            iM5919f = iM5919f2;
            iM5921h = iM5925l2;
        }
        if (iM5919f == 1) {
            while (iM5921h != this.f17108d && m5919f(iM5921h) == 1) {
                if (iM5921h == m5921h(iM5924k)) {
                    int iM5925l3 = m5925l(iM5924k);
                    if (m5919f(iM5925l3) == 0) {
                        m5932s(iM5925l3, 1);
                        m5932s(iM5924k, 0);
                        m5930q(iM5924k);
                        iM5925l3 = m5925l(iM5924k);
                    }
                    if (m5919f(m5921h(iM5925l3)) == 1 && m5919f(m5925l(iM5925l3)) == 1) {
                        m5932s(iM5925l3, 0);
                        iM5924k2 = m5924k(iM5924k);
                        iM5921h = iM5924k;
                        iM5924k = iM5924k2;
                    } else {
                        if (m5919f(m5925l(iM5925l3)) == 1) {
                            m5932s(m5921h(iM5925l3), 1);
                            m5932s(iM5925l3, 0);
                            m5931r(iM5925l3);
                            iM5925l3 = m5925l(iM5924k);
                        }
                        m5932s(iM5925l3, m5919f(iM5924k));
                        m5932s(iM5924k, 1);
                        m5932s(m5925l(iM5925l3), 1);
                        m5930q(iM5924k);
                        iM5921h = this.f17108d;
                    }
                } else {
                    int iM5921h3 = m5921h(iM5924k);
                    if (m5919f(iM5921h3) == 0) {
                        m5932s(iM5921h3, 1);
                        m5932s(iM5924k, 0);
                        m5931r(iM5924k);
                        iM5921h3 = m5921h(iM5924k);
                    }
                    if (m5919f(m5925l(iM5921h3)) == 1 && m5919f(m5921h(iM5921h3)) == 1) {
                        m5932s(iM5921h3, 0);
                        iM5924k2 = m5924k(iM5924k);
                        iM5921h = iM5924k;
                        iM5924k = iM5924k2;
                    } else {
                        if (m5919f(m5921h(iM5921h3)) == 1) {
                            m5932s(m5925l(iM5921h3), 1);
                            m5932s(iM5921h3, 0);
                            m5930q(iM5921h3);
                            iM5921h3 = m5921h(iM5924k);
                        }
                        m5932s(iM5921h3, m5919f(iM5924k));
                        m5932s(iM5924k, 1);
                        m5932s(m5921h(iM5921h3), 1);
                        m5931r(iM5924k);
                        iM5921h = this.f17108d;
                    }
                }
            }
            m5932s(iM5921h, 1);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5918e(int i) {
        ge5 ge5Var = this.f17106b;
        ge5Var.m4054f(i, ge5Var.m4052d(i) | 2147483648L);
        this.f17107c++;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k04)) {
            return false;
        }
        int i = this.f17108d + 3;
        ge5 ge5Var = this.f17106b;
        long jM4052d = ge5Var.m4052d(i);
        k04 k04Var = (k04) obj;
        ge5 ge5Var2 = k04Var.f17106b;
        if (jM4052d != ge5Var2.m4052d(k04Var.f17108d + 3) || m5929p() - this.f17107c != k04Var.m5929p() - k04Var.f17107c) {
            return false;
        }
        int i2 = 4;
        int i3 = 4;
        while (i2 < ge5Var.f10967b && i3 < ge5Var2.f10967b) {
            if (C0823w5.m11365a0(ge5Var.m4052d(i2))) {
                i2 += 4;
            } else {
                if (!C0823w5.m11365a0(ge5Var2.m4052d(i3))) {
                    if (ge5Var.m4052d(i2 + 2) != ge5Var2.m4052d(i3 + 2)) {
                        return false;
                    }
                    if (!z14.m12812k(this.f17105a.m8399g(i2 / 4), k04Var.f17105a.m8399g(i3 / 4))) {
                        return false;
                    }
                    i2 += 4;
                }
                i3 += 4;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final int m5919f(int i) {
        return !C0823w5.m11363Z(this.f17106b.m4052d(i)) ? 1 : 0;
    }

    /* JADX INFO: renamed from: g */
    public final int m5920g(int i) {
        return (int) (m5927n(i) & 2147483647L);
    }

    /* JADX INFO: renamed from: h */
    public final int m5921h(int i) {
        return (int) (this.f17106b.m4052d(i + 1) >> 32);
    }

    public final int hashCode() {
        int i = 4;
        int iHashCode = 0;
        while (true) {
            ge5 ge5Var = this.f17106b;
            if (i >= ge5Var.f10967b) {
                return iHashCode;
            }
            if (!C0823w5.m11365a0(ge5Var.m4052d(i))) {
                int iM5920g = (m5920g(i) + ((m5926m(i) + (iHashCode * 31)) * 31)) * 31;
                Object objM8399g = this.f17105a.m8399g(i / 4);
                iHashCode = iM5920g + (objM8399g != null ? objM8399g.hashCode() : 0);
            }
            i += 4;
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m5922i(int i) {
        return (int) (this.f17106b.m4052d(i + 3) & 2147483647L);
    }

    /* JADX INFO: renamed from: j */
    public final int m5923j(int i) {
        return C0823w5.m11367b0(this.f17106b.m4052d(i + 3));
    }

    /* JADX INFO: renamed from: k */
    public final int m5924k(int i) {
        return (int) (this.f17106b.m4052d(i) & 2147483647L);
    }

    /* JADX INFO: renamed from: l */
    public final int m5925l(int i) {
        return (int) (this.f17106b.m4052d(i + 1) & 4294967295L);
    }

    /* JADX INFO: renamed from: m */
    public final int m5926m(int i) {
        return C0823w5.m11367b0(m5927n(i));
    }

    /* JADX INFO: renamed from: n */
    public final long m5927n(int i) {
        return this.f17106b.m4052d(i + 2);
    }

    /* JADX INFO: renamed from: o */
    public final be5 m5928o() {
        be5 be5Var = this.f17111g;
        if (be5Var != null) {
            return be5Var;
        }
        be5 be5Var2 = new be5();
        this.f17111g = be5Var2;
        return be5Var2;
    }

    /* JADX INFO: renamed from: p */
    public final int m5929p() {
        return this.f17106b.f10967b / 4;
    }

    /* JADX INFO: renamed from: q */
    public final void m5930q(int i) {
        int iM5925l = m5925l(i);
        m5936w(i, m5921h(iM5925l));
        int iM5921h = m5921h(iM5925l);
        int i2 = this.f17109e;
        if (iM5921h != i2) {
            m5935v(m5921h(iM5925l), i);
        }
        m5935v(iM5925l, m5924k(i));
        if (m5924k(i) == i2) {
            this.f17108d = iM5925l;
        } else if (m5921h(m5924k(i)) == i) {
            m5933t(m5924k(i), iM5925l);
        } else {
            m5936w(m5924k(i), iM5925l);
        }
        m5933t(iM5925l, i);
        m5935v(i, iM5925l);
        m5938y(i);
        m5938y(m5924k(i));
    }

    /* JADX INFO: renamed from: r */
    public final void m5931r(int i) {
        int iM5921h = m5921h(i);
        m5933t(i, m5925l(iM5921h));
        int iM5925l = m5925l(iM5921h);
        int i2 = this.f17109e;
        if (iM5925l != i2) {
            m5935v(m5925l(iM5921h), i);
        }
        m5935v(iM5921h, m5924k(i));
        if (m5924k(i) == i2) {
            this.f17108d = iM5921h;
        } else if (m5925l(m5924k(i)) == i) {
            m5936w(m5924k(i), iM5921h);
        } else {
            m5933t(m5924k(i), iM5921h);
        }
        m5936w(iM5921h, i);
        m5935v(i, iM5921h);
        m5938y(i);
        m5938y(m5924k(i));
    }

    /* JADX INFO: renamed from: s */
    public final void m5932s(int i, int i2) {
        ge5 ge5Var = this.f17106b;
        long jM4052d = ge5Var.m4052d(i);
        ge5Var.m4054f(i, i2 == 0 ? jM4052d | Long.MIN_VALUE : jM4052d & Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: t */
    public final void m5933t(int i, int i2) {
        int i3 = i + 1;
        ge5 ge5Var = this.f17106b;
        ge5Var.m4054f(i3, (((long) i2) << 32) | (((long) ((int) (ge5Var.m4052d(i3) & 4294967295L))) & 4294967295L));
    }

    /* JADX INFO: renamed from: u */
    public final void m5934u(int i, long j) {
        this.f17106b.m4054f(i + 3, j);
    }

    /* JADX INFO: renamed from: v */
    public final void m5935v(int i, int i2) {
        ge5 ge5Var = this.f17106b;
        ge5Var.m4054f(i, (ge5Var.m4052d(i) & (-2147483648L)) | ((long) i2));
    }

    /* JADX INFO: renamed from: w */
    public final void m5936w(int i, int i2) {
        int i3 = i + 1;
        ge5 ge5Var = this.f17106b;
        ge5Var.m4054f(i3, (((long) ((int) (ge5Var.m4052d(i3) >> 32))) << 32) | (((long) i2) & 4294967295L));
    }

    /* JADX INFO: renamed from: x */
    public final void m5937x(int i, int i2) {
        if (i == i2) {
            return;
        }
        int iM5924k = m5924k(i);
        int i3 = this.f17109e;
        if (iM5924k == i3) {
            this.f17108d = i2;
        } else if (i == m5921h(m5924k(i))) {
            m5933t(m5924k(i), i2);
        } else {
            m5936w(m5924k(i), i2);
        }
        if (i2 == i3) {
            return;
        }
        m5935v(i2, m5924k(i));
    }

    /* JADX INFO: renamed from: y */
    public final void m5938y(int i) {
        while (i != this.f17109e) {
            long jM4052d = this.f17106b.m4052d(i + 3);
            int iMin = Math.min(m5926m(i), Math.min(m5923j(m5921h(i)), m5923j(m5925l(i))));
            int iMax = Math.max(m5920g(i), Math.max(m5922i(m5921h(i)), m5922i(m5925l(i))));
            if (C0823w5.m11367b0(jM4052d) == iMin && ((int) (jM4052d & 2147483647L)) == iMax) {
                return;
            }
            m5934u(i, C0823w5.m11340C(iMin, iMax, false, false));
            i = m5924k(i);
        }
    }
}
