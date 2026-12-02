package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tj2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f34033m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f34034n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ qn4 f34035o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ dp2 f34036p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f34037q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ef5 f34038r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ lf1 f34039s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ float f34040t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ hy5 f34041u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ef5 f34042v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ef5 f34043w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ef5 f34044x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj2(boolean z, qn4 qn4Var, dp2 dp2Var, ef5 ef5Var, ef5 ef5Var2, lf1 lf1Var, float f, hy5 hy5Var, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, nn1 nn1Var) {
        super(2, nn1Var);
        this.f34034n = z;
        this.f34035o = qn4Var;
        this.f34036p = dp2Var;
        this.f34037q = ef5Var;
        this.f34038r = ef5Var2;
        this.f34039s = lf1Var;
        this.f34040t = f;
        this.f34041u = hy5Var;
        this.f34042v = ef5Var3;
        this.f34043w = ef5Var4;
        this.f34044x = ef5Var5;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((tj2) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new tj2(this.f34034n, this.f34035o, this.f34036p, this.f34037q, this.f34038r, this.f34039s, this.f34040t, this.f34041u, this.f34042v, this.f34043w, this.f34044x, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f34033m;
        dc9 dc9Var = dc9.f5870a;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        boolean z2 = this.f34034n;
        ef5 ef5Var = this.f34038r;
        ef5 ef5Var2 = this.f34037q;
        if (!z2) {
            r00.m9079c(this.f34036p, ef5Var2, ef5Var);
            return dc9Var;
        }
        sj2 sj2Var = new sj2(this.f34036p, this.f34039s, this.f34040t, this.f34041u, this.f34042v, this.f34043w, this.f34044x, ef5Var, ef5Var2, null);
        this.f34033m = true;
        Object objM5870r = jt4.m5870r(this.f34035o, en4.f8027m, sj2Var, this);
        ap1 ap1Var = ap1.f1423i;
        return objM5870r == ap1Var ? ap1Var : dc9Var;
    }
}
