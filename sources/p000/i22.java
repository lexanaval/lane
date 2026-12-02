package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i22 implements uy7 {

    /* JADX INFO: renamed from: a */
    public final y73 f13639a;

    /* JADX INFO: renamed from: b */
    public final h22 f13640b = new h22(this);

    /* JADX INFO: renamed from: c */
    public final tf5 f13641c = new tf5();

    /* JADX INFO: renamed from: d */
    public final ky5 f13642d;

    /* JADX INFO: renamed from: e */
    public final ky5 f13643e;

    /* JADX INFO: renamed from: f */
    public final ky5 f13644f;

    public i22(y73 y73Var) {
        this.f13639a = y73Var;
        Boolean bool = Boolean.FALSE;
        this.f13642d = i15.m4847q(bool);
        this.f13643e = i15.m4847q(bool);
        this.f13644f = i15.m4847q(bool);
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: a */
    public final boolean mo2590a() {
        return ((Boolean) this.f13642d.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: b */
    public final Object mo2591b(nf5 nf5Var, m83 m83Var, nn1 nn1Var) {
        Object objM5370t = iz1.m5370t(new C0594q(this, nf5Var, m83Var, null, (byte) 27), nn1Var);
        return objM5370t == ap1.f1423i ? objM5370t : dc9.f5870a;
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: e */
    public final float mo2594e(float f) {
        return ((Number) this.f13639a.mo37c(Float.valueOf(f))).floatValue();
    }
}
