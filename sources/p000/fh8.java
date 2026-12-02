package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fh8 implements k01 {

    /* JADX INFO: renamed from: b */
    public final w73 f9450b;

    /* JADX INFO: renamed from: c */
    public final ce4 f9451c;

    /* JADX INFO: renamed from: d */
    public final boolean f9452d;

    /* JADX INFO: renamed from: e */
    public final k01 f9453e;

    public fh8(w73 w73Var, ce4 ce4Var, boolean z, k01 k01Var) {
        this.f9450b = w73Var;
        this.f9451c = ce4Var;
        this.f9452d = z;
        this.f9453e = k01Var;
    }

    @Override // p000.k01
    /* JADX INFO: renamed from: a */
    public final float mo3525a(float f, float f2, float f3) {
        float fIntValue = ((Number) this.f9450b.mo240b()).intValue();
        boolean z = this.f9451c == ce4.f4131j;
        if (this.f9452d || !z) {
            f -= fIntValue;
        }
        return this.f9453e.mo3525a(f, f2, f3 - fIntValue);
    }
}
