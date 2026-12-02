package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oa2 extends IllegalStateException {

    /* JADX INFO: renamed from: i */
    public final String f25079i;

    public oa2(nm3 nm3Var) {
        this.f25079i = "Response already received: " + nm3Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f25079i;
    }
}
