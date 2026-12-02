package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ue2 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final ue2 f35547a = new ue2();

    /* JADX INFO: renamed from: b */
    public static final r37 f35548b = new r37("kotlin.time.Duration", p37.f26756l);

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        C0769up c0769up = re2.f30351j;
        String strMo2674t = rz1Var.mo2674t();
        strMo2674t.getClass();
        try {
            long jM11341D = C0823w5.m11341D(strMo2674t);
            if (jM11341D == re2.f30354m) {
                throw new IllegalStateException("invariant failed");
            }
            return new re2(jM11341D);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(ml1.m7224l("Invalid ISO duration string format: '", strMo2674t, "'."), e);
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        long j = ((re2) obj).f30355i;
        C0769up c0769up = re2.f30351j;
        StringBuilder sb = new StringBuilder();
        if (re2.m9261g(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long jM9265k = re2.m9261g(j) ? re2.m9265k(j) : j;
        long jM9264j = re2.m9264j(jM9265k, ve2.HOURS);
        boolean z = false;
        int iM9264j = re2.m9260f(jM9265k) ? 0 : (int) (re2.m9264j(jM9265k, ve2.MINUTES) % 60);
        int iM9264j2 = re2.m9260f(jM9265k) ? 0 : (int) (re2.m9264j(jM9265k, ve2.SECONDS) % 60);
        int iM9259e = re2.m9259e(jM9265k);
        if (re2.m9260f(j)) {
            jM9264j = 9999999999999L;
        }
        boolean z2 = jM9264j != 0;
        boolean z3 = (iM9264j2 == 0 && iM9259e == 0) ? false : true;
        if (iM9264j != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jM9264j);
            sb.append('H');
        }
        if (z) {
            sb.append(iM9264j);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            re2.m9256b(sb, iM9264j2, iM9259e, 9, "S", true);
        }
        eo2Var.mo138F(sb.toString());
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f35548b;
    }
}
