package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v63 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f36652m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ x63 f36653n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ j39 f36654o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f36655p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f36656q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f36657r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v63(x63 x63Var, j39 j39Var, long j, long j2, long j3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36653n = x63Var;
        this.f36654o = j39Var;
        this.f36655p = j;
        this.f36656q = j2;
        this.f36657r = j3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((v63) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        v63 v63Var = new v63(this.f36653n, this.f36654o, this.f36655p, this.f36656q, this.f36657r, nn1Var);
        v63Var.f36652m = obj;
        return v63Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        zo1 zo1Var = (zo1) this.f36652m;
        yy4.m12769w(obj);
        x63 x63Var = this.f36653n;
        boolean z = ((i73) x63Var.f39809k.getValue()).f13942f;
        j39 j39Var = this.f36654o;
        if (!z) {
            e65.m2776G(zo1Var, null, null, new t63(x63Var, j39Var, this.f36655p, this.f36656q, null, (byte) 0), 3);
        }
        return e65.m2776G(zo1Var, null, null, new u63(x63Var, j39Var, this.f36655p, this.f36656q, this.f36657r, null, (byte) 0), 3);
    }
}
