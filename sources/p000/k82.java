package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k82 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ bi5 f17409i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ n82 f17410j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ jv7 f17411k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ de8 f17412l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ m82 f17413m;

    public k82(bi5 bi5Var, n82 n82Var, jv7 jv7Var, de8 de8Var, m82 m82Var) {
        this.f17409i = bi5Var;
        this.f17410j = n82Var;
        this.f17411k = jv7Var;
        this.f17412l = de8Var;
        this.f17413m = m82Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        k93 k93Var = (k93) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && k93Var.m6039E()) {
            k93Var.m6056W();
        } else {
            bi5 bi5Var = this.f17409i;
            boolean zM6074h = k93Var.m6074h(bi5Var);
            n82 n82Var = this.f17410j;
            boolean zM6074h2 = zM6074h | k93Var.m6074h(n82Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0643ra((Object) this.f17412l, (Object) bi5Var, (Object) n82Var, (byte) 17);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7542b(bi5Var, (y73) objM6051Q, k93Var);
            k15.m5944a(bi5Var, this.f17411k, e72.m2831y(-497631156, new j82(this.f17413m, bi5Var, (byte) 0), k93Var), k93Var, 384);
        }
        return dc9.f5870a;
    }
}
