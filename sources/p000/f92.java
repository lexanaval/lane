package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f92 implements AutoCloseable {

    /* JADX INFO: renamed from: i */
    public final e92 f8999i;

    /* JADX INFO: renamed from: j */
    public boolean f9000j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ h92 f9001k;

    public f92(h92 h92Var, e92 e92Var) {
        this.f9001k = h92Var;
        this.f8999i = e92Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f9000j) {
            return;
        }
        this.f9000j = true;
        h92 h92Var = this.f9001k;
        synchronized (h92Var.f12389p) {
            e92 e92Var = this.f8999i;
            int i = e92Var.f7354h - 1;
            e92Var.f7354h = i;
            if (i == 0 && e92Var.f7352f) {
                h92Var.m4467y(e92Var);
            }
        }
    }
}
