package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class so5 implements a74 {

    /* JADX INFO: renamed from: a */
    public final a74 f32634a;

    /* JADX INFO: renamed from: b */
    public final h48 f32635b;

    public so5(a74 a74Var) {
        a74Var.getClass();
        this.f32634a = a74Var;
        this.f32635b = new h48(a74Var.mo24e());
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        if (rz1Var.mo2677w()) {
            return rz1Var.mo9454h(this.f32634a);
        }
        return null;
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        if (obj != null) {
            eo2Var.mo152g(this.f32634a, obj);
        } else {
            eo2Var.mo150e();
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return this.f32635b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && so5.class == obj.getClass() && z14.m12812k(this.f32634a, ((so5) obj).f32634a);
    }

    public final int hashCode() {
        return this.f32634a.hashCode();
    }
}
