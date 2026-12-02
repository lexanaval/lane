package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pf3 extends nb5 implements jj1, ke4, ip5 {

    /* JADX INFO: renamed from: A */
    public int f27219A;

    /* JADX INFO: renamed from: B */
    public int f27220B;

    /* JADX INFO: renamed from: C */
    public lx8 f27221C;

    /* JADX INFO: renamed from: D */
    public da9 f27222D;

    /* JADX INFO: renamed from: w */
    public lx8 f27223w;

    /* JADX INFO: renamed from: x */
    public byte f27224x;

    /* JADX INFO: renamed from: y */
    public int f27225y;

    /* JADX INFO: renamed from: z */
    public boolean f27226z;

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        if (this.f27222D != null) {
            bz4.m1402p(this, new of3(this, (byte) 1));
        }
        this.f27226z = true;
        yb4.m12594x(this);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.j32
    /* JADX INFO: renamed from: d0 */
    public final void mo5499d0() {
        this.f27221C = tt4.m10371F(this.f27223w, C0823w5.m11355R(this).f33822H);
        this.f27226z = true;
        yb4.m12594x(this);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        if (this.f27226z) {
            m8415n1(u15Var, m8417p1(), (j03) z14.m12822v(this, oj1.f25528k));
            this.f27226z = false;
        }
        int i = this.f27219A;
        int iM7752k = i != -1 ? nv4.m7752k(i, nl1.m7604i(j), nl1.m7602g(j)) : nl1.m7604i(j);
        int i2 = this.f27220B;
        l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(j, 0, 0, iM7752k, i2 != -1 ? nv4.m7752k(i2, nl1.m7604i(j), nl1.m7602g(j)) : nl1.m7602g(j), 3));
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 10));
    }

    @Override // p000.j32, p000.qt6
    /* JADX INFO: renamed from: f */
    public final void mo3601f() {
        this.f27226z = true;
        yb4.m12594x(this);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        j03 j03Var = (j03) z14.m12822v(this, oj1.f25528k);
        this.f27221C = tt4.m10371F(this.f27223w, C0823w5.m11355R(this).f33822H);
        k03 k03Var = m8417p1().f20533a.f9321f;
        p13 p13Var = m8417p1().f20533a.f9318c;
        if (p13Var == null) {
            p13Var = p13.f26601m;
        }
        j13 j13Var = m8417p1().f20533a.f9319d;
        int i = j13Var != null ? j13Var.f15492a : 0;
        k13 k13Var = m8417p1().f20533a.f9320e;
        this.f27222D = ((n03) j03Var).m7394c(k03Var, p13Var, i, k13Var != null ? k13Var.f17131a : 65535);
        bz4.m1402p(this, new of3(this, (byte) 0));
        this.f27226z = true;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        this.f27221C = null;
        this.f27222D = null;
        this.f27226z = false;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        m8416o1(xu4Var);
        int i2 = this.f27219A;
        int i3 = this.f27220B;
        if (i2 == i3) {
            return i3;
        }
        int iMo27a = o15Var.mo27a(i);
        int i4 = this.f27219A;
        int i5 = this.f27220B;
        if (iMo27a < i4) {
            iMo27a = i4;
        }
        return iMo27a > i5 ? i5 : iMo27a;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m8415n1(u15 u15Var, lx8 lx8Var, j03 j03Var) {
        qw8 qw8Var = pt8.m8499b(lx8Var, u15Var, j03Var, 3, true).f32532d;
        float fM9003h = qw8Var.m9003h(0);
        float fM9003h2 = qw8Var.m9003h(1);
        float fM9003h3 = qw8Var.m9003h(2);
        this.f27219A = o99.m7880z(fM9003h, fM9003h2, fM9003h3, this.f27224x, 1);
        this.f27220B = o99.m7880z(fM9003h, fM9003h2, fM9003h3, this.f27225y, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: o1 */
    public final void m8416o1(xu4 xu4Var) {
        if (this.f27226z) {
            m8415n1(xu4Var, m8417p1(), (j03) z14.m12822v(this, oj1.f25528k));
            this.f27226z = false;
        }
        int i = this.f27219A;
        this.f27219A = i >= 0 ? i : 0;
        int i2 = this.f27220B;
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        this.f27220B = i2;
    }

    /* JADX INFO: renamed from: p1 */
    public final lx8 m8417p1() {
        lx8 lx8Var = this.f27221C;
        if (lx8Var != null) {
            return lx8Var;
        }
        throw ml1.m7215c("Resolved style is not set.");
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        m8416o1(xu4Var);
        int i2 = this.f27219A;
        if (i2 == this.f27220B) {
            return i2;
        }
        int iMo26S = o15Var.mo26S(i);
        int i3 = this.f27219A;
        int i4 = this.f27220B;
        if (iMo26S < i3) {
            iMo26S = i3;
        }
        return iMo26S > i4 ? i4 : iMo26S;
    }
}
