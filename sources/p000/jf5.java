package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jf5 extends iv0 {

    /* JADX INFO: renamed from: j */
    public final ky5 f16159j;

    /* JADX INFO: renamed from: k */
    public final ky5 f16160k;

    public jf5(Object obj) {
        super((byte) 7);
        this.f16159j = i15.m4847q(obj);
        this.f16160k = i15.m4847q(obj);
    }

    /* JADX INFO: renamed from: G1 */
    public final boolean m5686G1() {
        return z14.m12812k(this.f16159j.getValue(), this.f16160k.getValue()) && !((Boolean) ((ky5) this.f15247i).getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: H1 */
    public final void m5687H1(Object obj) {
        this.f16160k.setValue(obj);
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: h1 */
    public final Object mo5295h1() {
        return this.f16159j.getValue();
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: l1 */
    public final Object mo5300l1() {
        return this.f16160k.getValue();
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: z1 */
    public final void mo5314z1(Object obj) {
        this.f16159j.setValue(obj);
    }
}
