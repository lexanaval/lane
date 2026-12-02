package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mm6 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public xf5 f22464m;

    /* JADX INFO: renamed from: n */
    public rm6 f22465n;

    /* JADX INFO: renamed from: o */
    public sm6 f22466o;

    /* JADX INFO: renamed from: p */
    public im6 f22467p;

    /* JADX INFO: renamed from: q */
    public kb6 f22468q;

    /* JADX INFO: renamed from: r */
    public boolean f22469r;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ String f22470s;

    /* JADX INFO: renamed from: t */
    public /* synthetic */ long f22471t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ rm6 f22472u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ sm6 f22473v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ im6 f22474w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ kb6 f22475x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm6(rm6 rm6Var, sm6 sm6Var, im6 im6Var, kb6 kb6Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f22472u = rm6Var;
        this.f22473v = sm6Var;
        this.f22474w = im6Var;
        this.f22475x = kb6Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj2).longValue();
        im6 im6Var = this.f22474w;
        kb6 kb6Var = this.f22475x;
        mm6 mm6Var = new mm6(this.f22472u, this.f22473v, im6Var, kb6Var, (nn1) obj3);
        mm6Var.f22470s = (String) obj;
        mm6Var.f22471t = jLongValue;
        return mm6Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        rm6 rm6Var;
        sm6 sm6Var;
        xf5 xf5Var;
        im6 im6Var;
        kb6 kb6Var;
        String str = this.f22470s;
        long j = this.f22471t;
        boolean z = this.f22469r;
        if (!z) {
            yy4.m12769w(obj);
            rm6Var = this.f22472u;
            xf5 xf5Var2 = rm6Var.f30755g;
            this.f22470s = str;
            this.f22464m = xf5Var2;
            this.f22465n = rm6Var;
            sm6Var = this.f22473v;
            this.f22466o = sm6Var;
            im6 im6Var2 = this.f22474w;
            this.f22467p = im6Var2;
            kb6 kb6Var2 = this.f22475x;
            this.f22468q = kb6Var2;
            this.f22471t = j;
            this.f22469r = true;
            Object objMo11012f = xf5Var2.mo11012f(this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var2;
            im6Var = im6Var2;
            kb6Var = kb6Var2;
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kb6Var = this.f22468q;
            im6 im6Var3 = this.f22467p;
            sm6Var = this.f22466o;
            rm6Var = this.f22465n;
            xf5Var = this.f22464m;
            yy4.m12769w(obj);
            im6Var = im6Var3;
        }
        try {
            if (rm6Var.f30756h.get(sm6Var) == im6Var) {
                im6Var.f14814a = kb6.m6167a(kb6Var, null, null, str, null, null, 27);
                im6Var.f14815b = Math.min(im6Var.f14815b, j);
            }
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }
}
