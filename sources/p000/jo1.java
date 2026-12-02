package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jo1 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f16506i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ lo1 f16507j;

    public /* synthetic */ jo1(lo1 lo1Var, byte b) {
        this.f16506i = b;
        this.f16507j = lo1Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f16506i;
        dc9 dc9Var = dc9.f5870a;
        lo1 lo1Var = this.f16507j;
        switch (b) {
            case 0:
                C0823w5.m11351N(lo1Var);
                return dc9Var;
            case 1:
                lo1Var.f20124D.m12725e(true);
                break;
            case 2:
                lo1Var.f20124D.m12722a(true);
                break;
            case 3:
                lo1Var.f20124D.m12723c();
                break;
            case 4:
                C0823w5.m11351N(lo1Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                lo1Var.f20124D.m12735o();
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yn1 yn1Var = lo1Var.f20121A.f32469w;
                yn1Var.f42091j.f32464r.m8667b(lo1Var.f20125E.f43810e);
                break;
            default:
                sj4 sj4Var = lo1Var.f20121A;
                qz2 qz2Var = lo1Var.f20126F;
                if (!sj4Var.m9869b()) {
                    qz2.m9038a(qz2Var);
                } else {
                    qe8 qe8Var = sj4Var.f32449c;
                    if (qe8Var != null) {
                        ((u32) qe8Var).m10601b();
                    }
                }
                break;
        }
        return Boolean.TRUE;
    }
}
