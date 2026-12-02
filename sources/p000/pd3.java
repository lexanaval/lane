package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pd3 {

    /* JADX INFO: renamed from: a */
    public final long f27136a;

    public final boolean equals(Object obj) {
        if (obj instanceof pd3) {
            return this.f27136a == ((pd3) obj).f27136a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f27136a);
    }

    public final String toString() {
        return ml1.m7222j(this.f27136a, "GridItemSpan(packedValue=", ")");
    }
}
