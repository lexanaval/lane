package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kq8 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public boolean f18494k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ nn1 f18495l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ zo1 f18496m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ b37 f18497n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ y73 f18498o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ n83 f18499p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ y73 f18500q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq8(zo1 zo1Var, b37 b37Var, y73 y73Var, n83 n83Var, y73 y73Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f18496m = zo1Var;
        this.f18497n = b37Var;
        this.f18498o = y73Var;
        this.f18499p = n83Var;
        this.f18500q = y73Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((kq8) mo6u((nn1) obj2, (ep8) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        kq8 kq8Var = new kq8(this.f18496m, this.f18497n, this.f18498o, this.f18499p, this.f18500q, nn1Var);
        kq8Var.f18495l = (nn1) obj;
        return kq8Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f18494k;
        if (!z) {
            yy4.m12769w(obj);
            ep8 ep8Var = (ep8) this.f18495l;
            this.f18494k = true;
            Object objM8471g = pq8.m8471g(ep8Var, this.f18496m, this.f18497n, this.f18498o, this.f18499p, this.f18500q, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM8471g == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }
}
