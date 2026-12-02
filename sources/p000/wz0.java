package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wz0 implements tz0 {

    /* JADX INFO: renamed from: a */
    public final wm8 f39463a;

    /* JADX INFO: renamed from: b */
    public final long f39464b;

    public wz0(wm8 wm8Var, long j) {
        this.f39463a = wm8Var;
        this.f39464b = j;
    }

    @Override // p000.tz0
    /* JADX INFO: renamed from: a */
    public final ob5 mo10593a(ob5 ob5Var) {
        return new nz0(fv7.f10109n, true);
    }

    /* JADX INFO: renamed from: b */
    public final ob5 m11727b(ob5 ob5Var, mx0 mx0Var) {
        return ob5Var.mo6714D(new nz0(mx0Var, false));
    }

    /* JADX INFO: renamed from: c */
    public final float m11728c() {
        long j = this.f39464b;
        if (!nl1.m7598c(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f39463a.mo854b0(nl1.m7602g(j));
    }

    /* JADX INFO: renamed from: d */
    public final float m11729d() {
        long j = this.f39464b;
        if (!nl1.m7599d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f39463a.mo854b0(nl1.m7603h(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wz0)) {
            return false;
        }
        wz0 wz0Var = (wz0) obj;
        return z14.m12812k(this.f39463a, wz0Var.f39463a) && nl1.m7597b(this.f39464b, wz0Var.f39464b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f39464b) + (this.f39463a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f39463a + ", constraints=" + nl1.m7607l(this.f39464b) + ")";
    }
}
