package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pj2 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27368i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f27369j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f27370k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f27371l;

    public /* synthetic */ pj2(yi4 yi4Var, float f, ef5 ef5Var) {
        this.f27370k = yi4Var;
        this.f27369j = f;
        this.f27371l = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f27368i;
        float fM7751j = 1.0f;
        Object obj = this.f27371l;
        float f = this.f27369j;
        Object obj2 = this.f27370k;
        switch (b) {
            case 0:
                ((hy5) obj2).m4727h();
                oa1 oa1Var = cp2.f4899a;
                return Float.valueOf(1.0f - cp2.m1992a(((dp2) obj).f6478d, f, 850.0f + f));
            default:
                yi4 yi4Var = (yi4) obj2;
                if (!((rq6) ((ef5) obj).getValue()).f31008a && yi4Var.m12644h() <= 0) {
                    fM7751j = nv4.m7751j(yi4Var.m12645i() / f, 0.0f, 1.0f);
                }
                return Float.valueOf(fM7751j);
        }
    }

    public /* synthetic */ pj2(hy5 hy5Var, dp2 dp2Var, float f) {
        this.f27370k = hy5Var;
        this.f27371l = dp2Var;
        this.f27369j = f;
    }
}
