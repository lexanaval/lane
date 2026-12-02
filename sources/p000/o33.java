package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o33 extends RuntimeException {

    /* JADX INFO: renamed from: i */
    public final p33 f24774i;

    /* JADX INFO: renamed from: j */
    public final Throwable f24775j;

    public o33(p33 p33Var, Throwable th) {
        super(th);
        this.f24774i = p33Var;
        this.f24775j = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f24775j;
    }
}
