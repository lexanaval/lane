package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class fp2 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final b89 f9740i;

    /* JADX INFO: renamed from: j */
    public final u79 f9741j;

    /* JADX INFO: renamed from: k */
    public final u79 f9742k;

    /* JADX INFO: renamed from: l */
    public final u79 f9743l;

    /* JADX INFO: renamed from: m */
    public final tp2 f9744m;

    /* JADX INFO: renamed from: n */
    public final ks2 f9745n;

    /* JADX INFO: renamed from: o */
    public final g88 f9746o;

    /* JADX INFO: renamed from: p */
    public final w73 f9747p;

    /* JADX INFO: renamed from: q */
    public final gp2 f9748q;

    public fp2(b89 b89Var, u79 u79Var, u79 u79Var2, u79 u79Var3, tp2 tp2Var, ks2 ks2Var, g88 g88Var, w73 w73Var, gp2 gp2Var) {
        this.f9740i = b89Var;
        this.f9741j = u79Var;
        this.f9742k = u79Var2;
        this.f9743l = u79Var3;
        this.f9744m = tp2Var;
        this.f9745n = ks2Var;
        this.f9746o = g88Var;
        this.f9747p = w73Var;
        this.f9748q = gp2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new sp2(this.f9740i, this.f9741j, this.f9742k, this.f9743l, this.f9744m, this.f9745n, this.f9746o, this.f9747p, this.f9748q);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        sp2 sp2Var = (sp2) nb5Var;
        sp2Var.f32679w = this.f9740i;
        sp2Var.f32680x = this.f9741j;
        sp2Var.f32681y = this.f9742k;
        sp2Var.f32682z = this.f9743l;
        sp2Var.f32670A = this.f9744m;
        sp2Var.f32671B = this.f9745n;
        sp2Var.f32672C = this.f9746o;
        sp2Var.f32673D = this.f9747p;
        sp2Var.f32674E = this.f9748q;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fp2)) {
            return false;
        }
        fp2 fp2Var = (fp2) obj;
        return z14.m12812k(fp2Var.f9740i, this.f9740i) && z14.m12812k(fp2Var.f9741j, this.f9741j) && z14.m12812k(fp2Var.f9742k, this.f9742k) && z14.m12812k(fp2Var.f9743l, this.f9743l) && fp2Var.f9744m.equals(this.f9744m) && z14.m12812k(fp2Var.f9745n, this.f9745n) && fp2Var.f9746o == this.f9746o && fp2Var.f9747p == this.f9747p && z14.m12812k(fp2Var.f9748q, this.f9748q);
    }

    public final int hashCode() {
        int iHashCode = this.f9740i.hashCode() * 31;
        u79 u79Var = this.f9741j;
        int iHashCode2 = (iHashCode + (u79Var != null ? u79Var.hashCode() : 0)) * 31;
        u79 u79Var2 = this.f9742k;
        int iHashCode3 = (iHashCode2 + (u79Var2 != null ? u79Var2.hashCode() : 0)) * 31;
        u79 u79Var3 = this.f9743l;
        return this.f9746o.hashCode() + (this.f9748q.hashCode() * 31) + ((this.f9747p.hashCode() + ((this.f9745n.f18531a.hashCode() + ((this.f9744m.f34483a.hashCode() + ((iHashCode3 + (u79Var3 != null ? u79Var3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
