package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ha4 implements AutoCloseable {

    /* JADX INFO: renamed from: i */
    public final n31 f12445i;

    public /* synthetic */ ha4(n31 n31Var) {
        this.f12445i = n31Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ld0.m6762o(this.f12445i);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ha4) {
            return z14.m12812k(this.f12445i, ((ha4) obj).f12445i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12445i.hashCode();
    }

    public final String toString() {
        return "KtorNetworkResponseBody(channel=" + this.f12445i + ")";
    }
}
