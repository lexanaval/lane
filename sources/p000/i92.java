package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i92 extends Exception {

    /* JADX INFO: renamed from: i */
    public final Throwable f14090i;

    public i92(Throwable th, so1 so1Var, qo1 qo1Var) {
        super("Coroutine dispatcher " + so1Var + " threw an exception, context = " + qo1Var, th);
        this.f14090i = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f14090i;
    }
}
