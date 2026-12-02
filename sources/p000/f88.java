package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f88 extends AbstractC0003a2 {

    /* JADX INFO: renamed from: a */
    public long f8987a;

    /* JADX INFO: renamed from: b */
    public t61 f8988b;

    @Override // p000.AbstractC0003a2
    /* JADX INFO: renamed from: a */
    public final boolean mo41a(AbstractC0930z1 abstractC0930z1) {
        e88 e88Var = (e88) abstractC0930z1;
        if (this.f8987a >= 0) {
            return false;
        }
        long j = e88Var.f7323q;
        if (j < e88Var.f7324r) {
            e88Var.f7324r = j;
        }
        this.f8987a = j;
        return true;
    }

    @Override // p000.AbstractC0003a2
    /* JADX INFO: renamed from: b */
    public final nn1[] mo42b(AbstractC0930z1 abstractC0930z1) {
        long j = this.f8987a;
        this.f8987a = -1L;
        this.f8988b = null;
        return ((e88) abstractC0930z1).m2853w(j);
    }
}
