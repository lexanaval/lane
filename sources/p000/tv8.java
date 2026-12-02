package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class tv8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final lx8 f34746i;

    public tv8(lx8 lx8Var) {
        this.f34746i = lx8Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new uv8(this.f34746i);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        uv8 uv8Var = (uv8) nb5Var;
        uv8Var.getClass();
        lx8 lx8VarM10371F = tt4.m10371F(this.f34746i, C0823w5.m11355R(uv8Var).f33822H);
        uv8Var.m10811n1(lx8VarM10371F, (j03) z14.m12822v(uv8Var, oj1.f25528k));
        ch5 ch5Var = uv8Var.f36192y;
        if (ch5Var == null) {
            throw ml1.m7215c("Min size state is not set.");
        }
        ch5.m1736g(ch5Var, null, null, lx8VarM10371F, 23);
        yb4.m12594x(uv8Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tv8)) {
            return false;
        }
        return z14.m12812k(this.f34746i, ((tv8) obj).f34746i);
    }

    public final int hashCode() {
        return this.f34746i.hashCode();
    }
}
