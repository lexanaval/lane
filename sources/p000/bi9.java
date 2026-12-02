package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bi9 implements fm9 {

    /* JADX INFO: renamed from: a */
    public final String f2706a;

    /* JADX INFO: renamed from: b */
    public final ky5 f2707b;

    public bi9(wz3 wz3Var, String str) {
        this.f2706a = str;
        this.f2707b = i15.m4847q(wz3Var);
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: a */
    public final int mo236a(e42 e42Var) {
        return m1186e().f39468b;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: b */
    public final int mo237b(e42 e42Var, ce4 ce4Var) {
        return m1186e().f39469c;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: c */
    public final int mo238c(e42 e42Var) {
        return m1186e().f39470d;
    }

    @Override // p000.fm9
    /* JADX INFO: renamed from: d */
    public final int mo239d(e42 e42Var, ce4 ce4Var) {
        return m1186e().f39467a;
    }

    /* JADX INFO: renamed from: e */
    public final wz3 m1186e() {
        return (wz3) this.f2707b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bi9) {
            return z14.m12812k(m1186e(), ((bi9) obj).m1186e());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m1187f(wz3 wz3Var) {
        this.f2707b.setValue(wz3Var);
    }

    public final int hashCode() {
        return this.f2706a.hashCode();
    }

    public final String toString() {
        return this.f2706a + "(left=" + m1186e().f39467a + ", top=" + m1186e().f39468b + ", right=" + m1186e().f39469c + ", bottom=" + m1186e().f39470d + ")";
    }
}
