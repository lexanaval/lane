package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z36 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public boolean f42791m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ String f42792n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ b46 f42793o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f42794p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f42795q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z36(b46 b46Var, String str, int i, nn1 nn1Var) {
        super(3, nn1Var);
        this.f42793o = b46Var;
        this.f42794p = str;
        this.f42795q = i;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        String str = this.f42794p;
        int i = this.f42795q;
        z36 z36Var = new z36(this.f42793o, str, i, (nn1) obj3);
        z36Var.f42792n = (String) obj2;
        return z36Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f42792n;
        boolean z = this.f42791m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        cc4 cc4Var = this.f42793o.f2062a;
        this.f42792n = null;
        this.f42791m = true;
        String str2 = this.f42794p;
        int i = this.f42795q;
        Object objM1667a = cc4Var.m1667a(new bc4(cc4Var, str2, i, str, null), new zb4((Object) cc4Var, i, (byte) 0), this);
        ap1 ap1Var = ap1.f1423i;
        return objM1667a == ap1Var ? ap1Var : objM1667a;
    }
}
