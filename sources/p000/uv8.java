package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uv8 extends nb5 implements jj1, ke4 {

    /* JADX INFO: renamed from: w */
    public final lx8 f36190w;

    /* JADX INFO: renamed from: x */
    public da9 f36191x;

    /* JADX INFO: renamed from: y */
    public ch5 f36192y;

    public uv8(lx8 lx8Var) {
        this.f36190w = lx8Var;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.j32
    /* JADX INFO: renamed from: d0 */
    public final void mo5499d0() {
        ch5 ch5Var = this.f36192y;
        if (ch5Var != null) {
            ch5.m1736g(ch5Var, C0823w5.m11355R(this).f33822H, null, null, 30);
        }
        yb4.m12594x(this);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        ch5 ch5Var = this.f36192y;
        if (ch5Var == null) {
            throw ml1.m7215c("Min size state is not set.");
        }
        ky5 ky5Var = (ky5) ch5Var.f4316g;
        da9 da9Var = this.f36191x;
        if (da9Var == null) {
            throw ml1.m7215c("Font resolution state is not set.");
        }
        Object value = da9Var.getValue();
        if (!z14.m12812k(value, ch5Var.f4315f)) {
            ch5Var.f4315f = value;
            ky5Var.setValue(Boolean.TRUE);
        }
        if (((Boolean) ky5Var.getValue()).booleanValue()) {
            ch5Var.f4310a = pt8.m8498a((lx8) ch5Var.f4314e, (e42) ch5Var.f4312c, (j03) ch5Var.f4313d);
            ky5Var.setValue(Boolean.FALSE);
        }
        long j2 = ch5Var.f4310a;
        l36 l36VarMo30s = o15Var.mo30s(ol1.m8075e(j, ol1.m8072b((int) (j2 >> 32), 0, (int) (j2 & 4294967295L), 0, 10)));
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 21));
    }

    @Override // p000.j32, p000.qt6
    /* JADX INFO: renamed from: f */
    public final void mo3601f() {
        ch5 ch5Var = this.f36192y;
        if (ch5Var != null) {
            ch5.m1736g(ch5Var, null, C0823w5.m11355R(this).f33821G, null, 29);
        }
        yb4.m12594x(this);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        lx8 lx8VarM10371F = tt4.m10371F(this.f36190w, C0823w5.m11355R(this).f33822H);
        j03 j03Var = (j03) z14.m12822v(this, oj1.f25528k);
        m10811n1(lx8VarM10371F, j03Var);
        ce4 ce4Var = C0823w5.m11355R(this).f33822H;
        e42 e42Var = C0823w5.m11355R(this).f33821G;
        da9 da9Var = this.f36191x;
        if (da9Var == null) {
            throw ml1.m7215c("Font resolution state is not set.");
        }
        Object value = da9Var.getValue();
        ch5 ch5Var = new ch5();
        ch5Var.f4311b = ce4Var;
        ch5Var.f4312c = e42Var;
        ch5Var.f4313d = j03Var;
        ch5Var.f4314e = lx8VarM10371F;
        ch5Var.f4315f = value;
        ch5Var.f4316g = i15.m4847q(Boolean.TRUE);
        ch5Var.f4310a = 0L;
        this.f36192y = ch5Var;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        this.f36191x = null;
        this.f36192y = null;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m10811n1(lx8 lx8Var, j03 j03Var) {
        ff8 ff8Var = lx8Var.f20533a;
        k03 k03Var = ff8Var.f9321f;
        p13 p13Var = ff8Var.f9318c;
        if (p13Var == null) {
            p13Var = p13.f26601m;
        }
        j13 j13Var = ff8Var.f9319d;
        int i = j13Var != null ? j13Var.f15492a : 0;
        k13 k13Var = ff8Var.f9320e;
        this.f36191x = ((n03) j03Var).m7394c(k03Var, p13Var, i, k13Var != null ? k13Var.f17131a : 65535);
        yb4.m12594x(this);
    }
}
