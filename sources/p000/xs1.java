package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xs1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ zs1 f40822m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ b45 f40823n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ uj7 f40824o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f40825p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ float f40826q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f40827r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ float f40828s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(zs1 zs1Var, b45 b45Var, uj7 uj7Var, long j, float f, long j2, float f2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40822m = zs1Var;
        this.f40823n = b45Var;
        this.f40824o = uj7Var;
        this.f40825p = j;
        this.f40826q = f;
        this.f40827r = j2;
        this.f40828s = f2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((xs1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new xs1(this.f40822m, this.f40823n, this.f40824o, this.f40825p, this.f40826q, this.f40827r, this.f40828s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        yy4.m12769w(obj);
        r83 r83Var = this.f40822m.f43843c;
        b45 b45Var = this.f40823n;
        return r83Var.mo1169l(b45Var.f2059a, this.f40824o, new ib8(this.f40825p), new Float(this.f40826q), new nq5(this.f40827r), new Float(this.f40828s), Boolean.valueOf(b45Var.f2061c));
    }
}
