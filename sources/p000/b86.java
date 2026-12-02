package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b86 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f2261m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ l86 f2262n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f2263o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ cb6 f2264p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f2265q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ sa6 f2266r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f2267s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f2268t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ j39 f2269u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ e19 f2270v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ long f2271w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b86(l86 l86Var, long j, cb6 cb6Var, long j2, sa6 sa6Var, int i, String str, j39 j39Var, e19 e19Var, long j3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2262n = l86Var;
        this.f2263o = j;
        this.f2264p = cb6Var;
        this.f2265q = j2;
        this.f2266r = sa6Var;
        this.f2267s = i;
        this.f2268t = str;
        this.f2269u = j39Var;
        this.f2270v = e19Var;
        this.f2271w = j3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((b86) mo6u((nn1) obj2, (sa6) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        b86 b86Var = new b86(this.f2262n, this.f2263o, this.f2264p, this.f2265q, this.f2266r, this.f2267s, this.f2268t, this.f2269u, this.f2270v, this.f2271w, nn1Var);
        b86Var.f2261m = obj;
        return b86Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        sa6 sa6Var = (sa6) this.f2261m;
        yy4.m12769w(obj);
        e19 e19Var = this.f2270v;
        long j = this.f2271w;
        l86 l86Var = this.f2262n;
        return Boolean.valueOf(!l86.m6600Z(sa6Var, l86Var, this.f2263o, this.f2264p, this.f2265q, this.f2266r, this.f2267s, this.f2268t, this.f2269u, e19Var, j) || sa6Var.f32013g - sa6Var.f32012f <= l86.m6602a0(l86Var, this.f2271w));
    }
}
