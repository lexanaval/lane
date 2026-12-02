package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hm3 implements go3 {

    /* JADX INFO: renamed from: i */
    public final rn3 f13005i;

    /* JADX INFO: renamed from: j */
    public final vd9 f13006j;

    /* JADX INFO: renamed from: k */
    public final xj1 f13007k;

    /* JADX INFO: renamed from: l */
    public final ff3 f13008l;

    public hm3(ho3 ho3Var) {
        this.f13005i = ho3Var.f13109b;
        this.f13006j = ho3Var.f13108a.m219b();
        this.f13007k = ho3Var.f13113f;
        this.f13008l = ho3Var.f13110c.m1697G1();
    }

    @Override // p000.go3
    /* JADX INFO: renamed from: H */
    public final nm3 mo670H() {
        throw new IllegalStateException("Call is not initialized");
    }

    @Override // p000.qn3
    /* JADX INFO: renamed from: a */
    public final bf3 mo671a() {
        return this.f13008l;
    }

    @Override // p000.go3
    public final xj1 getAttributes() {
        return this.f13007k;
    }

    @Override // p000.go3
    public final rn3 getMethod() {
        return this.f13005i;
    }

    @Override // p000.go3
    public final vd9 getUrl() {
        return this.f13006j;
    }
}
