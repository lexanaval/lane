package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eh6 {

    /* JADX INFO: renamed from: a */
    public long f7696a;

    /* JADX INFO: renamed from: b */
    public final ky5 f7697b = i15.m4847q(null);

    /* JADX INFO: renamed from: c */
    public final ky5 f7698c = i15.m4847q(null);

    /* JADX INFO: renamed from: a */
    public final Long m2897a(sa6 sa6Var) {
        sa6Var.getClass();
        j39 j39VarM9709c = sa6Var.m9709c();
        ky5 ky5Var = this.f7697b;
        ky5 ky5Var2 = this.f7698c;
        if (j39VarM9709c != null) {
            if (sa6Var.f32013g > 0) {
                long j = this.f7696a + 1;
                this.f7696a = j;
                ky5Var2.setValue(null);
                long jM7754m = nv4.m7754m(sa6Var.f32012f, 0L, sa6Var.f32013g);
                long j2 = sa6Var.f32012f;
                ky5Var.setValue(new dh6(j, sa6Var, jM7754m, true, j2 >= 0 ? j2 : 0L, jM7754m, false));
                return Long.valueOf(j);
            }
        }
        ky5Var.setValue(null);
        ky5Var2.setValue(null);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final ch6 m2898b(long j, sa6 sa6Var) {
        sa6Var.getClass();
        dh6 dh6VarM2900d = m2900d();
        if (dh6VarM2900d != null) {
            long j2 = dh6VarM2900d.f6165a;
            if (j2 == j && dh6VarM2900d.f6168d) {
                boolean zM9674u = s85.m9674u(dh6VarM2900d.f6166b, sa6Var);
                ky5 ky5Var = this.f7698c;
                ky5 ky5Var2 = this.f7697b;
                if (!zM9674u) {
                    ky5Var2.setValue(null);
                    ky5Var.setValue(null);
                    return null;
                }
                long j3 = sa6Var.f32012f;
                long j4 = j3 >= 0 ? j3 : 0L;
                long j5 = dh6VarM2900d.f6167c;
                ky5Var2.setValue(dh6.m2405b(dh6VarM2900d, 0L, j4, j5, j5 == j3, 7));
                ch6 ch6Var = new ch6(j2, dh6VarM2900d.f6167c);
                ky5Var.setValue(ch6Var);
                return ch6Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final long m2899c(sa6 sa6Var) {
        sa6 sa6Var2;
        sa6Var.getClass();
        dh6 dh6VarM2900d = m2900d();
        if (dh6VarM2900d != null) {
            if (!s85.m9674u(dh6VarM2900d.f6166b, sa6Var)) {
                dh6VarM2900d = null;
            }
            if (dh6VarM2900d != null && (sa6Var2 = dh6VarM2900d.f6166b) != null) {
                return sa6Var2.f32013g;
            }
        }
        return sa6Var.f32013g;
    }

    /* JADX INFO: renamed from: d */
    public final dh6 m2900d() {
        return (dh6) this.f7697b.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final long m2901e(sa6 sa6Var) {
        sa6Var.getClass();
        long j = sa6Var.f32012f;
        dh6 dh6VarM2900d = m2900d();
        if (dh6VarM2900d != null) {
            if (!s85.m9674u(dh6VarM2900d.f6166b, sa6Var)) {
                dh6VarM2900d = null;
            }
            if (dh6VarM2900d != null) {
                if (dh6VarM2900d.f6168d) {
                    return dh6VarM2900d.f6167c;
                }
                if (!dh6VarM2900d.m2406a(j)) {
                    return dh6VarM2900d.f6170f;
                }
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: f */
    public final void m2902f(long j, long j2) {
        dh6 dh6VarM2900d = m2900d();
        if (dh6VarM2900d != null && dh6VarM2900d.f6165a == j && dh6VarM2900d.f6168d) {
            this.f7697b.setValue(dh6.m2405b(dh6VarM2900d, nv4.m7754m(j2, 0L, dh6VarM2900d.f6166b.f32013g), 0L, 0L, false, 123));
        }
    }
}
