package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uo5 implements vo5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35951i;

    /* JADX INFO: renamed from: j */
    public final int f35952j;

    public /* synthetic */ uo5(int i, byte b) {
        this.f35951i = b;
        this.f35952j = i;
    }

    @Override // p000.vo5
    /* JADX INFO: renamed from: d */
    public final String mo798d() {
        switch (this.f35951i) {
            case 0:
                return tc5.m10171n(new StringBuilder("expected at least "), this.f35952j, " digits");
            default:
                return tc5.m10171n(new StringBuilder("expected at most "), this.f35952j, " digits");
        }
    }
}
