package p000;

/* JADX INFO: renamed from: jr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0363jr implements fm9 {

    /* JADX INFO: renamed from: a */
    public final short f16697a;

    /* JADX INFO: renamed from: b */
    public final String f16698b;

    /* JADX INFO: renamed from: c */
    public final ky5 f16699c = i15.m4847q(nz3.f24591e);

    /* JADX INFO: renamed from: d */
    public final ky5 f16700d = i15.m4847q(Boolean.TRUE);

    /* JADX WARN: Multi-variable type inference failed */
    public C0363jr(int i, String str) {
        this.f16697a = i;
        this.f16698b = str;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: a */
    public final int mo236a(e42 e42Var) {
        return m5833e().f24593b;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: b */
    public final int mo237b(e42 e42Var, ce4 ce4Var) {
        return m5833e().f24594c;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: c */
    public final int mo238c(e42 e42Var) {
        return m5833e().f24595d;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: d */
    public final int mo239d(e42 e42Var, ce4 ce4Var) {
        return m5833e().f24592a;
    }

    /* JADX INFO: renamed from: e */
    public final nz3 m5833e() {
        return (nz3) this.f16699c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0363jr) {
            return this.f16697a == ((C0363jr) obj).f16697a;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m5834f(boolean z) {
        this.f16700d.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: g */
    public final void m5835g(jn9 jn9Var, int i) {
        short s = this.f16697a;
        if (i == 0 || (i & s) != 0) {
            this.f16699c.setValue(jn9Var.f16496a.mo1826i(s));
            m5834f(jn9Var.f16496a.mo1828u(s));
        }
    }

    public final int hashCode() {
        return this.f16697a;
    }

    public final String toString() {
        return this.f16698b + "(" + m5833e().f24592a + ", " + m5833e().f24593b + ", " + m5833e().f24594c + ", " + m5833e().f24595d + ")";
    }
}
