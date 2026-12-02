package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y28 {

    /* JADX INFO: renamed from: a */
    public final p79 f41223a;

    /* JADX INFO: renamed from: b */
    public final sw8 f41224b;

    /* JADX INFO: renamed from: c */
    public final boolean f41225c;

    /* JADX INFO: renamed from: d */
    public final boolean f41226d;

    /* JADX INFO: renamed from: e */
    public final float f41227e;

    /* JADX INFO: renamed from: f */
    public final lm7 f41228f;

    /* JADX INFO: renamed from: g */
    public final vs8 f41229g;

    /* JADX INFO: renamed from: h */
    public final a38 f41230h;

    /* JADX INFO: renamed from: i */
    public long f41231i;

    /* JADX INFO: renamed from: j */
    public xl9 f41232j;

    /* JADX INFO: renamed from: k */
    public final String f41233k;

    public y28(p79 p79Var, sw8 sw8Var, boolean z, boolean z2, float f, lm7 lm7Var) {
        this.f41223a = p79Var;
        this.f41224b = sw8Var;
        this.f41225c = z;
        this.f41226d = z2;
        this.f41227e = f;
        this.f41228f = lm7Var;
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            vs8 vs8VarM8327d = p79Var.m8327d();
            this.f41229g = vs8VarM8327d;
            this.f41230h = (a38) p79Var.f26930e.getValue();
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            this.f41231i = vs8VarM8327d.f37528l;
            this.f41233k = vs8VarM8327d.f37527k.toString();
        } catch (Throwable th) {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12409a() {
        if (this.f41233k.length() > 0) {
            vs8 vs8Var = this.f41229g;
            boolean zM2611d = dx8.m2611d(vs8Var.f37528l);
            p79 p79Var = this.f41223a;
            if (zM2611d) {
                p79.m8323i(p79Var, "", qr4.m8900c((int) (vs8Var.f37528l >> 32), (int) (this.f41231i & 4294967295L)), !this.f41225c, this.f41226d, 4);
            } else {
                p79Var.m8326c(this.f41226d);
            }
            this.f41231i = this.f41223a.m8327d().f37528l;
            this.f41232j = xl9.f40581i;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12410b() {
        sw8 sw8Var = this.f41224b;
        if (sw8Var == null) {
            return true;
        }
        long j = this.f41231i;
        int i = dx8.f6869c;
        return sw8Var.m9957j((int) (j & 4294967295L)) == co7.f4706i;
    }

    /* JADX INFO: renamed from: c */
    public final int m12411c(sw8 sw8Var, int i) {
        long j = this.f41231i;
        int i2 = dx8.f6869c;
        int i3 = (int) (j & 4294967295L);
        lm7 lm7Var = this.f41228f;
        if (Float.isNaN(lm7Var.f20064a)) {
            lm7Var.f20064a = sw8Var.m9950c(i3).f35799a;
        }
        fd5 fd5Var = sw8Var.f32983b;
        int iM3456d = fd5Var.m3456d(i3) + i;
        if (iM3456d < 0) {
            return Integer.MIN_VALUE;
        }
        if (iM3456d >= fd5Var.f9236f) {
            return Integer.MAX_VALUE;
        }
        float fM3454b = fd5Var.m3454b(iM3456d) - 1.0f;
        float f = lm7Var.f20064a;
        if ((m12410b() && f >= sw8Var.m9955h(iM3456d)) || (!m12410b() && f <= sw8Var.m9954g(iM3456d))) {
            return fd5Var.m3455c(iM3456d, true);
        }
        return fd5Var.m3459g((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(fM3454b)) & 4294967295L));
    }

    /* JADX INFO: renamed from: d */
    public final int m12412d(int i) {
        long j = this.f41229g.f37528l;
        int i2 = dx8.f6869c;
        int i3 = (int) (j & 4294967295L);
        sw8 sw8Var = this.f41224b;
        if (sw8Var != null) {
            fd5 fd5Var = sw8Var.f32983b;
            float f = this.f41227e;
            if (!Float.isNaN(f)) {
                uj7 uj7VarM10738l = sw8Var.m9950c(i3).m10738l(0.0f, f * i);
                float f2 = uj7VarM10738l.f35800b;
                float fM3454b = fd5Var.m3454b(fd5Var.m3457e(f2));
                return Math.abs(f2 - fM3454b) > Math.abs(uj7VarM10738l.f35802d - fM3454b) ? fd5Var.m3459g(uj7VarM10738l.m10734h()) : fd5Var.m3459g(uj7VarM10738l.m10730d());
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: e */
    public final void m12413e() {
        sw8 sw8Var = this.f41224b;
        int iM12411c = sw8Var != null ? m12411c(sw8Var, 1) : Integer.MAX_VALUE;
        if (iM12411c == Integer.MAX_VALUE) {
            this.f41228f.f20064a = Float.NaN;
        }
        String str = this.f41233k;
        if (str.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (j & 4294967295L);
            int length = str.length();
            if (iM12411c > length) {
                iM12411c = length;
            }
            long jM2069e = cr4.m2069e(iM12411c, i2, this.f41223a);
            int i3 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i3 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i3, i3);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12414f() {
        if (this.f41233k.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (j & 4294967295L);
            long jM2069e = cr4.m2069e(m12412d(1), i2, this.f41223a);
            int i3 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i3 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i3, i3);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12415g() {
        this.f41228f.f20064a = Float.NaN;
        String str = this.f41233k;
        if (str.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (j & 4294967295L);
            long jM2069e = cr4.m2069e(yy4.m12759m(i2, str), i2, this.f41223a);
            int i3 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i3 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i3, i3);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12416h() {
        this.f41228f.f20064a = Float.NaN;
        String str = this.f41233k;
        if (str.length() > 0) {
            long j = this.f41231i;
            int i = (int) (4294967295L & j);
            int iM9717C = sd5.m9717C(str, dx8.m2613f(j));
            if (iM9717C == dx8.m2613f(this.f41231i) && iM9717C != str.length()) {
                iM9717C = sd5.m9717C(str, iM9717C + 1);
            }
            long jM2069e = cr4.m2069e(iM9717C, i, this.f41223a);
            int i2 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i2 != i || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i2, i2);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12417i() {
        int length;
        this.f41228f.f20064a = Float.NaN;
        String str = this.f41233k;
        if (str.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (j & 4294967295L);
            sw8 sw8Var = this.f41224b;
            if (sw8Var != null) {
                int i3 = i2;
                while (true) {
                    vs8 vs8Var = this.f41229g;
                    if (i3 < vs8Var.f37527k.length()) {
                        int length2 = str.length() - 1;
                        if (i3 <= length2) {
                            length2 = i3;
                        }
                        long jM9959l = sw8Var.m9959l(length2);
                        int i4 = dx8.f6869c;
                        int i5 = (int) (jM9959l & 4294967295L);
                        if (i5 > i3) {
                            length = i5;
                            break;
                        }
                        i3++;
                    } else {
                        length = vs8Var.f37527k.length();
                        break;
                    }
                }
            } else {
                length = str.length();
            }
            long jM2069e = cr4.m2069e(length, i2, this.f41223a);
            int i6 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i6 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i6, i6);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12418j() {
        this.f41228f.f20064a = Float.NaN;
        String str = this.f41233k;
        if (str.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (j & 4294967295L);
            long jM2069e = cr4.m2069e(yy4.m12760n(i2, str), i2, this.f41223a);
            int i3 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i3 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i3, i3);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m12419k() {
        this.f41228f.f20064a = Float.NaN;
        String str = this.f41233k;
        if (str.length() > 0) {
            long j = this.f41231i;
            int i = (int) (4294967295L & j);
            int iM9718D = sd5.m9718D(str, dx8.m2614g(j));
            if (iM9718D == dx8.m2614g(this.f41231i) && iM9718D != 0) {
                iM9718D = sd5.m9718D(str, iM9718D - 1);
            }
            long jM2069e = cr4.m2069e(iM9718D, i, this.f41223a);
            int i2 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i2 != i || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i2, i2);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m12420l() {
        this.f41228f.f20064a = Float.NaN;
        String str = this.f41233k;
        if (str.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (j & 4294967295L);
            int i3 = 0;
            sw8 sw8Var = this.f41224b;
            if (sw8Var != null) {
                for (int i4 = i2; i4 > 0; i4--) {
                    int length = str.length() - 1;
                    if (i4 <= length) {
                        length = i4;
                    }
                    long jM9959l = sw8Var.m9959l(length);
                    int i5 = dx8.f6869c;
                    int i6 = (int) (jM9959l >> 32);
                    if (i6 < i4) {
                        i3 = i6;
                        break;
                    }
                }
            }
            long jM2069e = cr4.m2069e(i3, i2, this.f41223a);
            int i7 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i7 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i7, i7);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m12421m() {
        this.f41228f.f20064a = Float.NaN;
        String str = this.f41233k;
        if (str.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (j & 4294967295L);
            long jM2069e = cr4.m2069e(str.length(), i2, this.f41223a);
            int i3 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i3 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i3, i3);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m12422n() {
        this.f41228f.f20064a = Float.NaN;
        if (this.f41233k.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (j & 4294967295L);
            long jM2069e = cr4.m2069e(0, i2, this.f41223a);
            int i3 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i3 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i3, i3);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m12423o() {
        int length;
        this.f41228f.f20064a = Float.NaN;
        String str = this.f41233k;
        if (str.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (4294967295L & j);
            sw8 sw8Var = this.f41224b;
            if (sw8Var != null) {
                fd5 fd5Var = sw8Var.f32983b;
                length = fd5Var.m3455c(fd5Var.m3456d(dx8.m2613f(j)), true);
            } else {
                length = str.length();
            }
            long jM2069e = cr4.m2069e(length, i2, this.f41223a);
            int i3 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i3 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i3, i3);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m12424p() {
        int iM9956i;
        this.f41228f.f20064a = Float.NaN;
        if (this.f41233k.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (4294967295L & j);
            sw8 sw8Var = this.f41224b;
            if (sw8Var != null) {
                iM9956i = sw8Var.m9956i(sw8Var.f32983b.m3456d(dx8.m2614g(j)));
            } else {
                iM9956i = 0;
            }
            long jM2069e = cr4.m2069e(iM9956i, i2, this.f41223a);
            int i3 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i3 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i3, i3);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m12425q() {
        sw8 sw8Var = this.f41224b;
        int iM12411c = sw8Var != null ? m12411c(sw8Var, -1) : Integer.MIN_VALUE;
        if (iM12411c == Integer.MIN_VALUE) {
            this.f41228f.f20064a = Float.NaN;
        }
        if (this.f41233k.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (j & 4294967295L);
            if (iM12411c < 0) {
                iM12411c = 0;
            }
            long jM2069e = cr4.m2069e(iM12411c, i2, this.f41223a);
            int i3 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i3 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i3, i3);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m12426r() {
        if (this.f41233k.length() > 0) {
            long j = this.f41231i;
            int i = dx8.f6869c;
            int i2 = (int) (j & 4294967295L);
            long jM2069e = cr4.m2069e(m12412d(-1), i2, this.f41223a);
            int i3 = (int) (jM2069e >> 32);
            xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
            if (i3 != i2 || !dx8.m2611d(this.f41231i)) {
                this.f41231i = qr4.m8900c(i3, i3);
            }
            if (xl9VarM3798H != null) {
                this.f41232j = xl9VarM3798H;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m12427s() {
        if (this.f41233k.length() > 0) {
            long j = this.f41229g.f37528l;
            int i = dx8.f6869c;
            this.f41231i = qr4.m8900c((int) (j >> 32), (int) (this.f41231i & 4294967295L));
        }
    }
}
