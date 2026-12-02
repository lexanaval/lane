package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uw8 {

    /* JADX INFO: renamed from: a */
    public final gu8 f36229a;

    /* JADX INFO: renamed from: b */
    public final gu8 f36230b;

    /* JADX INFO: renamed from: c */
    public final ky5 f36231c;

    /* JADX INFO: renamed from: d */
    public final ky5 f36232d;

    /* JADX INFO: renamed from: e */
    public final ky5 f36233e;

    /* JADX INFO: renamed from: f */
    public final ky5 f36234f;

    /* JADX INFO: renamed from: g */
    public final d01 f36235g;

    public uw8() {
        gu8 gu8Var = new gu8();
        this.f36229a = gu8Var;
        this.f36230b = gu8Var;
        ko3 ko3Var = ko3.f18341A;
        this.f36231c = new ky5(null, ko3Var);
        this.f36232d = new ky5(null, ko3Var);
        this.f36233e = new ky5(null, ko3Var);
        this.f36234f = i15.m4847q(new gb2(0.0f));
        this.f36235g = new d01();
    }

    /* JADX INFO: renamed from: a */
    public final long m10812a(long j) {
        uj7 uj7VarMo635N;
        be4 be4VarM10816e = m10816e();
        uj7 uj7Var = uj7.f35798e;
        if (be4VarM10816e != null) {
            if (be4VarM10816e.mo639g()) {
                be4 be4VarM10813b = m10813b();
                uj7VarMo635N = be4VarM10813b != null ? be4VarM10813b.mo635N(be4VarM10816e, true) : null;
            } else {
                uj7VarMo635N = uj7Var;
            }
            if (uj7VarMo635N != null) {
                uj7Var = uj7VarMo635N;
            }
        }
        return cp4.m2040w(j, uj7Var);
    }

    /* JADX INFO: renamed from: b */
    public final be4 m10813b() {
        return (be4) this.f36233e.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final sw8 m10814c() {
        return (sw8) this.f36230b.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final int m10815d(long j, boolean z) {
        sw8 sw8VarM10814c = m10814c();
        if (sw8VarM10814c == null) {
            return -1;
        }
        if (z) {
            j = m10812a(j);
        }
        return sw8VarM10814c.f32983b.m3459g(cp4.m2043z(this, j));
    }

    /* JADX INFO: renamed from: e */
    public final be4 m10816e() {
        return (be4) this.f36231c.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10817f(long j) {
        sw8 sw8VarM10814c = m10814c();
        if (sw8VarM10814c == null) {
            return false;
        }
        long jM2043z = cp4.m2043z(this, m10812a(j));
        int iM3457e = sw8VarM10814c.f32983b.m3457e(Float.intBitsToFloat((int) (4294967295L & jM2043z)));
        int i = (int) (jM2043z >> 32);
        return Float.intBitsToFloat(i) >= sw8VarM10814c.m9954g(iM3457e) && Float.intBitsToFloat(i) <= sw8VarM10814c.m9955h(iM3457e);
    }
}
