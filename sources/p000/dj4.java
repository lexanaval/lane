package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dj4 implements bi4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ mg4 f6248a;

    public dj4(mg4 mg4Var) {
        this.f6248a = mg4Var;
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: a */
    public final int mo1175a() {
        mg4 mg4Var = this.f6248a;
        return (int) (mg4Var.m7175g().f4251r == bv5.f3294i ? mg4Var.m7175g().m1726i() & 4294967295L : mg4Var.m7175g().m1726i() >> 32);
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: b */
    public final float mo1176b() {
        mg4 mg4Var = this.f6248a;
        return (mg4Var.f22182d.f9354b.m4727h() * 500) + mg4Var.f22182d.f9355c.m4727h();
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: c */
    public final int mo1177c() {
        mg4 mg4Var = this.f6248a;
        return (-mg4Var.m7175g().f4248o) + mg4Var.m7175g().f4252s;
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: d */
    public final float mo1178d() {
        mg4 mg4Var = this.f6248a;
        int iM4727h = (mg4Var.f22182d.f9354b.m4727h() * 500) + mg4Var.f22182d.f9355c.m4727h();
        return mg4Var.mo2593d() ? iM4727h + 100.0f : iM4727h;
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: e */
    public final ub1 mo1179e() {
        return new ub1(-1, -1);
    }

    @Override // p000.bi4
    /* JADX INFO: renamed from: f */
    public final Object mo1180f(int i, hi4 hi4Var) {
        Object objM7173i = mg4.m7173i(this.f6248a, i, hi4Var);
        return objM7173i == ap1.f1423i ? objM7173i : dc9.f5870a;
    }
}
