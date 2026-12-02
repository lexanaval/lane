package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ls6 extends zo8 implements o83 {

    /* JADX INFO: renamed from: m */
    public boolean f20333m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ String f20334n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ String f20335o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ int f20336p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ wo6 f20337q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls6(wo6 wo6Var, nn1 nn1Var) {
        super(4, nn1Var);
        this.f20337q = wo6Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj3).intValue();
        ls6 ls6Var = new ls6(this.f20337q, (nn1) obj4);
        ls6Var.f20334n = (String) obj;
        ls6Var.f20335o = (String) obj2;
        ls6Var.f20336p = iIntValue;
        return ls6Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f20334n;
        String str2 = this.f20335o;
        int i = this.f20336p;
        boolean z = this.f20333m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        this.f20334n = null;
        this.f20335o = null;
        this.f20336p = i;
        this.f20333m = true;
        Object objM11640S = this.f20337q.m11640S(i, 20, this, str, str2);
        ap1 ap1Var = ap1.f1423i;
        return objM11640S == ap1Var ? ap1Var : objM11640S;
    }
}
