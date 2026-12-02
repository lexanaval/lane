package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c88 implements z92 {

    /* JADX INFO: renamed from: i */
    public final e88 f3902i;

    /* JADX INFO: renamed from: j */
    public final long f3903j;

    /* JADX INFO: renamed from: k */
    public final Object f3904k;

    /* JADX INFO: renamed from: l */
    public final t61 f3905l;

    public c88(e88 e88Var, long j, Object obj, t61 t61Var) {
        this.f3902i = e88Var;
        this.f3903j = j;
        this.f3904k = obj;
        this.f3905l = t61Var;
    }

    @Override // p000.z92
    /* JADX INFO: renamed from: a */
    public final void mo1627a() {
        e88 e88Var = this.f3902i;
        synchronized (e88Var) {
            if (this.f3903j >= e88Var.m2847q()) {
                Object[] objArr = e88Var.f7322p;
                objArr.getClass();
                long j = this.f3903j;
                if (objArr[((int) j) & (objArr.length - 1)] == this) {
                    iz1.m5343M(objArr, j, iz1.f15398k);
                    e88Var.m2843l();
                }
            }
        }
    }
}
