package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kw5 implements xg4 {

    /* JADX INFO: renamed from: a */
    public final l12 f18635a;

    public kw5(l12 l12Var) {
        this.f18635a = l12Var;
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: a */
    public final int mo5707a() {
        return this.f18635a.mo2602n();
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: b */
    public final int mo5708b() {
        l12 l12Var = this.f18635a;
        return Math.min(l12Var.mo2602n() - 1, ((w15) xb1.m12067r0(l12Var.m2601m().f34773a)).f37952a);
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: c */
    public final int mo5709c() {
        int i;
        l12 l12Var = this.f18635a;
        if (l12Var.m2601m().f34773a.size() == 0) {
            return 0;
        }
        int iM2565y = du4.m2565y(l12Var.m2601m());
        int i2 = l12Var.m2601m().f34774b + l12Var.m2601m().f34775c;
        if (i2 == 0 || (i = iM2565y / i2) < 1) {
            return 1;
        }
        return i;
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: d */
    public final boolean mo5710d() {
        return !this.f18635a.m2601m().f34773a.isEmpty();
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: e */
    public final int mo5711e() {
        return Math.max(0, this.f18635a.f6841e);
    }
}
