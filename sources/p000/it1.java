package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class it1 extends lx5 {

    /* JADX INFO: renamed from: n */
    public final lx5 f15135n;

    /* JADX INFO: renamed from: o */
    public final um1 f15136o;

    /* JADX INFO: renamed from: p */
    public final long f15137p;

    /* JADX INFO: renamed from: q */
    public final boolean f15138q;

    /* JADX INFO: renamed from: s */
    public yy8 f15140s;

    /* JADX INFO: renamed from: t */
    public boolean f15141t;

    /* JADX INFO: renamed from: v */
    public fc1 f15143v;

    /* JADX INFO: renamed from: w */
    public lx5 f15144w;

    /* JADX INFO: renamed from: x */
    public final long f15145x;

    /* JADX INFO: renamed from: r */
    public final hy5 f15139r = new hy5(0);

    /* JADX INFO: renamed from: u */
    public float f15142u = 1.0f;

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    public it1(lx5 lx5Var, lx5 lx5Var2, um1 um1Var, long j, boolean z, boolean z2) {
        this.f15135n = lx5Var2;
        this.f15136o = um1Var;
        this.f15137p = j;
        this.f15138q = z;
        this.f15144w = lx5Var;
        long jMo713i = lx5Var != null ? lx5Var.mo713i() : 0L;
        long jMo713i2 = lx5Var2 != null ? lx5Var2.mo713i() : 0L;
        boolean z3 = jMo713i != 9205357640488583168L;
        boolean z4 = jMo713i2 != 9205357640488583168L;
        if (z2) {
            if (z4) {
                jMo713i = jMo713i2;
            } else if (!z3) {
                if (z3) {
                    jMo713i = 9205357640488583168L;
                } else {
                    jMo713i = 9205357640488583168L;
                }
            }
        } else if (z3 || !z4) {
            jMo713i = 9205357640488583168L;
        } else {
            jMo713i = (((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jMo713i & 4294967295L)), Float.intBitsToFloat((int) (jMo713i2 & 4294967295L))))) & 4294967295L) | (((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jMo713i >> 32)), Float.intBitsToFloat((int) (jMo713i2 >> 32))))) << 32);
        }
        this.f15145x = jMo713i;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: d */
    public final boolean mo710d(float f) {
        this.f15142u = f;
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: e */
    public final boolean mo711e(fc1 fc1Var) {
        this.f15143v = fc1Var;
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: i */
    public final long mo713i() {
        return this.f15145x;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: j */
    public final void mo714j(md2 md2Var) {
        boolean z = this.f15141t;
        lx5 lx5Var = this.f15135n;
        if (z) {
            m5268k(md2Var, lx5Var, this.f15142u);
            return;
        }
        yy8 yy8Var = this.f15140s;
        if (yy8Var == null) {
            yy8Var = new yy8(vb5.m10982b());
            this.f15140s = yy8Var;
        }
        float fM9258d = re2.m9258d(yy8.m12773a(yy8Var.f42536i)) / re2.m9258d(this.f15137p);
        float fM7751j = nv4.m7751j(fM9258d, 0.0f, 1.0f);
        float f = this.f15142u;
        float f2 = fM7751j * f;
        if (this.f15138q) {
            f -= f2;
        }
        this.f15141t = fM9258d >= 1.0f;
        m5268k(md2Var, this.f15144w, f);
        m5268k(md2Var, lx5Var, f2);
        if (this.f15141t) {
            this.f15144w = null;
        } else {
            hy5 hy5Var = this.f15139r;
            hy5Var.m4728i(hy5Var.m4727h() + 1);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5268k(md2 md2Var, lx5 lx5Var, float f) {
        if (lx5Var == null || f <= 0.0f) {
            return;
        }
        long jMo7155h = md2Var.mo7155h();
        long jMo713i = lx5Var.mo713i();
        long jM12770x = (jMo713i == 9205357640488583168L || ib8.m4956e(jMo713i) || jMo7155h == 9205357640488583168L || ib8.m4956e(jMo7155h)) ? jMo7155h : yy4.m12770x(jMo713i, this.f15136o.mo5888d(jMo713i, jMo7155h));
        if (jMo7155h == 9205357640488583168L || ib8.m4956e(jMo7155h)) {
            lx5Var.m7001g(md2Var, jM12770x, f, this.f15143v);
            return;
        }
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (jMo7155h >> 32)) - Float.intBitsToFloat((int) (jM12770x >> 32))) / 2.0f;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (jMo7155h & 4294967295L)) - Float.intBitsToFloat((int) (jM12770x & 4294967295L))) / 2.0f;
        ((ct7) md2Var.mo194y0().f25076j).m2124q(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, fIntBitsToFloat2);
        try {
            lx5Var.m7001g(md2Var, jM12770x, f, this.f15143v);
        } finally {
            float f2 = -fIntBitsToFloat;
            float f3 = -fIntBitsToFloat2;
            ((ct7) md2Var.mo194y0().f25076j).m2124q(f2, f3, f2, f3);
        }
    }
}
