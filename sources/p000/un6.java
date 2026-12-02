package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class un6 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public boolean f35924m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ int f35925n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f35926o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ wo6 f35927p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f35928q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f35929r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ck7 f35930s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un6(wo6 wo6Var, String str, String str2, ck7 ck7Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f35927p = wo6Var;
        this.f35928q = str;
        this.f35929r = str2;
        this.f35930s = ck7Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = this.f35929r;
        ck7 ck7Var = this.f35930s;
        un6 un6Var = new un6(this.f35927p, this.f35928q, str, ck7Var, (nn1) obj3);
        un6Var.f35925n = iIntValue;
        un6Var.f35926o = iIntValue2;
        return un6Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        un6 un6Var;
        int i = this.f35925n;
        int i2 = this.f35926o;
        boolean z = this.f35924m;
        if (!z) {
            yy4.m12769w(obj);
            boolean z2 = i == 1;
            this.f35925n = i;
            this.f35926o = i2;
            this.f35924m = true;
            un6Var = this;
            obj = wo6.m11625u(this.f35927p, this.f35928q, i, i2, z2, this.f35929r, null, un6Var, 96);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            un6Var = this;
        }
        qq7 qq7Var = (qq7) obj;
        if (i == 1 && (qq7Var instanceof pq7)) {
            un6Var.f35930s.f4584i = ((cl6) ((pq7) qq7Var).f27693a).f4617a;
        }
        return obj;
    }
}
