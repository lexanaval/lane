package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ji4 implements xg4 {

    /* JADX INFO: renamed from: a */
    public final yi4 f16274a;

    public ji4(yi4 yi4Var) {
        this.f16274a = yi4Var;
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: a */
    public final int mo5707a() {
        return this.f16274a.m12646j().f30569o;
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: b */
    public final int mo5708b() {
        return Math.min(mo5707a() - 1, ((si4) xb1.m12067r0(this.f16274a.m12646j().f30566l)).f32344a);
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: c */
    public final int mo5709c() {
        int i;
        yi4 yi4Var = this.f16274a;
        if (yi4Var.m12646j().f30566l.isEmpty()) {
            return 0;
        }
        ri4 ri4VarM12646j = yi4Var.m12646j();
        int iM9293i = (int) (ri4VarM12646j.f30570p == bv5.f3294i ? ri4VarM12646j.m9293i() & 4294967295L : ri4VarM12646j.m9293i() >> 32);
        int iM2806A = e72.m2806A(yi4Var.m12646j());
        if (iM2806A == 0 || (i = iM9293i / iM2806A) < 1) {
            return 1;
        }
        return i;
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: d */
    public final boolean mo5710d() {
        return !this.f16274a.m12646j().f30566l.isEmpty();
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: e */
    public final int mo5711e() {
        return Math.max(0, this.f16274a.m12644h());
    }
}
