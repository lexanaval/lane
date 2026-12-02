package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g02 extends nb5 implements kd2 {

    /* JADX INFO: renamed from: w */
    public final ee5 f10296w;

    /* JADX INFO: renamed from: x */
    public boolean f10297x;

    /* JADX INFO: renamed from: y */
    public boolean f10298y;

    /* JADX INFO: renamed from: z */
    public boolean f10299z;

    public g02(ee5 ee5Var) {
        this.f10296w = ee5Var;
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        ve4Var.m11009a();
        a71 a71Var = ve4Var.f36969i;
        if (this.f10297x) {
            md2.m7146Y(ve4Var, bc1.m1005c(0.3f, bc1.f2448b), 0L, a71Var.mo7155h(), 0.0f, null, null, 122);
        } else if (this.f10298y || this.f10299z) {
            md2.m7146Y(ve4Var, bc1.m1005c(0.1f, bc1.f2448b), 0L, a71Var.mo7155h(), 0.0f, null, null, 122);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        e65.m2776G(m7465b1(), null, null, new C0045b4(this, null, (byte) 14), 3);
    }
}
