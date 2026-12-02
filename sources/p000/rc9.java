package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rc9 extends gq7 implements ze8 {

    /* JADX INFO: renamed from: j */
    public final t85 f30300j;

    /* JADX INFO: renamed from: k */
    public final long f30301k;

    public rc9(t85 t85Var, long j) {
        this.f30300j = t85Var;
        this.f30301k = j;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) {
        s01Var.getClass();
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // p000.gq7
    /* JADX INFO: renamed from: T */
    public final j11 mo3605T() {
        return new ue7(this);
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return mz8.f23054d;
    }

    @Override // p000.gq7
    /* JADX INFO: renamed from: f */
    public final long mo3606f() {
        return this.f30301k;
    }

    @Override // p000.gq7
    /* JADX INFO: renamed from: g */
    public final t85 mo4258g() {
        return this.f30300j;
    }

    @Override // p000.gq7, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
