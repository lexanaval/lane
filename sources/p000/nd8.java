package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nd8 {

    /* JADX INFO: renamed from: a */
    public rd8 f23697a;

    /* JADX INFO: renamed from: b */
    public long f23698b;

    /* JADX INFO: renamed from: c */
    public boolean f23699c;

    /* JADX INFO: renamed from: d */
    public int f23700d;

    public nd8(long j, rd8 rd8Var) {
        int iM11669a;
        int iNumberOfTrailingZeros;
        this.f23697a = rd8Var;
        this.f23698b = j;
        a78 a78Var = sd8.f32152a;
        if (j != 0) {
            rd8 rd8VarMo2855d = mo2855d();
            long j2 = rd8VarMo2855d.f30334k;
            long[] jArr = rd8VarMo2855d.f30335l;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = rd8VarMo2855d.f30333j;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = rd8VarMo2855d.f30332i;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = ((long) iNumberOfTrailingZeros) + j2;
            }
            synchronized (sd8.f32154c) {
                iM11669a = sd8.f32157f.m11669a(j);
            }
        } else {
            iM11669a = -1;
        }
        this.f23700d = iM11669a;
    }

    /* JADX INFO: renamed from: q */
    public static void m7467q(nd8 nd8Var) {
        sd8.f32153b.m5398C(nd8Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m7468a() {
        synchronized (sd8.f32154c) {
            mo1703b();
            mo1712p();
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo1703b() {
        sd8.f32155d = sd8.f32155d.m9251c(mo2857g());
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo1704c();

    /* JADX INFO: renamed from: d */
    public rd8 mo2855d() {
        return this.f23697a;
    }

    /* JADX INFO: renamed from: e */
    public abstract y73 mo1705e();

    /* JADX INFO: renamed from: f */
    public boolean mo2856f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public long mo2857g() {
        return this.f23698b;
    }

    /* JADX INFO: renamed from: h */
    public int mo1706h() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public y73 mo1707i() {
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final nd8 m7469j() {
        j05 j05Var = sd8.f32153b;
        nd8 nd8Var = (nd8) j05Var.get();
        j05Var.m5398C(this);
        return nd8Var;
    }

    /* JADX INFO: renamed from: k */
    public void mo1708k() {
        z14.m12802P();
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public void mo1709l() {
        z14.m12802P();
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public void mo1711n(sg8 sg8Var) {
        a78 a78Var = sd8.f32152a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    /* JADX INFO: renamed from: o */
    public final void m7470o() {
        int i = this.f23700d;
        if (i >= 0) {
            sd8.m9773t(i);
            this.f23700d = -1;
        }
    }

    /* JADX INFO: renamed from: p */
    public void mo1712p() {
        m7470o();
    }

    /* JADX INFO: renamed from: r */
    public void mo2858r(rd8 rd8Var) {
        this.f23697a = rd8Var;
    }

    /* JADX INFO: renamed from: s */
    public void mo2859s(long j) {
        this.f23698b = j;
    }

    /* JADX INFO: renamed from: t */
    public void mo1713t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    /* JADX INFO: renamed from: u */
    public abstract nd8 mo1714u(y73 y73Var);

    /* JADX INFO: renamed from: m */
    public void mo1710m() {
    }
}
