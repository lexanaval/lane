package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nu8 {

    /* JADX INFO: renamed from: a */
    public final C0699st f24409a;

    /* JADX INFO: renamed from: b */
    public final long f24410b;

    /* JADX INFO: renamed from: c */
    public final sw8 f24411c;

    /* JADX INFO: renamed from: d */
    public final wq5 f24412d;

    /* JADX INFO: renamed from: e */
    public final cx8 f24413e;

    /* JADX INFO: renamed from: f */
    public long f24414f;

    /* JADX INFO: renamed from: g */
    public final C0699st f24415g;

    /* JADX INFO: renamed from: h */
    public final bw8 f24416h;

    /* JADX INFO: renamed from: i */
    public final tw8 f24417i;

    public nu8(bw8 bw8Var, wq5 wq5Var, tw8 tw8Var, cx8 cx8Var) {
        C0699st c0699st = bw8Var.f3361a;
        long j = bw8Var.f3362b;
        sw8 sw8Var = tw8Var != null ? tw8Var.f34799a : null;
        this.f24409a = c0699st;
        this.f24410b = j;
        this.f24411c = sw8Var;
        this.f24412d = wq5Var;
        this.f24413e = cx8Var;
        this.f24414f = j;
        this.f24415g = c0699st;
        this.f24416h = bw8Var;
        this.f24417i = tw8Var;
    }

    /* JADX INFO: renamed from: a */
    public final List m7716a(y73 y73Var) {
        if (!dx8.m2611d(this.f24414f)) {
            return zl5.m13005E(new pe1(0, ""), new n68(dx8.m2614g(this.f24414f), dx8.m2614g(this.f24414f)));
        }
        ql2 ql2Var = (ql2) y73Var.mo37c(this);
        if (ql2Var != null) {
            return zl5.m13004D(ql2Var);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final Integer m7717b() {
        sw8 sw8Var = this.f24411c;
        if (sw8Var == null) {
            return null;
        }
        fd5 fd5Var = sw8Var.f32983b;
        int iM2613f = dx8.m2613f(this.f24414f);
        wq5 wq5Var = this.f24412d;
        return Integer.valueOf(wq5Var.mo10782c(fd5Var.m3455c(fd5Var.m3456d(wq5Var.mo10783l(iM2613f)), true)));
    }

    /* JADX INFO: renamed from: c */
    public final Integer m7718c() {
        sw8 sw8Var = this.f24411c;
        if (sw8Var == null) {
            return null;
        }
        int iM2614g = dx8.m2614g(this.f24414f);
        wq5 wq5Var = this.f24412d;
        return Integer.valueOf(wq5Var.mo10782c(sw8Var.m9956i(sw8Var.f32983b.m3456d(wq5Var.mo10783l(iM2614g)))));
    }

    /* JADX INFO: renamed from: d */
    public final Integer m7719d() {
        int length;
        sw8 sw8Var = this.f24411c;
        if (sw8Var == null) {
            return null;
        }
        int iM7733r = m7733r();
        while (true) {
            C0699st c0699st = this.f24409a;
            if (iM7733r < c0699st.f32825j.length()) {
                int length2 = this.f24415g.f32825j.length() - 1;
                if (iM7733r <= length2) {
                    length2 = iM7733r;
                }
                long jM9959l = sw8Var.m9959l(length2);
                int i = dx8.f6869c;
                int i2 = (int) (jM9959l & 4294967295L);
                if (i2 > iM7733r) {
                    length = this.f24412d.mo10782c(i2);
                    break;
                }
                iM7733r++;
            } else {
                length = c0699st.f32825j.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    /* JADX INFO: renamed from: e */
    public final Integer m7720e() {
        int iMo10782c;
        sw8 sw8Var = this.f24411c;
        if (sw8Var == null) {
            return null;
        }
        for (int iM7733r = m7733r(); iM7733r > 0; iM7733r--) {
            int length = this.f24415g.f32825j.length() - 1;
            if (iM7733r <= length) {
                length = iM7733r;
            }
            long jM9959l = sw8Var.m9959l(length);
            int i = dx8.f6869c;
            int i2 = (int) (jM9959l >> 32);
            if (i2 < iM7733r) {
                iMo10782c = this.f24412d.mo10782c(i2);
                return Integer.valueOf(iMo10782c);
            }
        }
        iMo10782c = 0;
        return Integer.valueOf(iMo10782c);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7721f() {
        sw8 sw8Var = this.f24411c;
        return (sw8Var != null ? sw8Var.m9957j(m7733r()) : null) != co7.f4707j;
    }

    /* JADX INFO: renamed from: g */
    public final int m7722g(sw8 sw8Var, int i) {
        int iM7733r = m7733r();
        cx8 cx8Var = this.f24413e;
        if (cx8Var.f5255a == null) {
            cx8Var.f5255a = Float.valueOf(sw8Var.m9950c(iM7733r).f35799a);
        }
        fd5 fd5Var = sw8Var.f32983b;
        int iM3456d = fd5Var.m3456d(iM7733r) + i;
        if (iM3456d < 0) {
            return 0;
        }
        if (iM3456d >= fd5Var.f9236f) {
            return this.f24415g.f32825j.length();
        }
        float fM3454b = fd5Var.m3454b(iM3456d) - 1.0f;
        Float f = cx8Var.f5255a;
        f.getClass();
        float fFloatValue = f.floatValue();
        if ((m7721f() && fFloatValue >= sw8Var.m9955h(iM3456d)) || (!m7721f() && fFloatValue <= sw8Var.m9954g(iM3456d))) {
            return fd5Var.m3455c(iM3456d, true);
        }
        return this.f24412d.mo10782c(fd5Var.m3459g((((long) Float.floatToRawIntBits(f.floatValue())) << 32) | (((long) Float.floatToRawIntBits(fM3454b)) & 4294967295L)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    /* JADX INFO: renamed from: h */
    public final int m7723h(tw8 tw8Var, int i) {
        uj7 uj7VarMo635N;
        be4 be4Var = tw8Var.f34800b;
        sw8 sw8Var = tw8Var.f34799a;
        if (be4Var == null) {
            uj7VarMo635N = uj7.f35798e;
        } else {
            be4 be4Var2 = tw8Var.f34801c;
            uj7VarMo635N = be4Var2 != null ? be4Var2.mo635N(be4Var, true) : null;
            if (uj7VarMo635N == null) {
                uj7VarMo635N = uj7.f35798e;
            }
        }
        long j = this.f24416h.f3362b;
        int i2 = dx8.f6869c;
        wq5 wq5Var = this.f24412d;
        uj7 uj7VarM9950c = sw8Var.m9950c(wq5Var.mo10783l((int) (j & 4294967295L)));
        return wq5Var.mo10782c(sw8Var.f32983b.m3459g((((long) Float.floatToRawIntBits(uj7VarM9950c.f35799a)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (uj7VarMo635N.m10733g() & 4294967295L)) * i) + uj7VarM9950c.f35800b)) & 4294967295L)));
    }

    /* JADX INFO: renamed from: i */
    public final void m7724i() {
        cx8 cx8Var = this.f24413e;
        cx8Var.f5255a = null;
        C0699st c0699st = this.f24415g;
        if (c0699st.f32825j.length() > 0) {
            if (m7721f()) {
                m7726k();
                return;
            }
            cx8Var.f5255a = null;
            if (c0699st.f32825j.length() > 0) {
                String str = c0699st.f32825j;
                long j = this.f24414f;
                int i = dx8.f6869c;
                int iM12759m = yy4.m12759m((int) (j & 4294967295L), str);
                if (iM12759m != -1) {
                    m7732q(iM12759m, iM12759m);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m7725j() {
        this.f24413e.f5255a = null;
        C0699st c0699st = this.f24415g;
        String str = c0699st.f32825j;
        String str2 = c0699st.f32825j;
        if (str.length() > 0) {
            int iM9717C = sd5.m9717C(str2, dx8.m2613f(this.f24414f));
            if (iM9717C == dx8.m2613f(this.f24414f) && iM9717C != str2.length()) {
                iM9717C = sd5.m9717C(str2, iM9717C + 1);
            }
            m7732q(iM9717C, iM9717C);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7726k() {
        this.f24413e.f5255a = null;
        C0699st c0699st = this.f24415g;
        if (c0699st.f32825j.length() > 0) {
            String str = c0699st.f32825j;
            long j = this.f24414f;
            int i = dx8.f6869c;
            int iM12760n = yy4.m12760n((int) (j & 4294967295L), str);
            if (iM12760n != -1) {
                m7732q(iM12760n, iM12760n);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m7727l() {
        this.f24413e.f5255a = null;
        C0699st c0699st = this.f24415g;
        String str = c0699st.f32825j;
        String str2 = c0699st.f32825j;
        if (str.length() > 0) {
            int iM9718D = sd5.m9718D(str2, dx8.m2614g(this.f24414f));
            if (iM9718D == dx8.m2614g(this.f24414f) && iM9718D != 0) {
                iM9718D = sd5.m9718D(str2, iM9718D - 1);
            }
            m7732q(iM9718D, iM9718D);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m7728m() {
        cx8 cx8Var = this.f24413e;
        cx8Var.f5255a = null;
        C0699st c0699st = this.f24415g;
        if (c0699st.f32825j.length() > 0) {
            if (!m7721f()) {
                m7726k();
                return;
            }
            cx8Var.f5255a = null;
            if (c0699st.f32825j.length() > 0) {
                String str = c0699st.f32825j;
                long j = this.f24414f;
                int i = dx8.f6869c;
                int iM12759m = yy4.m12759m((int) (j & 4294967295L), str);
                if (iM12759m != -1) {
                    m7732q(iM12759m, iM12759m);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m7729n() {
        Integer numM7717b;
        this.f24413e.f5255a = null;
        if (this.f24415g.f32825j.length() <= 0 || (numM7717b = m7717b()) == null) {
            return;
        }
        int iIntValue = numM7717b.intValue();
        m7732q(iIntValue, iIntValue);
    }

    /* JADX INFO: renamed from: o */
    public final void m7730o() {
        Integer numM7718c;
        this.f24413e.f5255a = null;
        if (this.f24415g.f32825j.length() <= 0 || (numM7718c = m7718c()) == null) {
            return;
        }
        int iIntValue = numM7718c.intValue();
        m7732q(iIntValue, iIntValue);
    }

    /* JADX INFO: renamed from: p */
    public final void m7731p() {
        if (this.f24415g.f32825j.length() > 0) {
            int i = dx8.f6869c;
            this.f24414f = qr4.m8900c((int) (this.f24410b >> 32), (int) (this.f24414f & 4294967295L));
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m7732q(int i, int i2) {
        this.f24414f = qr4.m8900c(i, i2);
    }

    /* JADX INFO: renamed from: r */
    public final int m7733r() {
        long j = this.f24414f;
        int i = dx8.f6869c;
        return this.f24412d.mo10783l((int) (j & 4294967295L));
    }
}
