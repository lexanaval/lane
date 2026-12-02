package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hq8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f13225m;

    /* JADX INFO: renamed from: n */
    public boolean f13226n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ n83 f13227o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ b37 f13228p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ nt6 f13229q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hq8(n83 n83Var, b37 b37Var, nt6 nt6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f13225m = b;
        this.f13227o = n83Var;
        this.f13228p = b37Var;
        this.f13229q = nt6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f13225m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((hq8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f13225m) {
            case 0:
                return new hq8(this.f13227o, this.f13228p, this.f13229q, nn1Var, (byte) 0);
            case 1:
                return new hq8(this.f13227o, this.f13228p, this.f13229q, nn1Var, (byte) 1);
            default:
                return new hq8(this.f13227o, this.f13228p, this.f13229q, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f13225m;
        dc9 dc9Var = dc9.f5870a;
        nt6 nt6Var = this.f13229q;
        b37 b37Var = this.f13228p;
        n83 n83Var = this.f13227o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f13226n;
                if (!z) {
                    yy4.m12769w(obj);
                    nq5 nq5Var = new nq5(nt6Var.f24345c);
                    this.f13226n = true;
                    return n83Var.mo25g(b37Var, nq5Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f13226n;
                if (!z2) {
                    yy4.m12769w(obj);
                    nq5 nq5Var2 = new nq5(nt6Var.f24345c);
                    this.f13226n = true;
                    return n83Var.mo25g(b37Var, nq5Var2, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.f13226n;
                if (!z3) {
                    yy4.m12769w(obj);
                    nq5 nq5Var3 = new nq5(nt6Var.f24345c);
                    this.f13226n = true;
                    return n83Var.mo25g(b37Var, nq5Var3, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
