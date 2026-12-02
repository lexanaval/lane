package p000;

/* JADX INFO: renamed from: qb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0606qb extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public boolean f28566m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ int f28567n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f28568o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0866xb f28569p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f28570q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0606qb(C0866xb c0866xb, String str, nn1 nn1Var) {
        super(3, nn1Var);
        this.f28569p = c0866xb;
        this.f28570q = str;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        C0606qb c0606qb = new C0606qb(this.f28569p, this.f28570q, (nn1) obj3);
        c0606qb.f28567n = iIntValue;
        c0606qb.f28568o = iIntValue2;
        return c0606qb.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        int i = this.f28567n;
        int i2 = this.f28568o;
        boolean z = this.f28566m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        this.f28567n = i;
        this.f28568o = i2;
        this.f28566m = true;
        Object objM12015e = this.f28569p.m12015e(this.f28570q, i, i2, true, false, this);
        ap1 ap1Var = ap1.f1423i;
        return objM12015e == ap1Var ? ap1Var : objM12015e;
    }
}
