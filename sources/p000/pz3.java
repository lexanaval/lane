package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pz3 extends nb5 implements m89 {

    /* JADX INFO: renamed from: w */
    public fm9 f28146w;

    /* JADX INFO: renamed from: x */
    public fm9 f28147x;

    public pz3() {
        ew2 ew2Var = z14.f42701k;
        this.f28146w = ew2Var;
        this.f28147x = ew2Var;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public void mo3f1() {
        vz4.m11177P(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new oz3(this, (byte) 1));
        mo8582o1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public void mo4g1() {
        this.f28147x = this.f28146w;
        vz4.m11179R(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new oz3(this, (byte) 0));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: h1 */
    public final void mo3223h1() {
        this.f28146w = z14.f42701k;
    }

    /* JADX INFO: renamed from: n1 */
    public abstract fm9 mo1668n1(fm9 fm9Var);

    /* JADX INFO: renamed from: o1 */
    public void mo8582o1() {
        this.f28147x = mo1668n1(this.f28146w);
        vz4.m11179R(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new oz3(this, (byte) 0));
    }

    @Override // p000.m89
    /* JADX INFO: renamed from: s */
    public final Object mo3226s() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }
}
