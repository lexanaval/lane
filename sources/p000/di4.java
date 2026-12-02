package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class di4 implements bi4 {

    /* JADX INFO: renamed from: a */
    public final q42 f6208a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yi4 f6209b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f6210c;

    public di4(yi4 yi4Var, boolean z) {
        this.f6209b = yi4Var;
        this.f6210c = z;
        this.f6208a = ae8.m271b(new C0128dc(yi4Var, (byte) 12));
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: a */
    public final int mo1175a() {
        yi4 yi4Var = this.f6209b;
        return (int) (yi4Var.m12646j().f30570p == bv5.f3294i ? yi4Var.m12646j().m9293i() & 4294967295L : yi4Var.m12646j().m9293i() >> 32);
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: b */
    public final float mo1176b() {
        yi4 yi4Var = this.f6209b;
        return (yi4Var.m12644h() * 500) + yi4Var.m12645i();
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: c */
    public final int mo1177c() {
        yi4 yi4Var = this.f6209b;
        return (-yi4Var.m12646j().f30567m) + yi4Var.m12646j().f30571q;
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: d */
    public final float mo1178d() {
        yi4 yi4Var = this.f6209b;
        int iM12644h = (yi4Var.m12644h() * 500) + yi4Var.m12645i();
        return yi4Var.mo2593d() ? iM12644h + 100.0f : iM12644h;
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: e */
    public final ub1 mo1179e() {
        boolean z = this.f6210c;
        q42 q42Var = this.f6208a;
        return z ? new ub1(((Number) q42Var.getValue()).intValue(), 1) : new ub1(1, ((Number) q42Var.getValue()).intValue());
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: f */
    public final Object mo1180f(int i, hi4 hi4Var) {
        Object objM12641m = yi4.m12641m(this.f6209b, i, hi4Var);
        return objM12641m == ap1.f1423i ? objM12641m : dc9.f5870a;
    }
}
