package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class ti9 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final b89 f34008i;

    /* JADX INFO: renamed from: j */
    public final u79 f34009j;

    /* JADX INFO: renamed from: k */
    public final tp2 f34010k;

    /* JADX INFO: renamed from: l */
    public final ks2 f34011l;

    /* JADX INFO: renamed from: m */
    public final g88 f34012m;

    public ti9(b89 b89Var, u79 u79Var, tp2 tp2Var, ks2 ks2Var, g88 g88Var) {
        this.f34008i = b89Var;
        this.f34009j = u79Var;
        this.f34010k = tp2Var;
        this.f34011l = ks2Var;
        this.f34012m = g88Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        vi9 vi9Var = new vi9();
        vi9Var.f37148w = this.f34009j;
        vi9Var.f37149x = this.f34010k;
        vi9Var.f37150y = this.f34011l;
        vi9Var.f37151z = this.f34012m;
        return vi9Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        vi9 vi9Var = (vi9) nb5Var;
        vi9Var.getClass();
        vi9Var.f37148w = this.f34009j;
        vi9Var.f37149x = this.f34010k;
        vi9Var.f37150y = this.f34011l;
        vi9Var.f37151z = this.f34012m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ti9) {
            ti9 ti9Var = (ti9) obj;
            return z14.m12812k(this.f34008i, ti9Var.f34008i) && z14.m12812k(this.f34009j, ti9Var.f34009j) && this.f34010k.equals(ti9Var.f34010k) && z14.m12812k(this.f34011l, ti9Var.f34011l) && this.f34012m == ti9Var.f34012m;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34012m.hashCode() + ((this.f34011l.f18531a.hashCode() + ((this.f34010k.f34483a.hashCode() + ((this.f34009j.hashCode() + (this.f34008i.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "VeilModifierElement(transition=" + this.f34008i + ", veilAnimation=" + this.f34009j + ", enter=" + this.f34010k + ", exit=" + this.f34011l + ", mutableTransformState=" + this.f34012m + ")";
    }
}
