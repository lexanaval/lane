package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yr8 implements vr8 {

    /* JADX INFO: renamed from: i */
    public final long f42280i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ zr8 f42281j;

    public yr8(zr8 zr8Var, long j) {
        this.f42281j = zr8Var;
        this.f42280i = j;
    }

    @Override // p000.vr8
    /* JADX INFO: renamed from: c0 */
    public final ur8 mo6989c0() {
        return bv4.m1345m(this.f42281j);
    }

    @Override // p000.vr8
    /* JADX INFO: renamed from: k */
    public final long mo6990k(be4 be4Var) {
        be4 be4Var2 = (be4) this.f42281j.f43833z.getValue();
        if (be4Var2 != null) {
            if (be4Var2.mo639g()) {
                return be4Var.mo633L(be4Var2.mo643r(this.f42280i));
            }
            return 0L;
        }
        vy3.m11160d("Tried to open context menu before the anchor was placed.");
        fr2.m3617p();
        return 0L;
    }

    @Override // p000.vr8
    /* JADX INFO: renamed from: q */
    public final uj7 mo6991q(be4 be4Var) {
        return s85.m9657d(mo6990k(be4Var), 0L);
    }
}
