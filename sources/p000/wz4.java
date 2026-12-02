package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wz4 implements qu6 {

    /* JADX INFO: renamed from: i */
    public final vk1 f39471i;

    /* JADX INFO: renamed from: j */
    public x04 f39472j;

    /* JADX INFO: renamed from: k */
    public ce4 f39473k;

    /* JADX INFO: renamed from: l */
    public x04 f39474l;

    /* JADX INFO: renamed from: m */
    public p04 f39475m;

    public wz4(vk1 vk1Var) {
        this.f39471i = vk1Var;
    }

    @Override // p000.qu6
    /* JADX INFO: renamed from: k */
    public final long mo2344k(t04 t04Var, long j, ce4 ce4Var, long j2) {
        p04 p04Var = this.f39475m;
        if (p04Var != null) {
            x04 x04Var = this.f39472j;
            if ((x04Var == null ? false : x04.m11749a(x04Var.f39501a, j)) && this.f39473k == ce4Var) {
                x04 x04Var2 = this.f39474l;
                if (x04Var2 != null ? x04.m11749a(x04Var2.f39501a, j2) : false) {
                    return p04Var.f26552a;
                }
            }
        }
        long jMo2344k = this.f39471i.mo2344k(t04Var, j, ce4Var, j2);
        this.f39472j = new x04(j);
        this.f39473k = ce4Var;
        this.f39474l = new x04(j2);
        this.f39475m = new p04(jMo2344k);
        return jMo2344k;
    }
}
